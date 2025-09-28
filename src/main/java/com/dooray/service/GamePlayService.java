package com.dooray.service;

import com.dooray.DatabaseConfig;
import com.dooray.dao.*;
import com.dooray.dto.ActiveUserDto;
import com.dooray.dto.PaymentStatsDto;
import com.dooray.dto.PlayerProfileDto;
import com.dooray.util.InputValidator;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

public class GamePlayService {
    private final PlayHistoryDao playHistoryDao = new PlayHistoryDao();
    private final ScoreDao scoreDao = new ScoreDao();

    public void addGamePlay(int playHistoryId,
                            int playerId,
                            int gameId,
                            LocalDateTime startedAt,
                            LocalDateTime endedAt,
                            int scoreId,
                            int score,
                            String result) throws SQLException {
        InputValidator.requirePositive(playHistoryId, "play_history_id");
        InputValidator.requirePositive(playerId, "player_id");
        InputValidator.requirePositive(gameId, "game_id");
        InputValidator.requirePositive(scoreId, "score_id");
        InputValidator.requirePositive(score, "score");
        InputValidator.requireNonNull(startedAt, "started_at");
        InputValidator.requireNonNull(endedAt, "ended_at");
        InputValidator.requireStartBeforeEnd(startedAt, endedAt);
        InputValidator.requireResult(result);

        try (Connection conn = DatabaseConfig.getConnection()) {
            boolean prevAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {

                playHistoryDao.insert(
                        conn,
                        playHistoryId,
                        playerId,
                        gameId,
                        Timestamp.valueOf(startedAt),
                        Timestamp.valueOf(endedAt)
                );
                scoreDao.insert(conn, scoreId, playHistoryId, score, result);

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(prevAutoCommit);
            }
        }
    }

    public void showPlayerRankings() {
        try {
            PlayerRankingDao dao = new PlayerRankingDao(DatabaseConfig.getConnection());
            var rankings = dao.getPlayerRankings();
            System.out.println("=== 플레이어 랭킹 (평균점수 기준) ===");
            int rank = 1;
            for (var r : rankings) {
                System.out.printf("%d위: %s | 최고점수: %d | 평균점수: %.2f%n",
                        rank++, r.getNickname(), r.getMaxScore(), r.getAvgScore());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showGameStats() {
        try {
            GameStatsDao dao = new GameStatsDao(DatabaseConfig.getConnection());
            var stats = dao.getGameStats();
            System.out.println("=== 게임별 통계 (평균점수 낮은 순) ===");
            for (var s : stats) {
                System.out.printf("게임: %s | 평균점수: %.2f | 최고점수: %d%n",
                        s.getTitle(), s.getAvgScore(), s.getMaxScore());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addPayment(int paymentId, int playerId, int amount, String method, java.time.LocalDateTime paidAt, String itemDesc) throws SQLException {
        InputValidator.requirePositive(paymentId, "payment_id");
        com.dooray.util.InputValidator.requirePositive(playerId, "player_id");
        if (amount < 0) throw new IllegalArgumentException("amount must be >= 0");
        InputValidator.requireNonNull(method, "payment_method");
        InputValidator.requireNonNull(itemDesc, "item_description");


        try (Connection conn = DatabaseConfig.getConnection()) {
            boolean prevAuto = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                PaymentDao dao = new PaymentDao(conn);
                dao.insert(conn, paymentId, playerId, amount, method, Timestamp.valueOf(paidAt), itemDesc);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(prevAuto);
            }
        }
    }

    public void showVipCustomers(int topN) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            PaymentDao dao = new PaymentDao(conn);
            var vips = dao.getVipCustomers(topN);
            System.out.println("=== VIP 고객 리스트 (누적 결제액 기준) ===");
            for (int i = 0; i < vips.size(); i++) {
                var v = vips.get(i);
                System.out.printf("%d위: %s (총결제: %,d원, 거래수: %d)%n", i + 1, v.getNickname(), v.getTotalAmount(), v.getTxCount());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showPlayerProfile(int playerId) {
        try (java.sql.Connection conn = DatabaseConfig.getConnection()) {
            com.dooray.dao.PlayerProfileDao dao = new com.dooray.dao.PlayerProfileDao(conn);
            PlayerProfileDto profile = dao.getPlayerProfile(playerId);
            if (profile == null) {
                System.out.println("플레이어를 찾을 수 없습니다: player_id=" + playerId);
                return;
            }
            var recentPlays = dao.getRecentPlays(playerId, 3);
            profile.setRecentPlays(recentPlays);


            System.out.println("=== 플레이어 프로필 ===");
            System.out.printf("닉네임: %s 국가: %s 이메일: %s 가입일: %s%n",
                    profile.getNickname(), profile.getCountry(), profile.getEmail(), profile.getJoinedAt());


            System.out.println("--- 최근 플레이 (최대 3) ---");
            if (recentPlays.isEmpty()) {
                System.out.println("최근 플레이 기록이 없습니다.");
            } else {
                for (var rp : recentPlays) {
                    long mins = rp.getPlaySeconds() / 60;
                    long secs = rp.getPlaySeconds() % 60;
                    System.out.printf("게임: %s | 시작: %s | 플레이 시간: %d분 %d초 | 점수: %s | 결과: %s%n",
                            rp.getGameTitle(), rp.getStartedAt(), mins, secs,
                            rp.getScore() == null ? "-" : rp.getScore().toString(),
                            rp.getResult() == null ? "-" : rp.getResult());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showActiveUsers(String fromStr, String toStr) {
        try (java.sql.Connection conn = DatabaseConfig.getConnection()) {
            ActiveUserDao dao = new ActiveUserDao(conn);
            Timestamp from = Timestamp.valueOf(fromStr);
            Timestamp to = Timestamp.valueOf(toStr);

            List<ActiveUserDto> users = dao.getActiveUsers(from, to);

            System.out.println("=== 활성 유저 조회 ===");
            if (users.isEmpty()) {
                System.out.println("해당 기간에 플레이한 유저가 없습니다.");
                return;
            }
            for (var u : users) {
                System.out.printf("닉네임: %s | 총 게임 수: %d | 첫 플레이: %s | 마지막 플레이: %s\n",
                        u.getNickname(), u.getTotalGames(), u.getFirstPlay(), u.getLastPlay());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showPaymentDashboard() {
        try (java.sql.Connection conn = DatabaseConfig.getConnection()) {
            PaymentStatsDao dao = new PaymentStatsDao(conn);
            List<PaymentStatsDto> stats = dao.getPaymentStats();


            System.out.println("=== 결제 수단별 분석 리포트 ===");
            for (var s : stats) {
                System.out.printf("%-6s : %,d원 (%d건, 평균 %,d원)\n",
                        s.getPaymentMethod(), s.getTotalAmount(), s.getCount(), s.getAvgAmount());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
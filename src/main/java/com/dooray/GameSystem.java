package com.dooray;

import com.dooray.service.AuthService;
import com.dooray.service.GamePlayService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class GameSystem {
    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        GamePlayService service = new GamePlayService();

        while (true) {
            System.out.println("\n=== 메뉴 ===");
            System.out.println("1. 게임 플레이 기록 입력");
            System.out.println("2. 플레이어 랭킹 조회");
            System.out.println("3. 게임별 통계 분석");
            System.out.println("4. 보안 실습 - SQL Injection 차단");
            System.out.println("5. 결제 내역 등록 및 VIP 조회");
            System.out.println("6. 플레이어 프로필 조회");
            System.out.println("7. 특정 기간 활성 유저 조회");
            System.out.println("8. 결제 수단 분석 대시보드");
            System.out.println("0. 종료");
            System.out.print("번호를 입력하세요: ");

            int menu;
            try {
                menu = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("잘못된 입력입니다. 숫자를 입력해주세요.");
                continue;
            }

            switch (menu) {
                case 1 -> {
                    System.out.println("\n=== 기능1: 게임 플레이 기록 입력 ===");
                    try {
                        System.out.print("play_history_id: ");
                        int phId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("player_id: ");
                        int playerId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("game_id: ");
                        int gameId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("started_at (yyyy-MM-dd HH:mm:ss): ");
                        LocalDateTime started = LocalDateTime.parse(sc.nextLine().trim(), TS);

                        System.out.print("ended_at (yyyy-MM-dd HH:mm:ss): ");
                        LocalDateTime ended = LocalDateTime.parse(sc.nextLine().trim(), TS);

                        System.out.print("score_id: ");
                        int scoreId = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("score: ");
                        int score = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("result (WIN/LOSE): ");
                        String result = sc.nextLine().trim().toUpperCase();

                        service.addGamePlay(phId, playerId, gameId, started, ended, scoreId, score, result);
                        System.out.println("저장 성공");
                    } catch (Exception e) {
                        System.err.println("저장 실패: " + e.getMessage());
                    }
                }
                case 2 -> {
                    System.out.println("\n=== 기능2: 플레이어 랭킹 조회 ===");
                    service.showPlayerRankings();
                }
                case 3 -> {
                    System.out.println("\n=== 기능3: 게임별 통계 분석 ===");
                    service.showGameStats();
                }
                case 4 -> {
                    System.out.println("\n=== 기능4: 보안 실습 - SQL Injection 차단 ===");
                    try {
                        AuthService auth = new AuthService();
                        Scanner sc2 = new Scanner(System.in);
                        System.out.print("닉네임 입력: ");
                        String nickname = sc2.nextLine().trim();


                        boolean unsafe = auth.loginUnsafe(nickname);
                        boolean safe = auth.loginSafe(nickname);


                        System.out.println("[취약한 로그인] 결과: " + (unsafe ? "성공" : "실패"));
                        System.out.println("[안전한 로그인] 결과: " + (safe ? "성공" : "실패"));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                case 5 -> {
                    System.out.println("a) 결제 등록 b) VIP 조회");
                    System.out.print("선택(a/b): ");
                    String sub = sc.nextLine().trim();
                    if ("a".equalsIgnoreCase(sub)) {
                        try {
                            System.out.print("payment_id: ");
                            int paymentId = Integer.parseInt(sc.nextLine().trim());
                            System.out.print("player_id: ");
                            int playerId = Integer.parseInt(sc.nextLine().trim());
                            System.out.print("amount: ");
                            int amount = Integer.parseInt(sc.nextLine().trim());
                            System.out.print("payment_method (CARD/BANK/CASH/STORE): ");
                            String method = sc.nextLine().trim().toUpperCase();
                            System.out.print("paid_at (yyyy-MM-dd HH:mm:ss) or empty for now: ");
                            String paidStr = sc.nextLine().trim();
                            java.time.LocalDateTime paidAt = paidStr.isEmpty() ? java.time.LocalDateTime.now() : java.time.LocalDateTime.parse(paidStr, TS);
                            System.out.print("item_description: ");
                            String itemDesc = sc.nextLine().trim();


                            service.addPayment(paymentId, playerId, amount, method, paidAt, itemDesc);
                            System.out.println("결제 등록 성공");
                        } catch (Exception e) {
                            System.err.println("결제 등록 실패: " + e.getMessage());
                        }
                    } else if ("b".equalsIgnoreCase(sub)) {
                        System.out.print("상위 N 명 (예: 5): ");
                        int topN = Integer.parseInt(sc.nextLine().trim());
                        service.showVipCustomers(topN);
                    } else {
                        System.out.println("잘못된 선택");
                    }
                }
                case 6 -> {
                    try {
                        System.out.print("조회할 player_id: ");
                        int playerId = Integer.parseInt(sc.nextLine().trim());
                        service.showPlayerProfile(playerId);
                    } catch (Exception e) {
                        System.err.println("조회 실패: " + e.getMessage());
                    }
                }
                case 7 -> {
                    try {
                        System.out.print("조회 시작일 (yyyy-MM-dd HH:mm:ss): ");
                        String from = sc.nextLine().trim();
                        System.out.print("조회 종료일 (yyyy-MM-dd HH:mm:ss): ");
                        String to = sc.nextLine().trim();
                        service.showActiveUsers(from, to);
                    } catch (Exception e) {
                        System.err.println("조회 실패: " + e.getMessage());
                    }
                }
                case 8 -> {
                    System.out.println("결제 수단 분석 대시보드");
                    service.showPaymentDashboard();
                }
                case 0 -> {
                    System.out.println("\n프로그램을 종료합니다.");
                    return;
                }
                default -> System.out.println("유효한 번호를 입력하세요.");
            }
        }
    }
}

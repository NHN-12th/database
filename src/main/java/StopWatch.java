/**
 * 실행 시간을 측정하는 간단한 유틸리티 클래스
 */
public class StopWatch {
    private long startTime;
    private long endTime;
    private String taskName;

    public StopWatch(String taskName) {
        this.taskName = taskName;
    }

    /**
     * 시간 측정 시작
     */
    public void start() {
        this.startTime = System.currentTimeMillis();
        System.out.println("[" + taskName + "] 시작...");
    }

    /**
     * 시간 측정 종료
     */
    public void stop() {
        this.endTime = System.currentTimeMillis();
        System.out.println("[" + taskName + "] 완료 - " + getElapsedTimeMillis() + "ms");
    }

    /**
     * 경과 시간을 밀리초로 반환
     */
    public long getElapsedTimeMillis() {
        return endTime - startTime;
    }
}
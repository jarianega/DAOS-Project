public class ThreadClassServe extends Thread {
    private CommonClass common;

    public ThreadClassServe(CommonClass common) {
        this.common = common;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            common.take();
            common.randomTimeInterval(3000);
        }
    }
}

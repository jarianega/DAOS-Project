import java.util.concurrent.Semaphore;

public class ThreadClassEnter extends Thread {
    private CommonClass common;
    private String[] names;

    public ThreadClassEnter(CommonClass common, String[] names) {
        super();
        this.common = common;
        this.names = names;
    }

    @Override
    public void run() {
        for (String name : names) {
            common.append(name);
            common.randomTimeInterval(1000);
        }
    }
}

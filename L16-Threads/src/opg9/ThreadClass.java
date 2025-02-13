package opg9;

import java.util.concurrent.Semaphore;

public class ThreadClass extends Thread {
    private String name;
    private CommonClass common;
    private int me;
    private int other;
    static Semaphore semaphore = new Semaphore(1);

    public ThreadClass(String name, CommonClass common, int me, int other) {
        super();
        this.name = name;
        this.common = common;
        this.me = me;
        this.other = other;
    }

    public void run() {
        for (int j = 0; j < 100; j++) {
            // Enter critical Petersons algoritme opg 9
//            common.flag[me] = true;
//            common.turn = other;
//            while (common.flag[other] && common.turn ==other){
//                try {
//                    sleep(1);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//            }

            // Enter critical semafor opg 11
//            try {
//                semaphore.acquire();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }

            // Critical section
            common.opdaterGlobal();

            // Exit critical Petersons algoritme opg 9
//            common.flag[me] = false;

            // Exit critical semafor opg 11
//            semaphore.release();

            common.TagerRandomTid(1000);
        }
    }
}

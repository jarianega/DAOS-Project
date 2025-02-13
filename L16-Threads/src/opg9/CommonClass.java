package opg9;

import java.util.Random;

public class CommonClass {
    private int global;
    public boolean[] flag = new boolean[2];
    public volatile int turn = 0;

    public CommonClass(int global){
        this.global = global;
    }

    public int getGlobal() {
        return global;
    }

    public void TagerRandomTid(int max) {
        int x, y;
        Random r = new Random(1023);
        int max2 = Math.abs(r.nextInt()) % max + 1;
        for (int j = 0; j < max2; j++) {
            for (int i = 0; i < max2; i++) {
                x = i + j;
                y = i - j;
            }
        }
    }

    public synchronized void opdaterGlobal(){
        int temp;
        temp = global;
        TagerRandomTid(10_000);
        global = temp + 1;
    }
}

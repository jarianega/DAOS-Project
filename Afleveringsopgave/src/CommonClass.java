import java.util.Random;

public class CommonClass {
    String[] buffer;
    int nextIn = -1;
    int nextOut = -1;
    int count = 0;

    public CommonClass(int n) {
        this.buffer = new String[n];
    }

    public String getCounterLastEntered() {
        return buffer[nextIn];
    }

    public String getCounterLastServed() {
        return buffer[nextOut];
    }

    public synchronized void append(String next) {
        if (count == buffer.length) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        nextIn = (nextIn + 1) % buffer.length;
        buffer[nextIn] = next;
        count++;
        notify();
    }

    public synchronized String take() {
        String next;
        if(count == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        nextOut = (nextOut + 1) % buffer.length;
        next = buffer[nextOut];
        count--;
        notify();
        return next;
    }

    public void randomTimeInterval(int max) {
        Random random = new Random(1023);
        int time = random.nextInt(max);
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

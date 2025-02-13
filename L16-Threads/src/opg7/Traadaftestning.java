package opg7;

public class Traadaftestning {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        System.out.println("Vi er igang");

        ThreadClass[] threads = new ThreadClass[15];

        for(int i = 0; i < threads.length; i+= 3){
            ThreadClass t1 = new ThreadClass("MUUH");
            threads[i] = t1;
            t1.setPriority(1);
            ThreadClass t2 = new ThreadClass("ØF");
            threads[i+1] = t2;
            t2.setPriority(3);
            ThreadClass t3 = new ThreadClass("Mææh");
            threads[i+2] = t3;
            t3.setPriority(2);
        }

        for (ThreadClass thread : threads) {
            thread.start();
        }

        for (ThreadClass thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Nu er det slut");
    }
}

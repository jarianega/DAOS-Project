public class Main {
    public static void main(String[] args) {
        lottoraek[] lottoraekker = new lottoraek[10_000_000];
        for(int i = 0; i < lottoraekker.length; i++){
            lottoraekker[i] = new lottoraek();
        }

        lottoraek rigtig = new lottoraek();

//        int[] antal = new int[8];
        int[] antal1 = new int[8];
        int[] antal2 = new int[8];

        long t1 = System.currentTimeMillis();

//        for (lottoraek lottoraek : lottoraekker) {
//            int antalRigtige = lottoraek.antalrigtige(rigtig);
//            antal[antalRigtige]++;
//        }

        LottoThreadClass lt1 = new LottoThreadClass(lottoraekker, antal1, rigtig, 0, 5_000_000);
        LottoThreadClass lt2 = new LottoThreadClass(lottoraekker, antal2, rigtig, 5_000_000, lottoraekker.length);
        lt1.start();
        lt2.start();

        try {
            lt1.join();
            lt2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        long t2 = System.currentTimeMillis();
        long milliseconds = (t2-t1);
        // uden tråde:
        // 1099
        // 2346
        // 1061
        // 1698
        // med 2 tråde:
        // 703
        // 585
        // 628
        // 614

        int samletAntal = 0;
        for(int i = 0; i < antal1.length; i++){
            samletAntal += (antal1[i] + antal2[i]);
        }

        for(int i = 0; i < antal1.length; i++){
            System.out.println((antal1[i] + antal2[i]) + " har fået " + i + " rigtige");
        }
        System.out.println("Udregningen tog millisekunder: " + milliseconds);
        System.out.println("Samlet antal lottokuponer: " + samletAntal);
    }
}
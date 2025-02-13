public class Main {
    public static void main(String[] args) {
        CommonClass common = new CommonClass(20);
        String[] names1 = {"Ib1", "Ib2", "Ib3", "Ib4", "Ib5", "Ib6", "Ib7", "Ib8", "Ib9", "Ib10", "Ib11"};
        String[] names2 = {"Ib12", "Ib13", "Ib14", "Ib15", "Ib16", "Ib17", "Ib18", "Ib19", "Ib20", "Ib21", "Ib22"};
        ThreadClassEnter enter1 = new ThreadClassEnter(common, names1);
        ThreadClassEnter enter2 = new ThreadClassEnter(common, names2);
        ThreadClassServe serve1 = new ThreadClassServe(common);
        ThreadClassServe serve2 = new ThreadClassServe(common);

        enter1.start();
        enter2.start();
        serve1.start();
        serve2.start();

        long startTimeMillis = System.currentTimeMillis();
        while(System.currentTimeMillis() < startTimeMillis + 50_000){
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(common.getCounterLastEntered() + " / " + common.getCounterLastServed());
        }
    }
}
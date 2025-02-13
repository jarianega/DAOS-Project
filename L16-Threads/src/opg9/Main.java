package opg9;

public class Main {
    public static void main(String[] args) {
        CommonClass common = new CommonClass(0);
        ThreadClass t1 = new ThreadClass("tråd 1", common,0,1);
        ThreadClass t2 = new ThreadClass("tråd 2", common,1,0);
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        } catch (InterruptedException ex){
            System.out.println(ex);;
        }
        System.out.println(common.getGlobal());
    }
}

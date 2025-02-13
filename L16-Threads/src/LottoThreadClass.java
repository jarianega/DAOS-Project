public class LottoThreadClass extends Thread {
    private lottoraek[] lottoraekker;
    private int[] antal;
    private lottoraek rigtig;
    private int start;
    private int slut;

    public LottoThreadClass(lottoraek[] lottoraekker, int[] antal, lottoraek rigtig, int start, int slut){
        super();
        this.lottoraekker = lottoraekker;
        this.antal = antal;
        this.rigtig = rigtig;
        this.start = start;
        this.slut = slut;
    }

    @Override
    public void run(){
        for (int i = start; i < slut; i++) {
            int antalRigtige = lottoraekker[i].antalrigtige(rigtig);
            antal[antalRigtige]++;
        }
    }
}

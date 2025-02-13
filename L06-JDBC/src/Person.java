public class Person {
    private String cpr;
    private String navn;
    private String stilling;
    private int loen;
    private String postnr; // burde egentlig være linkattribut

    public Person(String cpr, String navn, String stilling, int loen, String postnr){
        this.cpr = cpr;
        this.navn = navn;
        this.stilling = stilling;
        this.loen = loen;
        this.postnr = postnr;
    }

    @Override
    public String toString() {
        return "\n" +
                cpr + ", " +
                navn + ", " +
                stilling + ", " +
                loen + ", " +
                postnr;
    }
}

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class Opg16 {
    static Connection minConnection;
    static Statement stmt;
    static BufferedReader inLine;

    public static ArrayList<Person> getPersoner() {
        ArrayList<Person> personer = new ArrayList<>();

        try {
            // Laver sql-sætning og får den udført
            String sql = "select cpr,navn,stilling,loen,postnr from person";
            System.out.println("SQL-streng er "+sql);
            ResultSet res=stmt.executeQuery(sql);
            // gennemløber svaret, hvor der kan være 0, 1 eller mange. Kan der kun være 0 eller 1, bruges en if
            while (res.next()) {
                String cpr = res.getString("cpr");
                String navn = res.getString("navn");
                String stilling = res.getString("stilling");
                int loen = res.getInt("loen");
                String postnr = res.getString("postnr");

                Person person = new Person(cpr, navn, stilling, loen, postnr);
                personer.add(person);
            }
            // pæn lukning
            if (!minConnection.isClosed()) minConnection.close();
        }
        catch (Exception e) {
            System.out.println("fejl:  "+e.getMessage());
        }
        return personer;
    }

    public static void main(String[] args) {
        try {
            inLine = new BufferedReader(new InputStreamReader(System.in));
            //generel opsætning
            //via native driver
            String server = "localhost"; //virker måske hos dig
            //virker det ikke - prøv kun med localhost
            String dbnavn = "eksempeldb";            //virker måske hos dig
            String login = "sa";                     //skal ikke ændres
            String password = "ReallyStrong@@123";            //skal ændres
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            minConnection = DriverManager.getConnection("jdbc:sqlserver://" + server + ";databaseName=" + dbnavn +
                    ";user=" + login + ";password=" + password + ";");
            //minConnection = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=eksempeldb;user=sa;password=torben07;");
            stmt = minConnection.createStatement();
            //Indlæsning og kald af den rigtige metode
            System.out.println(getPersoner());
        } catch (Exception e) {
            System.out.println("fejl:  " + e.getMessage());
        }
    }
}

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.*;

public class CykelDB {
    static Connection minConnection;
    static Statement stmt;
    static BufferedReader inLine;

    // opg 14
    public static void getAarstalAndPlaceringFromRytterInitials() {
        try {
            // Indlæser søgestreng
            System.out.println("Indtast rytterens initialer");
            String inString = inLine.readLine();
            // Laver sql-sætning og får den udført
            String sql = "select aarstal,plac from placering where init = '" + inString + "'";
            System.out.println("SQL-streng er " + sql);
            ResultSet res = stmt.executeQuery(sql);
            //gennemløber svaret
            while (res.next()) {
                int aarstal = res.getInt("aarstal");
                int plac = res.getInt("plac");

                if(plac == 0){
                    System.out.println(aarstal + "    UDGÅET");
                }
                else{
                    System.out.println(aarstal + "    " + plac);
                }
            }
            // pæn lukning
            if (!minConnection.isClosed()) minConnection.close();
        } catch (Exception e) {
            System.out.println("fejl:  " + e.getMessage());
        }
    }

    public static void insertResultsFromTheYearTwoThousandAndTwentyOne() {
        try {
            // indlæsning
            System.out.println("Oprettelse af resultat for VM 2021");
            System.out.println("Indtast rytterens initialer (rytteren skal være oprettet på forhånd)");
            String init = inLine.readLine();
            System.out.println("Indtast rytterens placering");
            String plac = inLine.readLine();

            // sender insert'en til db-serveren
            String sql = "insert into placering values (2021, '" + init + "'," + plac + ")";
            System.out.println("SQL-streng er " + sql);
            stmt.execute(sql);
            // pænt svar til brugeren
            System.out.println("Resultatet er nu registreret");
            if (!minConnection.isClosed()) minConnection.close();
        } catch (SQLException e) {
            switch (e.getErrorCode())
            // fejl-kode 547 svarer til en foreign key fejl
            {
                case 547: {
                    if (e.getMessage().contains("vmaarstalforeign"))
                        System.out.println("VM er ikke oprettet");
                    else if (e.getMessage().contains("rytterinitforeign"))
                        System.out.println("Rytter er ikke oprettet");
                    else
                        System.out.println("ukendt fremmednøglefejl");
                    break;
                }
                // fejl-kode 2627 svarer til primary key fejl
                case 2627: {
                    System.out.println("Resultatet er allerede registreret");
                    break;
                }
                default:
                    System.out.println("fejlSQL:  " + e.getMessage());
            }
            ;
        } catch (Exception e) {
            System.out.println("fejl:  " + e.getMessage());
        }
    }

    // opg 15
    public static void insertResultsFromTheYearTwoThousandAndTwentyOnePrepared() {
        try {
            // indl�sning
            System.out.println("Oprettelse af resultat for VM 2021");
            System.out.println("Indtast rytterens initialer (rytteren skal være oprettet på forhånd)");
            String init = inLine.readLine();
            System.out.println("Indtast rytterens placering");
            String plac = inLine.readLine();
            // Anvendelse af prepared statement
            String sql = "insert into placering values (2021,?,?)";
            PreparedStatement prestmt = minConnection.prepareStatement(sql);
            prestmt.clearParameters();
            prestmt.setString(1, init);
            prestmt.setInt(2, Integer.parseInt(plac));
            // Udf�rer s�tningen
            prestmt.execute();
            // p�nt svar til brugeren
            System.out.println("Resultatet er nu registreret");
            if (!minConnection.isClosed()) minConnection.close();
        } catch (SQLException e) {
            switch (e.getErrorCode())
            // fejl-kode 547 svarer til en foreign key fejl
            {
                case 547: {
                    if (e.getMessage().contains("vmaarstalforeign"))
                        System.out.println("VM er ikke oprettet");
                    else if (e.getMessage().contains("rytterinitforeign"))
                        System.out.println("Rytter er ikke oprettet");
                    else
                        System.out.println("ukendt fremmednøglefejl");
                    break;
                }
                // fejl-kode 2627 svarer til primary key fejl
                case 2627: {
                    System.out.println("Resultatet er allerede registreret");
                    break;
                }
                default:
                    System.out.println("fejlSQL:  " + e.getMessage());
            }
            ;
        } catch (Exception e) {
            System.out.println("fejl:  " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        try {
            inLine = new BufferedReader(new InputStreamReader(System.in));
            //generel opsætning
            //via native driver
            String server = "localhost"; //virker måske hos dig
            //virker det ikke - prøv kun med localhost
            String dbnavn = "cykelloeb";            //virker måske hos dig
            String login = "sa";                     //skal ikke ændres
            String password = "ReallyStrong@@123";            //skal ændres
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            minConnection = DriverManager.getConnection("jdbc:sqlserver://" + server + ";databaseName=" + dbnavn +
                    ";user=" + login + ";password=" + password + ";");
            //minConnection = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=eksempeldb;user=sa;password=torben07;");
            stmt = minConnection.createStatement();
            //Indlæsning og kald af den rigtige metode
            System.out.println("Indtast  ");
            System.out.println("aarstalplac for select aarstal og plac med rytter init parameter  ");
            System.out.println("results for insert resultater fra 2021 med strengmanipulation");
            System.out.println("resultsprepared for insert resultater fra 2021 med prepared statement ");
            String in = inLine.readLine();
            switch (in) {
                case "aarstalplac": {
                    getAarstalAndPlaceringFromRytterInitials();
                    break;
                }
                case "results": {
                    insertResultsFromTheYearTwoThousandAndTwentyOne();
                    break;
                }
                case "resultsprepared": {
                    insertResultsFromTheYearTwoThousandAndTwentyOnePrepared();
                    break;
                }
                default:
                    System.out.println("ukendt indtastning");
            }
        } catch (Exception e) {
            System.out.println("fejl:  " + e.getMessage());
        }
    }
}
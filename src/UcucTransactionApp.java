import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UcucTransactionApp {
    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement ps1 = null;
        PreparedStatement ps2 = null;
        String dbURL = "jdbc:mysql://localhost:3306/kodnest?user=root&password=Mummypapa143";
        String dPath = "com.mysql.cj.jdbc.Driver";
        String sql1 = "update ucucbank set balance=balance-? where accno=? and password=?";
        String sql2 = "update ucucbank set balance=balance+? where accno=?";
        Scanner scan = new Scanner(System.in);

        try{
            Class.forName(dPath);
            con = DriverManager.getConnection(dbURL);
            ps1 = con.prepareStatement(sql1);
            ps2 = con.prepareStatement(sql2);

            System.out.println("Enetr From Accno and Password");
            int facc = scan.nextInt();
            String pwd = scan.next();

            System.out.println("Enter To Accno");
            int tacc = scan.nextInt();

            System.out.println("Enter Ammount to Transfer");
            int amount = scan.nextInt();

            ps1.setInt(1, amount);
            ps1.setInt(2, facc);
            ps1.setString(3, pwd);


            ps2.setInt(1, amount);
            ps2.setInt(2, tacc);

            int nora1 = ps1.executeUpdate();
            System.out.print(nora1);
            int nora2 = ps2.executeUpdate();
            System.out.print(nora2 + " ROW(s) Affected");

        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            try {
                if(con != null) con.close();
                if(ps1 != null) ps1.close();
                if(ps2 != null) ps2.close();
                if(scan != null) scan.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}

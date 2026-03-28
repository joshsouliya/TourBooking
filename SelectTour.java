import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class SelectTour {
    public static void main(String[] args) {

        String url = "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=master;integratedSecurity=true;encrypt=true;trustServerCertificate=true";

        try {
            Connection conn = DriverManager.getConnection(url);

            String sql = "SELECT * FROM TOUR";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("MaTour");
                String name = rs.getString("TenTour");
                double price = rs.getDouble("Gia");

                System.out.println(id + " | " + name + " | " + price);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

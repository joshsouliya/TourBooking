import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class SelectBooking {
    public static void main(String[] args) {

        String url = "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=master;integratedSecurity=true;encrypt=true;trustServerCertificate=true";

        try {
            Connection conn = DriverManager.getConnection(url);

            String sql = "SELECT k.TenKhachHang, t.TenTour, b.SoLuongNguoi, b.TongTien " +
                         "FROM BOOKING_TOUR b " +
                         "JOIN KHACH_HANG k ON b.MaKhachHang = k.MaKhachHang " +
                         "JOIN TOUR t ON b.MaTour = t.MaTour";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("=== DANH SÁCH BOOKING ===");

            while (rs.next()) {
                String name = rs.getString("TenKhachHang");
                String tour = rs.getString("TenTour");
                int people = rs.getInt("SoLuongNguoi");
                double total = rs.getDouble("TongTien");

                System.out.println(name + " | " + tour + " | " + people + " người | " + total);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
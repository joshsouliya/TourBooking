import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertBooking {
    public static void main(String[] args) {

        String url = "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=master;integratedSecurity=true;encrypt=true;trustServerCertificate=true";

        try {
            Connection conn = DriverManager.getConnection(url);

            String sql = "INSERT INTO BOOKING_TOUR (MaKhachHang, MaTour, MaChiNhanh, NgayDat, SoLuongNguoi, TongTien, TrangThaiBooking, GhiChu) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, 1);
            ps.setInt(2, 1);
            ps.setInt(3, 1);
            ps.setString(4, "2026-03-28");
            ps.setInt(5, 2);
            ps.setDouble(6, 5000000);
            ps.setString(7, "Đã đặt");
            ps.setString(8, "Test booking");

            ps.executeUpdate();

            System.out.println("Insert thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
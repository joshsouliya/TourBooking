import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.HashMap;

public class BookingGUI {

    static HashMap<String, Integer> tourMap = new HashMap<>();

    public static void main(String[] args) {

        JFrame f = new JFrame("Tour Booking System");
        f.setSize(420, 320);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(240, 255, 240));

        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        JLabel l1 = new JLabel("MaKhachHang:");
        JTextField t1 = new JTextField();

        JLabel l2 = new JLabel("Chọn Tour:");
        JComboBox<String> cbTour = new JComboBox<>();

        JLabel l3 = new JLabel("SoLuongNguoi:");
        JTextField t3 = new JTextField();

        JButton btn = new JButton("Đặt Tour");

        // โหลดข้อมูล TOUR
        loadTours(cbTour);

        // style
        l1.setFont(font);
        l2.setFont(font);
        l3.setFont(font);

        t1.setFont(font);
        t3.setFont(font);

        cbTour.setFont(font);

        Color green = new Color(34, 139, 34);

        btn.setBackground(green);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(l1); panel.add(t1);
        panel.add(l2); panel.add(cbTour);
        panel.add(l3); panel.add(t3);
        panel.add(new JLabel());
        panel.add(btn);

        f.add(panel);
        f.setVisible(true);

        // 🎯 ปุ่ม
        btn.addActionListener(e -> {
            try {
                int makh = Integer.parseInt(t1.getText());
                int soluong = Integer.parseInt(t3.getText());

                String selectedTour = cbTour.getSelectedItem().toString();
                int matour = tourMap.get(selectedTour);

                String url = "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=master;integratedSecurity=true;encrypt=true;trustServerCertificate=true";
                Connection conn = DriverManager.getConnection(url);

                String sql = "INSERT INTO BOOKING_TOUR (MaKhachHang, MaTour, MaChiNhanh, NgayDat, SoLuongNguoi, TongTien, TrangThaiBooking, GhiChu) VALUES (?, ?, ?, GETDATE(), ?, ?, ?, ?)";

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setInt(1, makh);
                ps.setInt(2, matour);
                ps.setInt(3, 1);
                ps.setInt(4, soluong);
                ps.setDouble(5, soluong * 2000000);
                ps.setString(6, "Done");
                ps.setString(7, "Dropdown booking");

                ps.executeUpdate();

                JOptionPane.showMessageDialog(f, "Đặt tour thành công! 🎉");

                t1.setText("");
                t3.setText("");

                conn.close();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, "Lỗi!");
            }
        });
    }

    // 🔥 โหลด TOUR จาก DB
    public static void loadTours(JComboBox<String> cbTour) {
        try {
            String url = "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=master;integratedSecurity=true;encrypt=true;trustServerCertificate=true";
            Connection conn = DriverManager.getConnection(url);

            String sql = "SELECT MaTour, TenTour FROM TOUR";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("MaTour");
                String name = rs.getString("TenTour");

                cbTour.addItem(name);
                tourMap.put(name, id);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


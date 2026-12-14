import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Delete {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "varsha";
        String sql = "delete from book where bookname=?";
        Connection c = DriverManager.getConnection(url, user, password);
        PreparedStatement p = c.prepareStatement(sql);
        p.setString(1, "The jungle book");
        int n = p.executeUpdate();
        System.out.println(n + " data deleted Successfully");
    }
}

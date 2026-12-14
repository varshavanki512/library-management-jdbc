import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Update {
    public static void main(String[] args) throws Exception{
        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "varsha";
        String sql = "update book set bookname=?,author=?,price=? where id=104";
        Connection c = DriverManager.getConnection(url, user, password);
        PreparedStatement p = c.prepareStatement(sql);
        p.setString(1,"The secret");
        p.setString(2,"Rhonda Byrne");
        p.setDouble(3,380);
        int n=p.executeUpdate();
        System.out.println(n + " data updated Successfully");
    }
}

import java.sql.*;
public class Insert {
    public static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/library_db";
        String user="root";
        String password="varsha";
        String sql="insert into book values (?,?,?,?)";
        Connection c=DriverManager.getConnection(url,user,password);
        PreparedStatement p=c.prepareStatement(sql);
        p.setInt(1,105);
        p.setString(2,"Rich dad poor dad");
        p.setString(3,"Robert Kiyosaki");
        p.setDouble(4,350);
        int n = p.executeUpdate();
        System.out.println(n + " Inserted Successfully");
    }
}

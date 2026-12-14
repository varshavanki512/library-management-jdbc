import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Select {
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/library_db";
        String user="root";
        String password="varsha";
        String sql="select * from book";
        Connection c= DriverManager.getConnection(url,user,password);
        PreparedStatement p=c.prepareStatement(sql);
        ResultSet r = p.executeQuery();

        while(r.next()) {
            System.out.println("Book id is:" + r.getInt("id"));
            System.out.println("Book name is:" + r.getString("bookname"));
            System.out.println("Author is:" + r.getString("author"));
            System.out.println("price is:" + r.getDouble("price"));
        }
    }
}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class airport {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/AIRPORT";
        String username = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 

            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            ResultSet resultset = statement.executeQuery("select * from reserve");

            while (resultset.next()) {
                System.out.println(resultset.getInt(1) + " " + resultset.getInt(2) + " " + resultset.getString(3) + " " + resultset.getString(4));
            }

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

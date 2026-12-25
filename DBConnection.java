import java.sql.*;

public class DBConnection {

    public static Connection connect() {
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:expenses.db");

            Statement st = con.createStatement();

            st.execute("CREATE TABLE IF NOT EXISTS expenses (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "title TEXT," +
                    "amount REAL," +
                    "category TEXT," +
                    "date TEXT)");

            st.execute("CREATE TABLE IF NOT EXISTS settings (" +
                    "name TEXT PRIMARY KEY," +
                    "value TEXT)");

            return con;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}
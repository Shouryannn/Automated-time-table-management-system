// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.SQLException;

// public class DatabaseConnection {

//     static final String DB_URL = "jdbc:mysql://localhost:3306/timetable_db";
//     static final String USER = "root";
//     static final String PASS = "Yash@#123";  // Update to your DB password

//     public static Connection getConnection() throws SQLException {
//         return DriverManager.getConnection(DB_URL, USER, PASS);
//     }

//     public static void main(String[] args) {
//         try (Connection conn = getConnection()) {
//             System.out.println("Database connected successfully!");
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }
// }

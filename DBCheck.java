import java.sql.*;
import util.DBConnection;

public class DBCheck {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("--- EXPENSES ---");
            printTable(conn, "SELECT * FROM expenses");
            System.out.println("\n--- SPLITS ---");
            printTable(conn, "SELECT * FROM expense_splits");
            System.out.println("\n--- SETTLEMENTS ---");
            printTable(conn, "SELECT * FROM settlements");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printTable(Connection conn, String query) throws SQLException {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);
        ResultSetMetaData md = rs.getMetaData();
        int cols = md.getColumnCount();
        for (int i = 1; i <= cols; i++) System.out.print(md.getColumnName(i) + "\t");
        System.out.println();
        while (rs.next()) {
            for (int i = 1; i <= cols; i++) System.out.print(rs.getString(i) + "\t");
            System.out.println();
        }
    }
}

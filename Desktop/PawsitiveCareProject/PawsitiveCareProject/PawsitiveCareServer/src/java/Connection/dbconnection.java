package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

public class dbconnection {
    private ResultSetMetaData rsm = null;
    private Connection con = null;
    private Vector rowData = null;
    private Statement st = null;
    private ResultSet rs = null;

    public dbconnection() {
        try {
            if (con == null) {
                Class.forName("com.mysql.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/pawsitivecare", "root", "");
                st = con.createStatement();
            }
        } catch (ClassNotFoundException | SQLException er) {
            System.out.println("Database Access Failed: " + er);
        }
    }

    // Method to get the database connection
    public Connection getConnection() {
        try {
            if (con == null || con.isClosed()) { // Ensure connection is always available
                Class.forName("com.mysql.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/pawsitivecare", "root", "");
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return con;
    }

    // PUTDATA
    public int putData(String qry) {
        try {
            return st.executeUpdate(qry);
        } catch (SQLException e) {
            System.out.println("Insert/Update Failed: " + e);
        }
        return 0;
    }

    // GET DATA
    public Vector getData(String qry) {
        try {
            rowData = new Vector();
            rs = st.executeQuery(qry);
            rsm = rs.getMetaData();
            int colCount = rsm.getColumnCount();
            while (rs.next()) {
                Vector colVector = new Vector();
                for (int i = 0; i < colCount; i++) {
                    colVector.add(rs.getString(i + 1));
                }
                rowData.add(colVector);
            }
            return rowData;
        } catch (SQLException e) {
            System.out.println("Data Fetch Failed: " + e);
        }
        return rowData;
    }

    // GET SINGLE DATA
    public String getSingleData(String query) {
       String result = "0";
        try {
            Connection con = getConnection();  // Now using getConnection() method
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                result = rs.getString(1);  // Fetch first column value
            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
            return "error";  // Return "error" if something goes wrong
        }
        return result;
    }
}

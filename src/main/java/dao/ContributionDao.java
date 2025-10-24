package dao;

import db.DbCon;
import model.Contribution;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ContributionDao {
    public boolean saveContribution(Contribution contribution) {
        String sql = "INSERT INTO contribution (employerETF,employerEPF,employeeEPF) VALUES (?,?,?)";

        /*Why Connection and PreparedStatement are inside it(try bracket)?
        automatically close resources when the block ends (even if an exception occurs).Both are resources that consume system/DB resources:
        If not closed manually, you can get:Connection leaks (too many open connections, DB refuses new ones),Memory leaks
        */

        try (Connection conn = DbCon.getConnection();
             //Using the existing database connection (conn), prepare this SQL command (sql) so I can safely and efficiently execute it later
             //So, it creates a PreparedStatement object (stmt) from the given connection.
             PreparedStatement stmt = conn.prepareStatement(sql))
        {

            conn.setAutoCommit(false);

            stmt.setDouble(1, contribution.getEmployerETF());
            stmt.setDouble(2, contribution.getEmployerEPF());
            stmt.setDouble(3, contribution.getEmployeeEPF());


            //executeUpdate() is used to execute SQL statements that change data in the database, such as:INSERT → add new records
            //It executes the prepared SQL query and then returns an integer value.
            //The return value (stored in rowsInserted) tells you how many rows in the database were affected by the query.
            int rowsInserted = stmt.executeUpdate();
            conn.commit();

            return rowsInserted>0;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return false;
        }
    }
}

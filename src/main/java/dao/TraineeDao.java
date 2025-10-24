package dao;

import com.google.gson.JsonObject;
import db.DbCon;
import model.Trainee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TraineeDao
{
    public boolean saveTrainee(Trainee trainee)
    {
        String sql= "INSERT INTO Trainee (name,email,department,stipend) VALUES(?,?,?,?)";

        try(Connection conn= DbCon.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql))
        {
            conn.setAutoCommit(false);

            stmt.setString(1,trainee.getName());
            stmt.setString(2,trainee.getEmail());
            stmt.setString(3,trainee.getDepartment());
            stmt.setDouble(4,trainee.getStipend());

            int rowsInserted = stmt.executeUpdate();
            conn.commit();

            return rowsInserted>0;

        }
        catch(SQLException e)
        {

            e.printStackTrace();
            return false;
        }
    }

    public Trainee getTraineeById(int id)
    {
        String sql = "SELECT * FROM Trainee WHERE id = ?";

        // It declares a variable named trainee of type Trainee.t initializes it to null, meaning it currently doesn’t reference any Trainee object.
        Trainee trainee = null;

        try (Connection conn = DbCon.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            //stmt is a PreparedStatement object that represents a SQL query with placeholders .setInt replaces a placeholder (?) in the SQL query with an actual integer value.
            //This line sets the value for the SQL query’s placeholder ?   “Replace the first ? in the SQL query with the value of the variable id.”
            stmt.setInt(1, id);

            //Think of ResultSet as a table in memory containing the rows returned by your query. You can iterate through this table row by row using methods like rs.next().
            //This line actually sends the SQL query to the database and retrieves the result
            ResultSet rs=stmt.executeQuery();

            if (rs.next()) {
                trainee = new Trainee();
                trainee.setId(rs.getInt("id"));
                trainee.setName(rs.getString("name"));
                trainee.setEmail(rs.getString("email"));
                trainee.setDepartment(rs.getString("department"));
                trainee.setStipend(rs.getDouble("stipend"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trainee;
    }

    public List<Trainee> getAllTrainees()
    {
        List<Trainee> trainees = new ArrayList<>();
        String sql = "SELECT * FROM Trainee";

        try (Connection conn = DbCon.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Trainee trainee = new Trainee();
                trainee.setId(rs.getInt("id"));
                trainee.setName(rs.getString("name"));
                trainee.setEmail(rs.getString("email"));
                trainee.setDepartment(rs.getString("department"));
                trainee.setStipend(rs.getDouble("stipend"));
                trainees.add(trainee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return trainees;
    }

    public boolean deleteTraineeById(int id)
    {
        String sql= "DELETE FROM Trainee WHERE id=?";

        try(Connection conn= DbCon.getConnection() ;
            PreparedStatement stmt= conn.prepareStatement(sql))
        {
           conn.setAutoCommit(false);

           stmt.setInt(1,id);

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

    public boolean updateTraineeById(int id,Trainee trainee)
    {
        String sql= "UPDATE Trainee SET name=? , email=?, department=? ,stipend=? WHERE id=?";

        try( Connection conn= DbCon.getConnection();
                PreparedStatement stmt= conn.prepareStatement(sql))
        {
            conn.setAutoCommit(false);

            stmt.setInt(5,id);
            stmt.setString(1,trainee.getName());
            stmt.setString(2,trainee.getEmail());
            stmt.setString(3,trainee.getDepartment());
            stmt.setDouble(4,trainee.getStipend());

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

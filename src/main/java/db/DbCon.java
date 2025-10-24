package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbCon {

    //in here,why these variables declared as static ??
    //The connection method getConnection() is static, so it can only directly access static variables.If URL, USER, PASSWORD were not static, getConnection() would need a DbCon object to access them

    private static final String URL = "jdbc:mysql://localhost:3306/SGIC";
    private static final String USER="root";
    private static final String PASSWORD = "";

    //A static block is a block of code inside a class that is executed exactly once, when the class is first loaded into memory by the JVM.
    //It runs before any objects of the class are created and even before any static methods are called.
    static
    {
        /*why the below code is put into the static block ?A static block runs exactly once when the class is first loaded by the JVM.Putting the driver-loading code in a static block ensures that:
        The driver is loaded before any database connection is attempted.
        */
        try
        {
            //Find the class named com.mysql.cj.jdbc.Driver in the classpath and load it into memory.”
            Class.forName("com.mysql.cj.jdbc.Driver");
        }

        //This part catches that specific exception.“If Java can’t find the class, handle that error here instead of crashing immediately.”
        //e is the exception object — it holds details about the error (like a message).
        catch (ClassNotFoundException e)
        {
            throw new ExceptionInInitializerError("MySQL JDBC Driver not found"+e.getMessage());
        }
    }

    //static:This method belongs to the class itself, not to any object.You don’t need to create an object of DbCon to call it
    //Connection:Connection is a class (interface), not a keyword.Connection represents a link between your Java program and the database.Using a Connection object, you can Execute SQL queries (SELECT, INSERT, UPDATE, etc.)
    //Without your custom method(getConnection), every time you want to connect to the database, you would write: Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/SGIC", "root", "");

    public static Connection getConnection() throws SQLException
    {
        //DriverManager:A built-in Java class in the java.sql package.,It manages all JDBC drivers loaded into your application.Its main job is to manage JDBC drivers and establish database connections.
        //getConnection:This is a built-in static method of DriverManager.Actually establishes a connection to the database using the provided credentials.
        //This line returns a Connection object.That Connection object represents a live link to the database.You can use it to:Execute SQL queries (SELECT, INSERT, UPDATE, etc.)
        return DriverManager.getConnection(URL,USER,PASSWORD);

        /* DriverManager => DriverManager is like a helper in Java that creates a connection between your Java program and your database.

          */
    }
}

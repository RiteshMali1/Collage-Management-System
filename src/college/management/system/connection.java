package college.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class connection{
Connection connection;
Statement statement;

connection(){


        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql:///collegemanagement","root","RITESHM2201@");
            statement = connection.createStatement();

        }catch(Exception e){
            e.printStackTrace();

        }
    }
}

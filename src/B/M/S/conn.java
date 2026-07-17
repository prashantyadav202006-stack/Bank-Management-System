package B.M.S;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {

    Connection con;
    Statement str;
    conn(){
        try{
            con =  DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","98765");
            str = con.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}

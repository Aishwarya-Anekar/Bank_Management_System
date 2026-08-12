/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajp_project;
import java.sql.*;
public class conn {
    Connection c;
    Statement s;
    public conn()
    {
        try{
            //Class.forName(com.mysql.cj.jdbc.Driver);
            c=DriverManager.getConnection("jdbc:mysql://localhost:3308/bankmanagementsystem","root","shraddha@123");
            s=c.createStatement();
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }
}

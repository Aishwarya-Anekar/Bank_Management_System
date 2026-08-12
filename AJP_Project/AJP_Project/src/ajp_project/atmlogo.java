/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajp_project;
import javax.swing.*;
public class atmlogo extends JFrame{
    atmlogo()
    {
        setLayout(null);
        ImageIcon m1=new ImageIcon("C:\\Users\\shrad\\Documents\\NetBeansProjects\\AJP_Project\\src\\ajp_project\\atmlogo.jpeg");
        JLabel l1=new JLabel();
        l1.setIcon(m1);
        l1.setBounds(200,200,150,150);
        add(l1);
    }
    public static void main(String args[])
    {
        atmlogo a=new atmlogo();
        a.setSize(400,400);
        a.setVisible(true);
    }
    
}

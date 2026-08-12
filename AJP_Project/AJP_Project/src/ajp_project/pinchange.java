/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajp_project;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.*;

public class pinchange extends JFrame implements ActionListener{
    ImageIcon atm;
    JLabel atmicon,new_pin,re_enter,old_pin;
    JPasswordField newpin,re_enter_pin,old_Pin;
    JButton back,changepin;
    String pinno;
    pinchange( String pinno)
    {
        setLayout(null);
        setSize(900,933);
        setVisible(true);
        this.pinno=pinno;
        Font f1=new Font("System",Font.BOLD,20);
        Font f4=new Font("Times New Roman",Font.PLAIN,25);
        
        atm=new ImageIcon("D:\\NetBeansProjects\\AJP_Project\\src\\ajp_project\\atm4.jpg");
        atmicon=new JLabel();
        atmicon.setBounds(0,0,900,933);
        atmicon.setIcon(atm);
        add(atmicon);
        
        old_pin=new JLabel("Enter Old Pin :");
        old_pin.setForeground(Color.WHITE);
        old_pin.setBounds(170,350,350,20);
        old_pin.setFont(f1);
        atmicon.add(old_pin);
        
        old_Pin=new JPasswordField(30);
	old_Pin.setFont(f4);
	old_Pin.setBounds(170,380,325,20);
	atmicon.add(old_Pin);
        
        new_pin=new JLabel("Enter New Pin :");
        new_pin.setForeground(Color.WHITE);
        new_pin.setBounds(170,410,350,20);
        new_pin.setFont(f1);
        atmicon.add(new_pin);
        
        newpin=new JPasswordField(30);
	newpin.setFont(f4);
	newpin.setBounds(170,440,325,20);
	atmicon.add(newpin);
        
        re_enter=new JLabel("Re-Enter New Pin :");
        re_enter.setForeground(Color.WHITE);
        re_enter.setBounds(170,470,350,20);
        re_enter.setFont(f1);
        atmicon.add(re_enter);
        
        re_enter_pin=new JPasswordField(30);
	re_enter_pin.setFont(f4);
	re_enter_pin.setBounds(170,500,325,20);
	atmicon.add(re_enter_pin);
        
        changepin=new JButton("CHANGE PIN");
        changepin.setBounds(350,550,150,30);
        atmicon.add(changepin);
        changepin.addActionListener(this);
        
        back=new JButton("BACK");
        back.setBounds(350,585,150,30);
        atmicon.add(back);
        back.addActionListener(this);
        back.addActionListener(this);
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==back)
        {
            setVisible(false);
            maininterface m1=new maininterface();
            m1.setSize(2000,1200);
            m1.setVisible(true);
        }
        else if(ae.getSource()==changepin)
        {
            try{
            conn c=new conn();
            Date date=new Date();
            int Newpin=Integer.parseInt(newpin.getText());
            int old=Integer.parseInt(old_Pin.getText());
            int Reenter_pin=Integer.parseInt(re_enter_pin.getText());
            if(Integer.parseInt(pinno)==old)
            {
                
            
                if(Newpin==Reenter_pin)
                {
                
                String query="update bank set pin='"+Newpin+"' where pin='"+pinno+"'";
                c.s.executeUpdate(query);
                String query1="update card set pin='"+Newpin+"' where pin='"+pinno+"'";
                c.s.executeUpdate(query1);
                String query2="update login set Pin='"+Newpin+"' where Pin='"+pinno+"'";
                c.s.executeUpdate(query2);
                String query3="update signupthree set PinNo='"+Newpin+"' where PinNo='"+pinno+"'";
                c.s.executeUpdate(query3);
                JOptionPane.showMessageDialog(null, "Pin changed Successfully");
                setVisible(false);
                maininterface m1=new maininterface();
                m1.setSize(2000,1200);
                m1.setVisible(true);
                
                
                }
            }
            else{
                JOptionPane.showMessageDialog(null, "Pin does not match");
            }
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
            
            
        }
    }
    
    public static void main(String args[])
    {
        new pinchange("").setVisible(true);
    }
}

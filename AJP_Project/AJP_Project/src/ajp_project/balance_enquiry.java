/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajp_project;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;
import java.util.Date;

public class balance_enquiry extends JFrame implements ActionListener{
    ImageIcon atm;
    JLabel atmicon,check_balance,pin_enter;
    JTextField amount;
    JPasswordField pintext;
    JButton back,check_bal;
    String pinno;
    balance_enquiry( String pinno)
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
        
        pin_enter=new JLabel("Enter Pin Number :");
        pin_enter.setForeground(Color.WHITE);
        pin_enter.setBounds(170,350,350,30);
        pin_enter.setFont(f1);
        atmicon.add(pin_enter);
        
        pintext=new JPasswordField(30);
	pintext.setFont(f4);
	pintext.setBounds(170,400,325,30);
        atmicon.add(pintext);
        
        check_balance=new JLabel("Your current balance :");
        check_balance.setForeground(Color.WHITE);
        check_balance.setBounds(170,450,350,30);
        check_balance.setFont(f1);
        atmicon.add(check_balance);
        check_balance.setVisible(false);
        
        amount=new JTextField(30);
	amount.setFont(f4);
	amount.setBounds(170,500,325,30);
	
        
        check_bal=new JButton("CHECK BALANCE");
        check_bal.setBounds(350,550,150,30);
        atmicon.add(check_bal);
        check_bal.addActionListener(this);
        
        back=new JButton("BACK");
        back.setBounds(350,585,150,30);
        atmicon.add(back);
        back.addActionListener(this);
        back.addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource() ==back)
        {
            setVisible(false);
            new Transaction(pinno).setVisible(true);
        }
        else{
            try{
                Date date=new Date();
                conn c=new conn();
                String user_pin=(pintext.getText());
                if(user_pin.equals(pinno))
                {
                    ResultSet rs=c.s.executeQuery("Select user_balance from card where pin='"+user_pin+"'");
                    if(rs.next())
                    {
                        int balance_bank=rs.getInt("user_balance");
                        check_balance.setVisible(true);
                        amount.setText(Integer.toString(balance_bank));
                        atmicon.add(amount);
                        amount.setEditable(false);
                        String query="insert into bank values('"+pinno+"','"+date+"','Balance Enquiry','"+0+"','"+balance_bank+"')";
                        c.s.executeUpdate(query);
                        
                    }
                    
                }
                else{
                    JOptionPane.showMessageDialog(null, "Invalid Pin");      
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
        new balance_enquiry("");
    }
    
}

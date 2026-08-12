/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajp_project;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.*;
import java.util.Date;
public class withdrawal extends JFrame implements ActionListener{
    ImageIcon atm;
    JLabel atmicon,enter_amount;
    JTextField amount;
    JButton withdraw,back;
    String pinno;
    withdrawal(String pinno)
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
        
        enter_amount=new JLabel("Enter Amount you want to Withdraw:");
        enter_amount.setForeground(Color.WHITE);
        enter_amount.setBounds(170,350,350,30);
        enter_amount.setFont(f1);
        atmicon.add(enter_amount);
        
        amount=new JTextField(30);
	amount.setFont(f4);
	amount.setBounds(170,400,325,30);
	atmicon.add(amount);
        
        withdraw=new JButton("WITHDRAW");
        withdraw.setBounds(350,545,150,30);
        atmicon.add(withdraw);
        withdraw.addActionListener(this);
        
        back=new JButton("BACK");
        back.setBounds(350,585,150,30);
        atmicon.add(back);
        back.addActionListener(this);
        
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==withdraw)
        {
            String number=amount.getText();
            Date date=new Date();
            if(number.equals(""))
            {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw..");
            }
            else 
            {
            try{
                conn c=new conn();
                ResultSet rs=c.s.executeQuery("Select user_balance from card where pin='"+pinno+"'");
                int bal_amount=Integer.parseInt(number);
                if(rs.next())
                {
                    if(ae.getSource() != back && bal_amount>(rs.getInt("user_balance")))
                {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }
                int bal=rs.getInt("user_balance");
                if(bal_amount>10000 )
                {
                    JOptionPane.showMessageDialog(null, "Sorry!! ATM cash withdrawal Limit is restricted to RS.10000 ");
                }
                else if(bal_amount<100 )
                {
                    JOptionPane.showMessageDialog(null, "Sorry!! You can't withdraw amount less than Rs.100");
                }
                else if(bal_amount>(bal-1000))
                {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance. Account must contain at least Rs.1000 ");
                }
                else{
                    int bank_balance = rs.getInt("user_balance");
                    int new_balance = bank_balance - bal_amount;
                    String update_query = "update card set user_balance='"+new_balance+"' where pin='"+pinno+"'";
                    c.s.executeUpdate(update_query);
                    ResultSet rs1=c.s.executeQuery("Select user_balance from card where pin='"+pinno+"'");
                    if(rs1.next())
                    {
                        int balance_bank=rs1.getInt("user_balance");
                        String query="insert into bank values('"+pinno+"','"+date+"','withdraw','"+bal_amount+"','"+balance_bank+"')";
                        c.s.executeUpdate(query);
                        
                        JOptionPane.showMessageDialog(null, "Rs."+number+" debited successfully");
                        setVisible(false);
                        new Transaction(pinno).setVisible(true);
                    }
                } 
                }
            }catch(Exception e)
            {
                System.out.println(e);
            }
        }
        }
       else if(ae.getSource()==back)
        {
            setVisible(false);
            new Transaction(pinno).setVisible(true); 
        }
    }
    
    public static void main(String args[])
    {
        new withdrawal("");
    }
}


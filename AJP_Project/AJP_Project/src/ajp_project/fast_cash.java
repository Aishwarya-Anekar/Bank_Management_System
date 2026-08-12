package ajp_project;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
public class fast_cash extends JFrame implements ActionListener{
    ImageIcon atm;
    JLabel atmicon;
    String pinno;
    JButton deposit,cash_withdrawal,fast_cash,mini_statement,pin_change,balance_enquiry,back;
    fast_cash(String pinno)
    {
        setLayout(null);
        setSize(900,933);
        setVisible(true);
        this.pinno=pinno;
        Font f1=new Font("System",Font.BOLD,20);
        
        atm=new ImageIcon("D:\\NetBeansProjects\\AJP_Project\\src\\ajp_project\\atm4.jpg");
        atmicon=new JLabel();
        atmicon.setBounds(0,0,900,933);
        atmicon.setIcon(atm);
        add(atmicon);
        
        JLabel text=new JLabel("Select withdrawal Amount:");
        text.setBounds(200,380,300,30);
        text.setForeground(Color.WHITE);
        text.setBackground(Color.BLACK);
        text.setFont(f1);
        atmicon.add(text);
    
        deposit=new JButton("Rs.100");
        deposit.setBounds(160,470,150,30);
        atmicon.add(deposit);
        deposit.addActionListener(this);
        
        fast_cash=new JButton("Rs.500");
        fast_cash.setBounds(160,510,150,30);
        atmicon.add(fast_cash);
        fast_cash.addActionListener(this);
        
        pin_change=new JButton("Rs.1000");
        pin_change.setBounds(160,550,150,30);
        atmicon.add(pin_change);
        pin_change.addActionListener(this);
        
        cash_withdrawal=new JButton("Rs.2000");
        cash_withdrawal.setBounds(350,470,165,30);
        atmicon.add(cash_withdrawal);
        cash_withdrawal.addActionListener(this);
        
        mini_statement=new JButton("Rs.5000");
        mini_statement.setBounds(350,510,165,30);
        atmicon.add(mini_statement);
        mini_statement.addActionListener(this);
        
        balance_enquiry=new JButton("Rs.10000");
        balance_enquiry.setBounds(350,550,165,30);
        atmicon.add(balance_enquiry);
        balance_enquiry.addActionListener(this);
        
        back=new JButton("BACK");
        back.setBounds(350,590,165,30);
        atmicon.add(back);
        back.addActionListener(this);
        
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==back)
        {
            setVisible(false);
            new Transaction(pinno).setVisible(true);
        }
        else 
        {
            String number=((JButton)ae.getSource()).getText().substring(3);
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
                    int bank_balance = rs.getInt("user_balance");
                    if(bal_amount>10000 )
                    {
                        JOptionPane.showMessageDialog(null, "Sorry!! ATM cash withdrawal Limit is restricted to RS.10000 ");
                        
                    }
                    else if(bal_amount>(bank_balance-1000))
                    {
                        JOptionPane.showMessageDialog(null, "Insufficient Balance. Account must contain at least Rs.1000 ");
                    }
                    else{
                    int new_balance = bank_balance - bal_amount;
                    String update_query = "update card set user_balance='"+new_balance+"' where pin='"+pinno+"'";
                    c.s.executeUpdate(update_query);
                    ResultSet rs1=c.s.executeQuery("Select user_balance from card where pin='"+pinno+"'");
                    if(rs1.next())
                    {
                        Date date=new Date();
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
    
    public static void main(String args[])
    {
        fast_cash t=new fast_cash("");
    }
            
}

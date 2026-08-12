package ajp_project;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;
public class Deposit extends JFrame implements ActionListener{
    ImageIcon atm;
    JLabel atmicon,enter_amount;
    JTextField amount;
    JButton Deposit,back;
    String pinno;
    Deposit(String pinno)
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
        
        enter_amount=new JLabel("Enter Amount you want to deposit:");
        enter_amount.setForeground(Color.WHITE);
        enter_amount.setBounds(170,350,350,30);
        enter_amount.setFont(f1);
        atmicon.add(enter_amount);
        
        amount=new JTextField(30);
	amount.setFont(f4);
	amount.setBounds(170,400,325,30);
	atmicon.add(amount);
        
        Deposit=new JButton("DEPOSIT");
        Deposit.setBounds(400,545,100,30);
        atmicon.add(Deposit);
        Deposit.addActionListener(this);
        
        back=new JButton("BACK");
        back.setBounds(400,585,100,30);
        atmicon.add(back);
        back.addActionListener(this);
        
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==Deposit)
        {
            String number=amount.getText();
            Date date=new Date();
            if(number.equals(""))
            {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit..");
            }
            else 
            {
            try{
                conn c=new conn();
                ResultSet rs=c.s.executeQuery("Select user_balance from card where pin='"+pinno+"'");
                int bal_amount=Integer.parseInt(number);
                
                if(rs.next())
                {
                    int bank_balance = rs.getInt("user_balance");
                    int new_balance = bank_balance + bal_amount;
                    String update_query = "update card set user_balance='"+new_balance+"' where pin='"+pinno+"'";
                    c.s.executeUpdate(update_query);
                    ResultSet rs1=c.s.executeQuery("Select user_balance from card where pin='"+pinno+"'");
              
                    if(rs1.next())
                    {
                        int balance_bank=rs1.getInt("user_balance");
                        String query="insert into bank values('"+pinno+"','"+date+"','Deposit','"+bal_amount+"','"+balance_bank+"')";
                        c.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null, "Rs."+number+" creadited successfully");
                        setVisible(false);
                        new Transaction(pinno).setVisible(true);
                    }
                }    
            }catch(Exception e)
            {
                System.out.println(e);
            }
        }
        }
        if(ae.getSource()==back)
        {
            setVisible(false);
            new Transaction(pinno).setVisible(true);
        }
        
    }
    
    public static void main(String args[])
    {
        new Deposit("");
    }
}

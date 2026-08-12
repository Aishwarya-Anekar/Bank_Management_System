package ajp_project;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Transaction extends JFrame implements ActionListener{
    ImageIcon atm;
    JLabel atmicon;
    String pinno;
    JButton deposit,cash_withdrawal,fast_cash,mini_statement,pin_change,balance_enquiry,exit;
    Transaction(String pinno)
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
        
        JLabel text=new JLabel("Please select your Transaction");
        text.setBounds(200,380,300,30);
        text.setForeground(Color.WHITE);
        text.setBackground(Color.BLACK);
        text.setFont(f1);
        atmicon.add(text);
    
        deposit=new JButton("DEPOSIT");
        deposit.setBounds(160,470,150,30);
        atmicon.add(deposit);
        deposit.addActionListener(this);
        
        fast_cash=new JButton("FAST CASH");
        fast_cash.setBounds(160,510,150,30);
        atmicon.add(fast_cash);
        fast_cash.addActionListener(this);
        
        pin_change=new JButton("PIN CHANGE");
        pin_change.setBounds(160,550,150,30);
        atmicon.add(pin_change);
        pin_change.addActionListener(this);
        
        cash_withdrawal=new JButton("CASH WITHDRAWAL");
        cash_withdrawal.setBounds(350,470,165,30);
        atmicon.add(cash_withdrawal);
        cash_withdrawal.addActionListener(this);
        
        mini_statement=new JButton("MINI STATEMENT");
        mini_statement.setBounds(350,510,165,30);
        atmicon.add(mini_statement);
        mini_statement.addActionListener(this);
        
        balance_enquiry=new JButton("BALANCE ENQUIRY");
        balance_enquiry.setBounds(350,550,165,30);
        atmicon.add(balance_enquiry);
        balance_enquiry.addActionListener(this);
        
        exit=new JButton("EXIT");
        exit.setBounds(350,590,165,30);
        atmicon.add(exit);
        exit.addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource() == exit) {
            int confirmExit = JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to exit?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION
            );

            if (confirmExit == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
        else if(ae.getSource()==deposit)
        {
            setVisible(false);
            new Deposit(pinno).setVisible(true);
        }
        else if(ae.getSource()==cash_withdrawal)
        {
            setVisible(false);
            new withdrawal(pinno).setVisible(true);
        }
        else if(ae.getSource()==fast_cash)
        {
            setVisible(false);
            new fast_cash(pinno).setVisible(true);
        }
        else if(ae.getSource()==balance_enquiry)
        {
            setVisible(false);
            new balance_enquiry(pinno).setVisible(true);
        }
        else if(ae.getSource()==pin_change)
        {
            setVisible(false);
            new pinchange(pinno).setVisible(true);
        }
        else if(ae.getSource()==mini_statement)
        {
            setVisible(false);
            new mini_statements(pinno).setVisible(true);
        }
    }
    
    public static void main(String args[])
    {
        Transaction t=new Transaction("");
    }        
}

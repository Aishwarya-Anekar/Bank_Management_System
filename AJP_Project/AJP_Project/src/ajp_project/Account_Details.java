package ajp_project;
//Account Details
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.sql.*;
public class Account_Details extends JFrame implements ActionListener,ItemListener{
	JLabel logoimg,page3,Account_Type,Card_Number,card_number,card_text1,card_text2,PIN,PIN_No,PIN_Text,Services_Required;
	JRadioButton acc_type1,acc_type2,acc_type3,acc_type4;
	JCheckBox Service1,Service2,Service3,Service4,Service5,Service6;
        Checkbox check_last;
	JButton submit,cancel;
	ImageIcon logo;
        String Formno;
	Account_Details(String Formno)
	{
		setLayout(null);
                ButtonGroup bg=new ButtonGroup();
                this.Formno=Formno;
		Font f1=new Font("Times New Roman",Font.BOLD,40);
                Font f2=new Font("Times New Roman",Font.BOLD,25);
                Font f3=new Font("Times New Roman",Font.PLAIN,25);
                Font f4=new Font("Times New Roman",Font.PLAIN,15);
                Font f5=new Font("Times New Roman",Font.BOLD,20);
		
		page3=new JLabel("Page 3:Account Details");
		page3.setBounds(600,70,600,50);
		page3.setFont(f1);
		add(page3);
		
		logo=new ImageIcon("D:\\NetBeansProjects\\AJP_Project\\src\\ajp_project\\atmlogo_100.jpeg");
		logoimg=new JLabel();
		logoimg.setIcon(logo);
		logoimg.setBounds(480,20,150,150);
		add(logoimg);
		
		Account_Type =new JLabel("Account Type:");
		Account_Type.setBounds(500,150,200,30);
		Account_Type.setFont(f2);
		add(Account_Type);
	
		acc_type1=new JRadioButton("Saving Account");
                acc_type1.setBackground(Color.WHITE);
		acc_type1.setBounds(510,200,200,30);
		acc_type1.setFont(f3);
		bg.add(acc_type1);
		add(acc_type1);
		
		acc_type2=new JRadioButton("Fixed Deposit Account");
                acc_type2.setBackground(Color.WHITE);
		acc_type2.setBounds(750,200,300,30);
		acc_type2.setFont(f3);
		bg.add(acc_type2);
		add(acc_type2);
		
		acc_type3=new JRadioButton("Current Account");
                acc_type3.setBackground(Color.WHITE);
		acc_type3.setBounds(510,250,200,30);
		acc_type3.setFont(f3);
		bg.add(acc_type3);
		add(acc_type3);
		
		acc_type4=new JRadioButton("Recurring Deposit Account");
                acc_type4.setBackground(Color.WHITE);
		acc_type4.setBounds(750,250,300,30);
		acc_type4.setFont(f3);
		bg.add(acc_type4);
		add(acc_type4);
		
		Card_Number=new JLabel("Card Number:");
		Card_Number.setBounds(500,320,300,30);
		Card_Number.setFont(f2);
		add(Card_Number);
                
		card_number=new JLabel("XXXX-XXXX-XXXX-4184");
		card_number.setBounds(750,320,300,30);
		card_number.setFont(f2);
		add(card_number);
		
		card_text1=new JLabel("(Your 16-digit Card number)");
		card_text1.setBounds(500,350,250,20);
		card_text1.setFont(f4);
		add(card_text1);
		
		card_text2=new JLabel("It would appear on ATM Card/Cheque Book and Statements");
		card_text2.setBounds(750,350,600,20);
		card_text2.setFont(f4);
		add(card_text2);
		
		PIN=new JLabel("PIN:");
		PIN.setBounds(500,400,100,30);
		PIN.setFont(f2);
		add(PIN);
		
		PIN_No=new JLabel("XXXX");
		PIN_No.setBounds(750,400,100,30);
		PIN_No.setFont(f2);
		add(PIN_No);
                
		PIN_Text=new JLabel("(4-digit password)");
		PIN_Text.setBounds(500,440,200,20);
		PIN_Text.setFont(f4);
		add(PIN_Text);
		
		Services_Required=new JLabel("Services Required:");
		Services_Required.setBounds(500,500,300,30);
		Services_Required.setFont(f2);
		add(Services_Required);
		
		Service1=new JCheckBox("ATM CARD");
                Service1.setBackground(Color.WHITE);
		Service1.setBounds(510,550,200,30);
		Service1.setFont(f3);
		add(Service1);
		
		Service2=new JCheckBox("Mobile Banking");
                Service2.setBackground(Color.WHITE);
		Service2.setBounds(510,600,200,30);
		Service2.setFont(f3);
		add(Service2);
		
		Service3=new JCheckBox("Cheque Book");
                Service3.setBackground(Color.WHITE);
		Service3.setBounds(510,650,200,30);
		Service3.setFont(f3);
		add(Service3);
		
		Service4=new JCheckBox("Internet Banking");
                Service4.setBackground(Color.WHITE);
		Service4.setBounds(760,550,200,30);
		Service4.setFont(f3);
		add(Service4);
		
		Service5=new JCheckBox("EMAIL Alerts");
                Service5.setBackground(Color.WHITE);
		Service5.setBounds(760,600,200,30);
		Service5.setFont(f3);
		add(Service5);
		
		Service6=new JCheckBox("E-Statement");
                Service6.setBackground(Color.WHITE);
		Service6.setBounds(760,650,200,30);
		Service6.setFont(f3);
		add(Service6);
		
		
		check_last=new Checkbox("I hereby declare that the above entered details correct to the best of my knowledge");
                check_last.setBackground(Color.WHITE);
		check_last.setBounds(500,720,800,30);
		check_last.setFont(f5);
		add(check_last);
                check_last.addItemListener(this);
		
		submit=new JButton("Submit");
		submit.setBackground(Color.BLACK);
		submit.setForeground(Color.WHITE);
		submit.setBounds(600,790,150,40);
		submit.setFont(f3);
		add(submit);
                submit.addActionListener(this);
                submit.setEnabled(false);
		
		cancel=new JButton("Cancel");
		cancel.setBackground(Color.BLACK);
		cancel.setForeground(Color.WHITE);
		cancel.setBounds(800,790,150,40);
		cancel.setFont(f3);
		add(cancel);
                cancel.addActionListener(this);
                
                getContentPane().setBackground(Color.WHITE);
		
	}
        
        public void itemStateChanged(ItemEvent e)
        {
            boolean on=check_last.getState();
            if(on)
            {
                submit.setEnabled(true);
            }
            else{
                submit.setEnabled(false);
            }
        }
        
        public void actionPerformed(ActionEvent ae)
        {
            if(ae.getSource()==submit){
                
                String ACCOUNT_TYPE=null;
                if(acc_type1.isSelected())
                {
                    ACCOUNT_TYPE="Saving Account";
                }
                else if(acc_type2.isSelected())
                {
                    ACCOUNT_TYPE="Fixed Deposit Account";
                }
                else if(acc_type3.isSelected())
                {
                    ACCOUNT_TYPE="Current Account";
                }
                 else if(acc_type4.isSelected())
                {
                    ACCOUNT_TYPE="Recurring Deposit Account";
                }
                Random random=new Random();
                String cardno=""+Math.abs((random.nextLong()%90000000L)+5040936000000000L);
                String PINNO=""+Math.abs((random.nextLong()%9000L)+1000L);
                String SERVICES="";
                if(Service1.isSelected())
                {
                    SERVICES+="ATM card";
                }
                else if(Service2.isSelected())
                {
                    SERVICES+="Mobile Banking";
                }
                else if(Service3.isSelected())
                {
                    SERVICES+="Cheque Book";
                }
                else if(Service4.isSelected())
                {
                    SERVICES+="Internet Banking";
                }
                else if(Service5.isSelected())
                {
                    SERVICES+="Email-Alert";
                }
                else if(Service6.isSelected())
                {
                    SERVICES+="E-statements";
                }
                try{
                    if(ACCOUNT_TYPE.equals(""))
                    {
                        JOptionPane.showMessageDialog(null, "Account type is Required");
                    }
                    else{
                        conn c=new conn();
                        String query1="insert into signupthree values('"+Formno+"','"+ACCOUNT_TYPE+"','"+cardno+"','"+PINNO+"','"+SERVICES+"') ";
                        c.s.executeUpdate(query1);
                        String query2="insert into login values('"+Formno+"','"+cardno+"','"+PINNO+"')";
                        c.s.executeUpdate(query2);
                        int initial_balance=1000;
                        String query3="insert into card values('"+PINNO+"','"+initial_balance+"')";
                        c.s.executeUpdate(query3);
//                        
                        
                        JOptionPane.showMessageDialog(null, "CardNo:"+cardno+"\nPin:"+PINNO);
                        setVisible(false);
                        maininterface mi=new maininterface();
                        mi.setSize(2000,1200);
                        mi.setVisible(true);
                    }
                }catch(Exception e)
                {
                    System.out.println(e);
                }
            }
            else if(ae.getSource()==cancel)
            {
                try{
                    conn c=new conn();
                    String query="delete from signup where Formno='"+Formno+"'";
                    c.s.executeUpdate(query);
                    query="delete from signuptwo where Formno='"+Formno+"'";
                    c.s.executeUpdate(query);
                    
                    
                }catch(Exception e)
                {
                    
                }
                setVisible(false);
                maininterface mi=new maininterface();
                mi.setSize(2000,1200);
                mi.setVisible(true);
            }
        }
	
	public static void main(String[] args) {
		Account_Details ac=new Account_Details("");
                ac.setTitle("Account Details");
		ac.setSize(2000,2000);
		ac.setVisible(true);
	}

}

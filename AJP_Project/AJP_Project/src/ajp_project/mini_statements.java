package ajp_project;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
import java.time.*;
import java.sql.*;
public class mini_statements extends JFrame{
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,date,time,location,recno,cardno,transaction,amount,balance;
    Random ran;
    long random;
    String pinno;
    mini_statements(String pinno)
    {
        setLayout(null);
        setSize(500,600);
        this.pinno=pinno;
        Font f1=new Font("Times New Roman",Font.BOLD,22);
        Font f2=new Font("Times New Roman",Font.PLAIN,17);
        Font f3=new Font("Times New Roman",Font.PLAIN,40);
        
        l1=new JLabel("ATM TRANSACTION ");
        l1.setBounds(120,50,350,30);
        l1.setFont(f1);
        add(l1);
        
        l2=new JLabel("RECORD");
        l2.setBounds(170,80,150,30);
        l2.setFont(f1);
        add(l2);
        
        l3=new JLabel("..............................................");
        l3.setBounds(10,110,800,30);
        l3.setFont(f3);
        add(l3);
        
        l4=new JLabel("DATE");
        l4.setBounds(50,150,150,30);
        l4.setFont(f2);
        add(l4);
        
        date=new JLabel();
        LocalDate localdate=LocalDate.now();
        date.setText(": "+localdate.toString());
        date.setFont(f2);
        date.setBounds(300,150,200,30);
        date.setFont(f2);
        add(date);
        
        l5=new JLabel("TIME");
        l5.setBounds(50,180,150,30);
        l5.setFont(f2);
        add(l5);
        
        time=new JLabel();
        LocalTime localTime=LocalTime.now();
        time.setText(": "+localTime.toString());
        time.setFont(f2);
        time.setBounds(300,180,200,30);
        time.setFont(f2);
        add(time);
        
        l7=new JLabel("LOCATION");
        l7.setBounds(50,210,150,30);
        l7.setFont(f2);
        add(l7);
        
        location=new JLabel(": MALKAPUR");
        location.setBounds(300,210,150,30);
        location.setFont(f2);
        add(location);
        
        l6=new JLabel("..............................................");
        l6.setBounds(10,240,800,30);
        l6.setFont(f3);
        add(l6);
        
        l8=new JLabel("RECEIPT NO");
        l8.setBounds(50,280,200,30);
        l8.setFont(f2);
        add(l8);
        
        ran=new Random();
	random= Math.abs((ran.nextLong()%9000L)+1000L);
	recno=new JLabel();
        recno.setText(": " + (random));
        recno.setFont(f2);
	recno.setBounds(300,280,200,30);
	add(recno);
        
        l9=new JLabel("CARD NO");
        l9.setBounds(50,310,200,30);
        l9.setFont(f2);
        add(l9);
        
        try{
        conn c=new conn();
        ResultSet rs=c.s.executeQuery("select CardNO from login where Pin='"+pinno+"' ");
        if(rs.next())
        {
            String cno=rs.getString("CardNO");
            cardno=new JLabel();
            cardno.setText(": ** ** ** "+cno.substring(12));
            cardno.setBounds(300,310,200,30);
            cardno.setFont(f2);
            add(cardno);
        }
        }catch(Exception e)
        {
            System.out.println(e);
        }
        
        l10=new JLabel("TRANSACTION:");
        l10.setBounds(50,340,200,30);
        l10.setFont(f2);
        add(l10);
        
        try{
        conn c=new conn();
        ResultSet rs1=c.s.executeQuery("select * from bank where pin='"+pinno+"' order by date desc");
        if(rs1.next())
        {
            transaction=new JLabel();
            String tran=rs1.getString("type");
            transaction.setText(": " + tran);
            transaction.setBounds(300,340,200,30);
            transaction.setFont(f2);
            add(transaction);
            
            String am=Integer.toString(rs1.getInt("amount"));
            amount=new JLabel();
            int ame=rs1.getInt("amount");
            amount.setText(": " + ame );
            amount.setBounds(300,370,200,30);
            amount.setFont(f2);
            add(amount);
            
            String bal=Integer.toString(rs1.getInt("balance"));
            balance=new JLabel();
            int balan=rs1.getInt("balance");
            balance.setText(": " + balan);
            balance.setBounds(300,400,200,30);
            balance.setFont(f2);
            add(balance);
        }
        }catch(Exception e)
        {
            System.out.println(e);
        }
        
        l11=new JLabel("AMOUNT:");
        l11.setBounds(50,370,200,30);
        l11.setFont(f2);
        add(l11);
        
        l12=new JLabel("CURRENT BALANCE:");
        l12.setBounds(50,400,200,30);
        l12.setFont(f2);
        add(l12);
        
        l13=new JLabel("..............................................");
        l13.setBounds(10,440,800,30);
        l13.setFont(f3);
        add(l13);
        
        l14=new JLabel("THANK YOU");
        l14.setBounds(150,490,200,30);
        l14.setFont(f1);
        add(l14);
        
    }
    public static void main(String args[])
    {
        new mini_statements("").setVisible(true);
    }
}
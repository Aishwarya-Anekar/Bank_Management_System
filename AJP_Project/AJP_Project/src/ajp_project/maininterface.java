/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajp_project;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class maininterface extends JFrame implements ActionListener
	{
	JLabel welcome,card_no,pin,logoimage;
	JTextField cardno;
	JPasswordField pintext;
	JButton signin,signup,clear;
	ImageIcon logo;	
	maininterface()
	{
		setLayout(null);
                
                Font f1=new Font("Times New Roman",Font.BOLD,70);
                Font f2=new Font("Times New Roman",Font.BOLD,45);
                Font f3=new Font("Times New Roman",Font.BOLD,25);
		Font f4=new Font("Times New Roman",Font.PLAIN,40);
                
		welcome=new JLabel("WELCOME TO ATM");
		welcome.setBounds(500,200,800,100);
		welcome.setFont(f1);
		add(welcome);
		
		logo=new ImageIcon("D:\\NetBeansProjects\\AJP_Project\\src\\ajp_project\\atmlogo.jpeg");
		logoimage=new JLabel();
		logoimage.setIcon(logo);
		logoimage.setBounds(350,180,150,150);
		add(logoimage);
                
		card_no=new JLabel("Card No:");
		card_no.setBounds(430,400,250,50);
		card_no.setFont(f2);
		add(card_no);
                
                cardno=new JTextField(30);
		cardno.setBounds(700,400,400,50);
		cardno.setFont(f4);
		add(cardno);
		
		pin=new JLabel("Pin:");
		pin.setFont(f2);
		pin.setBounds(430,500,150,50);
		add(pin);
		
		pintext=new JPasswordField(30);
		pintext.setBounds(700,500,400,50);
		pintext.setFont(f4);
		add(pintext);
		
		signin=new JButton("SIGN IN");
		signin.setForeground(Color.white);
		signin.setBackground(Color.black);
		signin.setFont(f3);
		signin.setBounds(700,630,190,50);
		add(signin);
                signin.addActionListener(this);
		
		clear=new JButton("CLEAR");
		clear.setForeground(Color.white);
		clear.setBackground(Color.black);
		clear.setFont(f3);
		clear.setBounds(900,630,190,50);
		add(clear);
                clear.addActionListener(this);
		
		signup=new JButton("SIGN UP");
		signup.setForeground(Color.white);
		signup.setBackground(Color.black);
		signup.setFont(f3);
		signup.setBounds(700,730,400,50);
		add(signup);
                 signup.addActionListener(this);
                
                getContentPane().setBackground(Color.WHITE);
	}
	
	@Override
	public void actionPerformed(ActionEvent ae) 
        {
		if(ae.getSource()==clear)
		{
                    cardno.setText("");
                    pintext.setText("");
		}
		else if(ae.getSource()==signin)
		{
                    conn c=new conn();
                    String card_number=cardno.getText();
                    String pinno=pintext.getText();
                    String query="select * from login where CardNO='"+card_number+"' and Pin='"+pinno+"'";
                    try{
                        ResultSet rs=c.s.executeQuery(query);
                        if(rs.next())
                        {
                            setVisible(false);
                            new Transaction(pinno).setVisible(true);
                        }
                        else{
                            JOptionPane.showMessageDialog(null, "Incorrect Card No or Pin");
                        }
                    }catch(Exception e)
                    {
                        System.out.println(e);
                    }
		}
		else if(ae.getSource()==signup)
		{
			
                        personaldetails p=new personaldetails();
                        p.setSize(2000,1200);
                        p.setVisible(true);
                        setVisible(false);
		}
	}
        public static void main(String[] args) 
        {
		maininterface mi=new maininterface();
		mi.setVisible(
		true);
		mi.setTitle("ATM Simulator system");
		mi.setSize(2000,1200);
	}

}
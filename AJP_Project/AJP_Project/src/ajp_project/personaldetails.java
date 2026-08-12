/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajp_project;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.util.Date;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
public class personaldetails extends JFrame implements ActionListener{
	JLabel logoimg,appform,persondet,name,fname,dob,gender,email,marital,address,city,pincode,state,Mobile;
	JTextField t1,t2,t3,t4,t5,t6,t7,t8;
	JRadioButton male,female,married,unmarried,other;
	JButton next;
	ImageIcon logo;
        JDateChooser D_O_B;
        Random ran;
        long random;
	personaldetails()
	{
		setLayout(null);
                
                Font f1=new Font("Times New Roman",Font.BOLD,50);
		Font f2=new Font("Times new Roman",Font.BOLD,35);
                Font f3=new Font("Times New Roman",Font.BOLD,25);
		Font f4=new Font("Times New Roman",Font.PLAIN,25);
                
		ran=new Random();
		random= Math.abs((ran.nextLong()%9000L)+1000L);
		appform=new JLabel("APPLICATION FORM NO. "+random);
		appform.setBounds(500,50,800,50);
		appform.setFont(f1);
		add(appform);
                
		logo=new ImageIcon("D:\\NetBeansProjects\\AJP_Project\\src\\ajp_project\\atmlogo_100.jpeg");
		logoimg=new JLabel();
		logoimg.setIcon(logo);
		logoimg.setBounds(350,30,100,100);
		add(logoimg);
                
		persondet=new JLabel("Page 1: Personal Details");
		persondet.setFont(f2);
		persondet.setBounds(700,110,400,35);
		add(persondet);
                
		name=new JLabel("Name:");
		name.setFont(f3);
		name.setBounds(450,200,100,30);
		add(name);
                
		t1=new JTextField(30);
		t1.setFont(f4);
		t1.setBounds(700,200,500,30);
		add(t1);
                
		fname=new JLabel("Father's Name:");
		fname.setFont(f3);
		fname.setBounds(450,270,200,30);
		add(fname);
		
		t2=new JTextField(30);
		t2.setFont(f4);
		t2.setBounds(700,270,500,30);
		add(t2);
                
		dob=new JLabel("Date of Birth:");
		dob.setFont(f3);
		dob.setBounds(450,330,200,30);
		add(dob);
                
                D_O_B=new JDateChooser();
                D_O_B.setBounds(700,330,500,30);
                D_O_B.setFont(f3);
                add(D_O_B);
                
		gender=new JLabel("Gender:");
		gender.setFont(f3);
		gender.setBounds(450,390,200,30);
		add(gender);
                
		ButtonGroup bg=new ButtonGroup();
		male=new JRadioButton("Male");
		male.setFont(f4);
		bg.add(male);
                male.setBackground(Color.white);
		male.setBounds(700,390,100,30);
		add(male);
                
		female=new JRadioButton("Female");
		female.setFont(f4);
		bg.add(female);
                female.setBackground(Color.white);
		female.setBounds(860,390,100,30);
		add(female);
                
		other=new JRadioButton("Other");
		other.setFont(f4);
		bg.add(other);
                other.setBackground(Color.white);
		other.setBounds(1020,390,100,30);
		add(other);
                
		email=new JLabel("Email Address:");
		email.setFont(f3);
		email.setBounds(450,450,200,30);
		add(email);
                
		t3=new JTextField(30);
		t3.setFont(f4);
		t3.setBounds(700,450,500,30);
		add(t3);
                
                Mobile=new JLabel("Mobile Number:");
		Mobile.setFont(f3);
		Mobile.setBounds(450,510,200,30);
		add(Mobile);
                
		t8=new JTextField(30);
		t8.setFont(f4);
		t8.setBounds(700,510,500,30);
		add(t8);
                
		marital=new JLabel("Marital Status:");
		marital.setFont(f3);
		marital.setBounds(450,570,200,30);
		add(marital);
                
		ButtonGroup bg1=new ButtonGroup();
		married=new JRadioButton("Married");
		bg1.add(married);
                married.setBackground(Color.white);
		married.setFont(f4);
		married.setBounds(700,570,150,30);
		add(married);
                
		unmarried=new JRadioButton("Unmarried");
		unmarried.setFont(f4);
		bg1.add(unmarried);
                unmarried.setBackground(Color.white);
		unmarried.setBounds(860,570,150,30);
		add(unmarried);
                
		address=new JLabel("Address:");
		address.setFont(f3);
		address.setBounds(450,630,200,30);
		add(address);
                
		t4=new JTextField(30);
		t4.setFont(f4);
		t4.setBounds(700,630,500,30);
		add(t4);
                
		city=new JLabel("City:");
		city.setFont(f3);
		city.setBounds(450,690,200,30);
		add(city);
                
		t5=new JTextField(30);
		t5.setFont(f4);
		t5.setBounds(700,690,500,30);
		add(t5);
                
		pincode=new JLabel("Pin Code:");
		pincode.setFont(f3);
		pincode.setBounds(450,750,200,30);
		add(pincode);
                
		t6=new JTextField(30);
		t6.setFont(f4);
		t6.setBounds(700,750,500,30);
		add(t6);
                
		state=new JLabel("State:");
		state.setFont(f3);
		state.setBounds(450,810,200,30);
		add(state);
                
		t7=new JTextField(30);
		t7.setFont(f4);
		t7.setBounds(700,810,500,30);
		add(t7);
                
		next=new JButton("Next");
		next.setFont(f3);
		next.setForeground(Color.WHITE);
		next.setBackground(Color.BLACK);
		next.setBounds(1000,870,190,40);
		add(next);
                next.addActionListener(this);
                getContentPane().setBackground(Color.WHITE);
	}
        public void actionPerformed(ActionEvent ae)
        {
            Date date=new Date();
            int current_year=date.getYear();
            Date birth_date=D_O_B.getDate();
            int year=birth_date.getYear();
            if(year>=current_year && year<=1950)
            {
                JOptionPane.showMessageDialog(null, "Invalid Date of Birth. Please enter a valid Date of Birth.");
                return;
            }
            String Formno="" + random;  //long
            String Name = t1.getText();
            String Father_name=t2.getText();
            String Date_of_birth= ((JTextField)D_O_B.getDateEditor().getUiComponent()).getText();
            String Gender=null;
            if(male.isSelected())
            {
                Gender="Male";
            }
            else if(female.isSelected())
            {
                Gender="Female";
            }
            else if(other.isSelected()){
                Gender="Other";
            }
            String Email=t3.getText();
            
            if (!isValidEmail(Email)) {
                JOptionPane.showMessageDialog(null, "Invalid email address. Please enter a valid email.");
                return; // Stop processing if the email is invalid
            }

            
            String Marital_Status=null;
            if(married.isSelected())
            {
                Marital_Status="Married";
            }
            else if(unmarried.isSelected())
            {
                Marital_Status="Unmarried";
            }
            String Address=t4.getText();
            String City=t5.getText();
            String State=t7.getText();
            String Pin=t6.getText();
            
            String mobileNumber = t8.getText(); 
            
            if (!isValidMobileNumber(mobileNumber)) {
                JOptionPane.showMessageDialog(null, "Invalid mobile number. Please enter a valid 10-digit mobile number.");
            }
            
            
            if (!isValidPinCode(Pin)) {
            JOptionPane.showMessageDialog(null, "Invalid PIN code. Please enter a 6-digit PIN code.");
            return; 
            }
            
            
            
            try{
                if(Name.equals(""))
                {
                    JOptionPane.showMessageDialog(null, "Name is Required");
                }
                else{
                    conn c=new conn();
                    String query="insert into signup values('"+Formno+"','"+Name+"','"+Father_name+"','"+Date_of_birth+"','"+Gender+"','"+Email+"','"+Marital_Status+"','"+Long.parseLong(mobileNumber)+"','"+Address+"','"+City+"','"+Pin+"','"+State+"') ";
                    c.s.executeUpdate(query);
                    Additional_details a= new Additional_details(Formno);
                    a.setSize(2000,1200);
                   a.setVisible(true);
                   setVisible(false);
                }
                
            }catch(Exception e)
            {
                System.out.println(e);
            }
        }

        public boolean isValidPinCode(String pinCode) {
            return pinCode.matches("^[1-9]\\d{5}$");
        }
        
        public boolean isValidEmail(String email) {
            // Regular expression for a valid email address
            String regex = "^[a-z0-9+_.-]+@(.+)$";
            return email.matches(regex);
        }
        
        public boolean isValidMobileNumber(String mobileNumber) {
            String regex = "^[789][0-9]{9}$";
            return mobileNumber.matches(regex);
        }
        
	public static void main(String args[])
	{
		personaldetails pd=new personaldetails();
		pd.setVisible(true);
		pd.setTitle("Personal Details");
		pd.setSize(2000,1200);
	}

}
		
               
                
		
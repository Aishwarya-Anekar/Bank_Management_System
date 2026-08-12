package ajp_project;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
public class Additional_details extends JFrame implements ActionListener{
    JLabel logoimg,Page,Form_No,Religion,Category,Income,Education1,Education2,Occupation,PAN_Number,Aadhar_Number,Senior_Citizen,Existing_Account;
    JComboBox religion,category,income,education,occupation;
    JTextField pan_number,aadhar_number;
    JRadioButton Senior_Yes,Senior_No,Existing_Yes,Existing_No;
    JButton Next_Page;
    ImageIcon logo;
    String Formno;
    Additional_details(String Formno)
    {
        setLayout(null);
        setTitle("Additional Details");
        setSize(2000,2000);
        setVisible(true);
        this.Formno=Formno;
        Font f1=new Font("Times New Roman",Font.BOLD,40);
        Font f2=new Font("Times New Roman",Font.BOLD,25);
        Font f3=new Font("Times New Roman",Font.PLAIN,25);
                
	Page=new JLabel("Page 2: Additional Details");
	Page.setBounds(600,70,600,50);
	Page.setFont(f1);
	add(Page);
                
	logo=new ImageIcon("D:\\NetBeansProjects\\AJP_Project\\src\\ajp_project\\atmlogo.jpeg");
	logoimg=new JLabel();
	logoimg.setIcon(logo);
	logoimg.setBounds(450,40,100,100);
	add(logoimg);
                
	Religion=new JLabel("Religion:");
	Religion.setBounds(450,190,100,30);
	Religion.setFont(f2);
	add(Religion);
                
	String religion_arr[]= {"Hindu","Muslim","Sikh","Cristhan"};
	religion=new JComboBox(religion_arr);
	religion.setBounds(700,190,500,30);
	religion.setFont(f3);
	add(religion);
	
	Category=new JLabel("Category:");
	Category.setBounds(450,250,150,30);
	Category.setFont(f2);
	add(Category);
		
	String category_arr[]= {"General","OBC","SC","ST","Other"};
	category=new JComboBox(category_arr);
	category.setBounds(700,250,500,30);
	category.setFont(f3);
	add(category);
		
	Income=new JLabel("Income:");
	Income.setBounds(450,310,150,30);
	Income.setFont(f2);
	add(Income);
                
	String income_arr[]= {"Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000","Above 10,00,000"};
	income=new JComboBox(income_arr);
	income.setBounds(700,310,500,30);
	income.setFont(f3);
	add(income);
		
	Education1=new JLabel("Educational ");
	Education1.setBounds(450,370,200,30);
	Education1.setFont(f2);
	add(Education1);
                
	Education2=new JLabel("Qualifications:");
	Education2.setBounds(450,400,200,30);
	Education2.setFont(f2);
	add(Education2);
		
	String Education_arr[]= {"Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
	education=new JComboBox(Education_arr);
	education.setBounds(700,370,500,30);
	education.setFont(f3);
	add(education);
		
	Occupation=new JLabel("Occupation:");
	Occupation.setBounds(450,460,200,30);
	Occupation.setFont(f2);
        add(Occupation);
		
	String occupation_arr[]= {"Salaried","Self-Employmed","Business","Student","Retired","Others"};
	occupation=new JComboBox(occupation_arr);
	occupation.setBounds(700,460,500,30);
	occupation.setFont(f3);
	add(occupation);
		
	PAN_Number=new JLabel("PAN Number:");
	PAN_Number.setBounds(450,520,200,30);
	PAN_Number.setFont(f2);
	add(PAN_Number);
		
	pan_number=new JTextField(30);
	pan_number.setBounds(700,520,500,30);
	pan_number.setFont(f3);
	add(pan_number);
		
	Aadhar_Number=new JLabel("Aadhar Number:");
	Aadhar_Number.setBounds(450,580,200,30);
	Aadhar_Number.setFont(f2);
	add(Aadhar_Number);
		
	aadhar_number=new JTextField(30);
	aadhar_number.setBounds(700,580,500,30);
	aadhar_number.setFont(f3);
	add(aadhar_number);
	Senior_Citizen=new JLabel("Senior Citizen:");
	Senior_Citizen.setBounds(450,640,200,30);
	Senior_Citizen.setFont(f2);
	add(Senior_Citizen);
                
	ButtonGroup bg1=new ButtonGroup();
	Senior_Yes=new JRadioButton("Yes");
        Senior_Yes.setBackground(Color.WHITE);
	Senior_Yes.setBounds(700,640,100,30);
	Senior_Yes.setFont(f3);
	bg1.add(Senior_Yes);
	add(Senior_Yes);
		
	Senior_No=new JRadioButton("No");
        Senior_No.setBackground(Color.WHITE);
	Senior_No.setBounds(800,640,100,30);
	Senior_No.setFont(f3);
	bg1.add(Senior_No);
	add(Senior_No);
		
	Existing_Account=new JLabel("Existing Account:");
	Existing_Account.setBounds(450,700,200,30);
	Existing_Account.setFont(f2);
	add(Existing_Account);
		
        ButtonGroup bg=new ButtonGroup();
	Existing_Yes=new JRadioButton("Yes");
        Existing_Yes.setBackground(Color.WHITE);
	Existing_Yes.setBounds(700,700,100,30);
	Existing_Yes.setFont(f3);
	bg.add(Existing_Yes);
	add(Existing_Yes);
                
	Existing_No=new JRadioButton("No");
        Existing_No.setBackground(Color.WHITE);
	Existing_No.setBounds(800,700,100,30);
	Existing_No.setFont(f3);
	bg.add(Existing_No);
	add(Existing_No);
		
	Next_Page=new JButton("Next");
	Next_Page.setBounds(1100,800,150,50);
	Next_Page.setFont(f3);
	Next_Page.setBackground(Color.BLACK);
	Next_Page.setForeground(Color.WHITE);
	add(Next_Page);
        Next_Page.addActionListener(this);
                
        getContentPane().setBackground(Color.WHITE);
		
    }
        
    public void actionPerformed(ActionEvent ae)
    {
        String RELIGION=(String)religion.getSelectedItem();
        String CATEGORY=(String)category.getSelectedItem();
        String INCOME=(String)income.getSelectedItem();
        String EDUCATION=(String)education.getSelectedItem();
        String OCCUPATION=(String)occupation.getSelectedItem();
        String senior=null;
        if(Senior_Yes.isSelected())
        {
            senior="Yes";
        }
        else if(Senior_No.isSelected())
        {
            senior="No";
        }
        String EXISTING_ACCOUNT=null;
        if(Existing_Yes.isSelected())
        {
            EXISTING_ACCOUNT="Yes";
        }
        else if(Existing_No.isSelected())
        {
            EXISTING_ACCOUNT="No";
        }
        String PAN=pan_number.getText();
        
        if ( isValidPAN(PAN)|| PAN.equals("")) {
           
        }
        else{
            JOptionPane.showMessageDialog(null, "Invalid PAN number. Please enter a valid PAN.");
            return; // Stop processing if PAN is invalid
        }

        
        String AADHARNO=aadhar_number.getText();
            
//        if (!isValidAadhar(AADHARNO)) {
//            JOptionPane.showMessageDialog(null, "Invalid Aadhar number. Please enter a valid Aadhar number.");
//            return; // Stop processing if Aadhar is invalid
//        }
        
        try{
            conn c=new conn();
            String query="insert into signuptwo values('"+Formno+"','"+RELIGION+"','"+CATEGORY+"','"+INCOME+"','"+EDUCATION+"','"+OCCUPATION+"','"+senior+"','"+EXISTING_ACCOUNT+"','"+PAN+"','"+AADHARNO+"') ";
            c.s.executeUpdate(query);
            Account_Details ad=new Account_Details(Formno);
            ad.setSize(2000,1200);
            ad.setVisible(true);
            setVisible(false);
            
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }
    
    public boolean isValidPAN(String pan) {
        // Regular expression for a valid PAN number
        
        
        String regex = "[A-Z]{5}[0-9]{4}[A-Z]{1}" ;
        return pan.matches(regex);
    }
    
//    public boolean isValidAadhar(String aadhar) {
//        // Regular expression for a valid Aadhar number
//        String regex = "^[2-9]{1}[0-9]{11}$";
//        return aadhar.matches(regex);
//    }
        
    public static void main(String[] args) 
    {
	Additional_details ad=new Additional_details(" ");
    }

}

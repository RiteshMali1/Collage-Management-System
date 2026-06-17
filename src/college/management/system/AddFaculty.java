package college.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;


public class AddFaculty extends JFrame implements ActionListener {

    JTextField textName,textPhone,textAddress,textEmail,textAdhar,textM10,textM12,textAge;
    JLabel empText;
    JDateChooser cdob;
    JComboBox courseBox, departmentBox;
    JButton Submit, Cancel;

    Random ran = new Random();
    Long f4 = Math.abs((ran.nextLong() % 9000L) + 1000L);

    AddFaculty(){

        getContentPane().setBackground(new Color(166,164,252));

        JLabel heading = new JLabel("New Teacher Details");
        heading.setBounds(250,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,50));
        add(heading);

        JLabel Name = new JLabel("Full Name");
        Name.setBounds(50,150,140,30);
        Name.setFont(new Font("serif",Font.BOLD,30));
        add(Name);

        textName = new JTextField();
        textName.setBounds(250,150,200,30);
        add(textName);

        JLabel Phone = new JLabel("Phone No.");
        Phone.setBounds(480,140,200,40);
        Phone.setFont(new Font("serif",Font.BOLD,30));
        add(Phone);

        textPhone = new JTextField();
        textPhone.setBounds(650,150,200,30);
        add(textPhone);

        JLabel EmployeeID = new JLabel("Employee ID");
        EmployeeID.setBounds(50,220,200,30);
        EmployeeID.setFont(new Font("serif",Font.BOLD,30));
        add(EmployeeID);

        empText = new JLabel(""+f4);
        empText.setBounds(250,220,150,30);
        empText.setFont(new Font("serif",Font.BOLD,30));
        add(empText);

        JLabel Email = new JLabel("Email ID");
        Email.setBounds(480,220,120,30);
        Email.setFont(new Font("serif",Font.BOLD,30));
        add(Email);

        textEmail = new JTextField();
        textEmail.setBounds(650,220,200,30);
        add(textEmail);

        JLabel Address = new JLabel("Address");
        Address.setBounds(50,280,150,30);
        Address.setFont(new Font("serif",Font.BOLD,30));
        add(Address);

        textAddress = new JTextField();
        textAddress.setBounds(250,280,200,30);
        add(textAddress);

        JLabel Adhar = new JLabel("Adhar No.");
        Adhar.setBounds(480,280,150,30);
        Adhar.setFont(new Font("serif",Font.BOLD,30));
        add(Adhar);

        textAdhar = new JTextField();
        textAdhar.setBounds(650,280,200,30);
        add(textAdhar);


        JLabel M10 = new JLabel("Class X (%)");
        M10.setBounds(50,340,200,30);
        M10.setFont(new Font("serif",Font.BOLD,30));
        add(M10);

        textM10 = new JTextField();
        textM10.setBounds(250,340,200,30);
        add(textM10);

        JLabel M12 = new JLabel("Class XII (%)");
        M12.setBounds(480,340,200,30);
        M12.setFont(new Font("serif",Font.BOLD,25));
        add(M12);

        textM12 = new JTextField();
        textM12.setBounds(650,340,200,30);
        add(textM12);

        JLabel dob = new JLabel("Date Of Birth");
        dob.setBounds(50,400, 200,30);
        dob.setFont(new Font("serif",Font.BOLD,30));
        add(dob);

        cdob = new JDateChooser();
        cdob.setBounds(250,400,200,30);
        add(cdob);


        JLabel Age = new JLabel("Age");
        Age.setBounds(480,400,200,30);
        Age.setFont(new Font("serif",Font.BOLD,30));
        add(Age);

        textAge = new JTextField();
        textAge.setBounds(650,400,200,30);
        add(textAge);

        JLabel Qualification = new JLabel("Qualification");
        Qualification.setBounds(50,460,200,30);
        Qualification.setFont(new Font("serif",Font.BOLD,30));
        add(Qualification);

        String course[] = {"BSC","MSC","B.Tech","M.Tech","BBA","MBA","BCA","MCA","Bcom","Mcom"};
        courseBox = new JComboBox(course);
        courseBox.setBounds(250,460,200,30);
        courseBox.setBackground(Color.white);
        add(courseBox);

        JLabel department = new JLabel("Department");
        department.setBounds(480,460,200,30);
        department.setFont(new Font("serif",Font.BOLD,30));
        add(department);

        String Department[] = {"Computer Science","Electronics","Mechanical","Civil","IT","Botany","Chemistry","Physics","Micro Biology","Zoology"};
        departmentBox = new JComboBox(Department);
        departmentBox.setBounds(650,460,200,30);
        departmentBox.setBackground(Color.white);
        add(departmentBox);

        Submit = new JButton("Submit");
        Submit.setBounds(220,550,200,40);
        Submit.setBackground(Color.BLACK);
        Submit.setForeground(Color.white);
        Submit.addActionListener(this);
        add(Submit);

        Cancel = new JButton("Cancel");
        Cancel.setBounds(500,550,200,40);
        Cancel.setBackground(Color.BLACK);
        Cancel.setForeground(Color.WHITE);
        Cancel.addActionListener(this);
        add(Cancel);


        setSize(900,700);
        setLocation(330,50);
        setLayout(null);
        setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == Submit){
            String EmployeeID = empText.getText();
                String Name = textName.getText();
                String Phone = textPhone.getText();
                String DoB = ((JTextField)cdob.getDateEditor().getUiComponent()).getText();
                String Address = textAddress.getText();
                String Email = textEmail.getText();
                String Adhar = textAdhar.getText();
                String X = textM10.getText();
                String XII = textM12.getText();
                String Age = textAge.getText();
                String Course = (String) courseBox.getSelectedItem();
                String Department = (String) departmentBox.getSelectedItem();
                try{
                    String q = "insert into teacher values('"+EmployeeID+"','"+Name+"','"+Phone+"','"+DoB+"','"+Address+"','"+Age+"','"+Email+"','"+Adhar+"','"+X+"','"+XII+"','"+Course+"','"+Department+"')";
                    connection c = new connection();
                    c.statement.executeUpdate(q);
                    JOptionPane.showMessageDialog(null,"Details Inserted");
                    setVisible(false);

                }catch (Exception E){
                    E.printStackTrace();
                }
            }else {
                setVisible(false);
        }
    }


    public static void main(String[] args){
        new AddFaculty ();
    }
}

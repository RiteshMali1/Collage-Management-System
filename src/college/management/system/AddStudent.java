package college.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddStudent extends JFrame implements ActionListener {

    JTextField textName,textPhone,textAddress,textEmail,textAdhar,textM10,textM12,textAge;
    JLabel rollText;
    JDateChooser cdob;
    JComboBox courseBox, branchBox;
    JButton Submit, Cancel;

    Random ran = new Random();
    Long f4 = Math.abs((ran.nextLong() % 9000L) + 1000L);


    AddStudent(){
        getContentPane().setBackground(new Color(128,176,252));

        JLabel heading = new JLabel("New Student Details ");
        heading.setBounds(250,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,50));
        add(heading);

        JLabel RollNo = new JLabel("Roll Number");
        RollNo.setBounds(50,220,200,30);
        RollNo.setFont(new Font("serif",Font.BOLD,30));
        add(RollNo);

        rollText = new JLabel(""+f4);
        rollText.setBounds(250,220,150,30);
        rollText.setFont(new Font("serif",Font.BOLD,30));
        add(rollText);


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

        JLabel DoB = new JLabel("Date Of Birth");
        DoB.setBounds(50,400, 200,30);
        DoB.setFont(new Font("serif",Font.BOLD,30));
        add(DoB);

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

        JLabel Course = new JLabel("Course");
        Course.setBounds(50,460,200,30);
        Course.setFont(new Font("serif",Font.BOLD,30));
        add(Course);

        String course[] = {"BSC","MSC","B.Tech","M.Tech","BBA","MBA","BCA","MCA","Bcom","Mcom"};
        courseBox = new JComboBox(course);
        courseBox.setBounds(250,460,200,30);
        courseBox.setBackground(Color.white);
        add(courseBox);

        JLabel Branch = new JLabel("Branch");
        Branch.setBounds(480,460,200,30);
        Branch.setFont(new Font("serif",Font.BOLD,30));
        add(Branch);

        String branch[] = {"Computer Science","Electronics","Mechanical","Civil","IT","Botany","Chemistry","Physics","Micro Biology","Zoology"};
        branchBox = new JComboBox(branch);
        branchBox.setBounds(650,460,200,30);
        branchBox.setBackground(Color.white);
        add(branchBox);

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
        setLocation(350,50);
        setLayout(null);
        setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Submit){
            String RollNo = rollText.getText();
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
            String Branch = (String) branchBox.getSelectedItem();
            try{
                String q = "insert into student values('"+RollNo+"','"+Name+"','"+Phone+"','"+DoB+"','"+Address+"','"+Age+"','"+Email+"','"+Adhar+"','"+X+"','"+XII+"','"+Course+"','"+Branch+"')";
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

    public static void main(String[] args) {
        new AddStudent();

    }
}

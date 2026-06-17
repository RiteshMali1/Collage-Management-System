package college.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.*;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executor;

public class UpdateTeacher extends JFrame implements ActionListener {
    JTextField textPhone,textAddress,textEmail,textadhar,textAge,textcourse,textbranch;

    JLabel empText;

    JButton Submit, Cancel;
    Choice EmployeeID1;

    UpdateTeacher(){


        getContentPane().setBackground(new Color(230,210,252));

        JLabel heading = new JLabel("Update Teacher Details");
        heading.setBounds(50,10,500,50);
        heading.setFont(new Font("serif",Font.BOLD,30));
        add(heading);

        JLabel EmployeeID = new JLabel("Select Employee ID");
        EmployeeID.setBounds(50,100,200,20);
        EmployeeID.setFont(new Font("serif",Font.PLAIN,20));
        add(EmployeeID);

        EmployeeID1 = new Choice();
        EmployeeID1.setBounds(250,100,200,20);
        add(EmployeeID1);

        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("select * from teacher");
            while (resultSet.next()){
                EmployeeID1.add(resultSet.getString("EmployeeID"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel Name = new JLabel("Full Name");
        Name.setBounds(50,150,140,30);
        Name.setFont(new Font("serif",Font.BOLD,30));
        add(Name);

        JLabel textname = new JLabel();
        textname.setBounds(250,150,200,30);
        add(textname);

        JLabel phone = new JLabel("Phone No.");
        phone.setBounds(480,140,200,40);
        phone.setFont(new Font("serif",Font.BOLD,30));
        add(phone);

        textPhone = new JTextField();
        textPhone.setBounds(650,150,200,30);
        add(textPhone);

        JLabel EMPIDD = new JLabel("Employee ID");
        EMPIDD.setBounds(50,220,200,30);
        EMPIDD.setFont(new Font("serif",Font.BOLD,30));
        add(EMPIDD);

        empText = new JLabel();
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

        textadhar = new JTextField();
        textadhar.setBounds(650,280,200,30);
        add(textadhar);


        JLabel M10 = new JLabel("Class X (%)");
        M10.setBounds(50,340,200,30);
        M10.setFont(new Font("serif",Font.BOLD,30));
        add(M10);

        JLabel textM10 = new JLabel();
        textM10.setBounds(250,340,200,30);
        add(textM10);

        JLabel M12 = new JLabel("Class XII (%)");
        M12.setBounds(480,340,200,30);
        M12.setFont(new Font("serif",Font.BOLD,25));
        add(M12);

        JLabel textM12 = new JLabel();
        textM12.setBounds(650,340,200,30);
        add(textM12);

        JLabel DoB = new JLabel("Date Of Birth");
        DoB.setBounds(50,400, 200,30);
        DoB.setFont(new Font("serif",Font.BOLD,30));
        add(DoB);

        JLabel dobdob = new JLabel();
        dobdob.setBounds(250,400,150,30);
        add(dobdob);


        JLabel Age = new JLabel("Age");
        Age.setBounds(480,400,200,30);
        Age.setFont(new Font("serif",Font.BOLD,30));
        add(Age);

        JLabel textAge = new JLabel();
        textAge.setBounds(650,400,200,30);
        add(textAge);

        JLabel Qualification = new JLabel("Qualification");
        Qualification.setBounds(50,460,200,30);
        Qualification.setFont(new Font("serif",Font.BOLD,30));
        add(Qualification);

        textcourse = new JTextField();
        textcourse.setBounds(250,460,200,30);
        add(textcourse);


        JLabel department = new JLabel("Department");
        department.setBounds(480,460,200,30);
        department.setFont(new Font("serif",Font.BOLD,30));
        add(department);

        textbranch = new JTextField();
        textbranch.setBounds(650,460,200,30);
        add(textbranch);

        try {
            connection c = new connection();
            String query = "select * from teacher where EmployeeID = '"+EmployeeID1.getSelectedItem()+"'";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()){
                empText.setText(resultSet.getString("EmployeeID"));
                textname.setText(resultSet.getString("Name"));
                textPhone.setText(resultSet.getString("PhoneNo"));
                dobdob.setText(resultSet.getString("DoB"));
                textAddress.setText(resultSet.getString("Address"));
                textAge.setText(resultSet.getString("Age"));
                textEmail.setText(resultSet.getString("Email"));
                textadhar.setText(resultSet.getString("Adhar"));
                textM10.setText(resultSet.getString("ClassX"));
                textM12.setText(resultSet.getString("ClassXII"));
                textcourse.setText(resultSet.getString("Education"));
                textbranch.setText(resultSet.getString("Department"));

            }

        }catch (Exception E){
            E.printStackTrace();
        }


        EmployeeID1.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    connection c = new connection();
                    String query = "select * from teacher where EmployeeID = '" + EmployeeID1.getSelectedItem() + "'";
                    ResultSet resultSet = c.statement.executeQuery(query);
                    while (resultSet.next()) {
                        empText.setText(resultSet.getString("EmployeeID"));
                        textname.setText(resultSet.getString("Name"));
                        textPhone.setText(resultSet.getString("PhoneNo"));
                        dobdob.setText(resultSet.getString("DoB"));
                        textAddress.setText(resultSet.getString("Address"));
                        textAge.setText(resultSet.getString("Age"));
                        textEmail.setText(resultSet.getString("Email"));
                        textadhar.setText(resultSet.getString("Adhar"));
                        textM10.setText(resultSet.getString("ClassX"));
                        textM12.setText(resultSet.getString("ClassXII"));
                        textcourse.setText(resultSet.getString("Education"));
                        textbranch.setText(resultSet.getString("Department"));
                    }
                } catch (Exception E) {
                    E.printStackTrace();
                }

            }
                });
        Submit = new JButton("Update");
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
            String EmployeeID = empText.getText();
            String Address = textAddress.getText();
            String PhoneNo = textPhone.getText();
            String Email = textEmail.getText();
            String course = textcourse.getText();
            String branch = textbranch.getText();

            try {
                String Q = "update teacher set Address = '"+Address+"', PhoneNo = '"+PhoneNo+"', Email = '"+Email+"', Education = '"+course+"', Department = '"+branch+"' where EmployeeID = '"+EmployeeID+"'";
                connection c = new connection();
                c.statement.executeUpdate(Q);

                JOptionPane.showMessageDialog(null,"Details Updated");
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new UpdateTeacher();

    }
}

package college.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class StudentFeeForm extends JFrame implements ActionListener {

    Choice CrollNumber;

    JComboBox courseBox, branchBox, semesterBox;

    JLabel totalAmoumt;

    JButton pay, update, back;

    StudentFeeForm(){

        getContentPane().setBackground(new Color(210,252,251));

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/fee.png"));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(400,50,500,300);
        add(img);

        JLabel roolNumber = new JLabel("Select Roll No:-");
        roolNumber.setBounds(40,60,150,20);
        roolNumber.setFont(new Font("Tahoma",Font.BOLD,16));
        add(roolNumber);

        CrollNumber = new Choice();
        CrollNumber.setBounds(220,60,150,20);
        add(CrollNumber);

        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("select * from student");
            while (resultSet.next()) {
                CrollNumber.add(resultSet.getString("RollNo"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel Name = new JLabel("Full Name:-");
        Name.setBounds(40,110,200,20);
        Name.setFont(new Font("Tahoma",Font.BOLD,16));
        add(Name);

        JLabel textName = new JLabel();
        textName.setBounds(220,110,150,20);
        textName.setFont(new Font("Tahoma",Font.BOLD,16));
        add(textName);


        try {
            connection c = new connection();
            String query = "select * from student where RollNo = '"+CrollNumber.getSelectedItem()+"'";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()) {
                textName.setText(resultSet.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        CrollNumber.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {

                try {
                    connection c = new connection();
                    String query = "select * from student where RollNo = '"+CrollNumber.getSelectedItem()+"'";
                    ResultSet resultSet = c.statement.executeQuery(query);
                    while (resultSet.next()) {
                        textName.setText(resultSet.getString("name"));
                    }

                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        });

        JLabel Course = new JLabel("Course:-");
        Course.setBounds(40,160,150,20);
        Course.setFont(new Font("Tahoma",Font.BOLD,16));
        add(Course);

        String course[] = {"BSC","MSC","B.Tech","M.Tech","BBA","MBA","BCA","MCA","Bcom","Mcom"};
        courseBox = new JComboBox(course);
        courseBox.setBounds(220,160,150,20);
        courseBox.setBackground(Color.white);
        add(courseBox);

        JLabel Branch = new JLabel("Branch:-");
        Branch.setBounds(40,210,150,20);
        Branch.setFont(new Font("Tahoma",Font.BOLD,16));
        add(Branch);

        String branch[] = {"Computer Science","Electronics","Mechanical","Civil","IT","Botany","Chemistry","Physics","Micro Biology","Zoology"};
        branchBox = new JComboBox(branch);
        branchBox.setBounds(220,210,150,20);
        branchBox.setBackground(Color.white);
        add(branchBox);

        JLabel textsemester = new JLabel("Semester:-");
        textsemester.setBounds(40,260,150,20);
        textsemester.setFont(new Font("Tahoma",Font.BOLD,16));
        add(textsemester);

        String semester[] = {"semester1","semester2","semester3","semester4","semester5","semester6","semester7","semester8"};
        semesterBox = new JComboBox<>(semester);
        semesterBox.setBounds(220,260,150,20);
        semesterBox.setBackground(Color.white);
        add(semesterBox);

        JLabel total = new JLabel("Tootal Payable:- ");
        total.setBounds(40,310,150,20);
        total.setFont(new Font("Tahoma",Font.BOLD,16));
        add(total);

        totalAmoumt = new JLabel();
        totalAmoumt.setBounds(220,310,150,20);
        add(totalAmoumt);


        update = new JButton("Update");
        update.setBounds(30,380,100,25);
        update.addActionListener(this);
        add(update);

        pay = new JButton("Pay");
        pay.setBounds(150,380,100,25);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.setBounds(270,380,100,25);
        back.addActionListener(this);
        add(back);


        setSize(900,500);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == update){
            String course = (String) courseBox.getSelectedItem();
            String semester = (String) semesterBox.getSelectedItem();

            try {
                connection c = new connection();
                ResultSet resultSet = c.statement.executeQuery("select * from fee where course = '"+course+"'");
                while( resultSet.next()){
                    totalAmoumt.setText(resultSet.getString(semester));
                }
            } catch (Exception E) {
                E.printStackTrace();
            }
        }else if (e.getSource() == pay){
            String RollNo = CrollNumber.getSelectedItem();
            String course = (String) courseBox.getSelectedItem();
            String semester = (String) semesterBox.getSelectedItem();
            String branch = (String) branchBox.getSelectedItem();
            String total = totalAmoumt.getText();

            try {
                connection c = new connection();
                String Q = "insert into feecollege values('"+RollNo+"', '"+course+"', '"+branch+"', '"+semester+"', '"+total+"')";
                c.statement.executeUpdate(Q);
                JOptionPane.showMessageDialog(null,"Fees Submmited Sucessfully");

            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new StudentFeeForm();
    }
}

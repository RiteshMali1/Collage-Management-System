package college.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class EnterMarks extends JFrame implements ActionListener {
        Choice choiceRollNo;

        JComboBox comboBox;

        JTextField sub1, sub2, sub3, sub4, sub5, marks1, marks2, marks3, marks4, marks5;

        JButton Submit, Cancel;
    EnterMarks(){


        getContentPane().setBackground(new Color(252,245,210));
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/exam.png"));
        Image i2 = i1.getImage().getScaledInstance(400,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel img = new JLabel(i3);
        img.setBounds(500,40,400,300);
        add(img);

        JLabel heading = new JLabel("Enter Marks of Student ");
        heading.setBounds(50,0,500,50);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        add(heading);

        JLabel RollNo = new JLabel("Select Roll Number ");
        RollNo.setBounds(50,70,150,25);
        add(RollNo);

        choiceRollNo = new Choice();
        choiceRollNo.setBounds(200,70,150,25);
        add(choiceRollNo);

        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("select * from student");
            while (resultSet.next()){
                choiceRollNo.add(resultSet.getString("RollNo"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        JLabel sem = new JLabel("Select Semester ");
        sem.setBounds(50,110,150,25);
        add(sem);

        String Semester[] = {"1st Semester","2nd Semester","3rd Semester","4th Semester","5th Semester","6th Semester","7th Semester","8th Semester"};
        comboBox = new JComboBox(Semester);
        comboBox.setBounds(200,110,150,20);
        comboBox.setBackground(Color.WHITE);
        add(comboBox);

        JLabel entersub = new JLabel("Enter Subject");
        entersub.setBounds(100,150,200,40);
        add(entersub);

        JLabel entermarks = new JLabel("Enter Marks");
        entermarks.setBounds(320,150,200,40);
        add(entermarks);

        sub1 = new JTextField();
        sub1.setBounds(50,200,180,30);
        add(sub1);


        sub2 = new JTextField();
        sub2.setBounds(50,240,180,30);
        add(sub2);


        sub3 = new JTextField();
        sub3.setBounds(50,280,180,30);
        add(sub3);


        sub4 = new JTextField();
        sub4.setBounds(50,320,180,30);
        add(sub4);


        sub5 = new JTextField();
        sub5.setBounds(50,360,180,30);
        add(sub5);

        marks1 = new JTextField();
        marks1.setBounds(270,200,180,30);
        add(marks1);


        marks2 = new JTextField();
        marks2.setBounds(270,240,180,30);
        add(marks2);


        marks3 = new JTextField();
        marks3.setBounds(270,280,180,30);
        add(marks3);


        marks4 = new JTextField();
        marks4.setBounds(270,320,180,30);
        add(marks4);


        marks5 = new JTextField();
        marks5.setBounds(270,360,180,30);
        add(marks5);

        Submit = new JButton("Submit");
        Submit.setBounds(65,405,150,35);
        Submit.setBackground(Color.BLACK);
        Submit.setForeground(Color.white);
        Submit.addActionListener(this);
        add(Submit);

        Cancel = new JButton("Cancel");
        Cancel.setBounds(285,405,150,35);
        Cancel.setBackground(Color.BLACK);
        Cancel.setForeground(Color.WHITE);
        Cancel.addActionListener(this);
        add(Cancel);




        setSize(1000,500);
        setLayout(null);
        setLocation(250,150);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Submit){
            try {
                connection c = new connection();
                String Q1 = "insert into Subject values('"+choiceRollNo.getSelectedItem()+"', '"+comboBox.getSelectedItem()+"','"+sub1.getText()+"','"+sub2.getText()+"','"+sub3.getText()+"','"+sub4.getText()+"','"+sub5.getText()+"')";
                String Q2 = "insert into marks values('"+choiceRollNo.getSelectedItem()+"', '"+comboBox.getSelectedItem()+"','"+marks1.getText()+"','"+marks2.getText()+"','"+marks3.getText()+"','"+marks4.getText()+"','"+marks5.getText()+"')";
                c.statement.executeUpdate(Q1);
                c.statement.executeUpdate(Q2);
                JOptionPane.showMessageDialog(null,"Marks Inserted Sucessfully");
                setVisible(false);
            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new EnterMarks();
    }
}

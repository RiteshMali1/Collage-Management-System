package college.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Marks extends JFrame implements ActionListener {
    String RollNo;
    JButton cancel;
    Marks(String RollNo){
        this.RollNo = RollNo;

        setSize(500, 600);
        setLocation(500, 100);
        setLayout(null);

        getContentPane().setBackground(new Color(210, 252, 248));

        JLabel heading = new JLabel("Shivaji College");
        heading.setBounds(170, 10, 500, 25);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel subheading = new JLabel("Result of Examination: ");
        subheading.setBounds(10, 70, 500, 20);
        subheading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(subheading);

        JLabel lblRollNo = new JLabel("Roll Number:- " +RollNo);
        lblRollNo.setBounds(60, 120, 500, 20);
        lblRollNo.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(lblRollNo);

        JLabel lblSemester = new JLabel();
        lblSemester.setBounds(60, 160, 500, 20);
        lblSemester.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblSemester);

        JLabel sub1 = new JLabel();
        sub1.setBounds(100, 210, 500, 20);
        sub1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub1);

        JLabel sub2 = new JLabel();
        sub2.setBounds(100, 240, 500, 20);
        sub2.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub2);

        JLabel sub3 = new JLabel();
        sub3.setBounds(100, 270, 500, 20);
        sub3.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub3);

        JLabel sub4 = new JLabel();
        sub4.setBounds(100, 300, 500, 20);
        sub4.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub4);

        JLabel sub5 = new JLabel();
        sub5.setBounds(100, 330, 500, 20);
        sub5.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub5);

        try {
            connection c = new connection();

            ResultSet rs1 = c.statement.executeQuery("select * from Subject where RollNo = '"+RollNo+"'");
            while(rs1.next()) {
                sub1.setText(rs1.getString("sub1"));
                sub2.setText(rs1.getString("sub2"));
                sub3.setText(rs1.getString("sub3"));
                sub4.setText(rs1.getString("sub4"));
                sub5.setText(rs1.getString("sub5"));
            }

            ResultSet rs2 = c.statement.executeQuery("select * from marks where RollNo = '"+RollNo+"'");
            while(rs2.next()) {
                sub1.setText(sub1.getText() + ":- " + rs2.getString("marks1"));
                sub2.setText(sub2.getText() + ":- " + rs2.getString("marks2"));
                sub3.setText(sub3.getText() + ":- " + rs2.getString("marks3"));
                sub4.setText(sub4.getText() + ":- " + rs2.getString("marks4"));
                sub5.setText(sub5.getText() + ":- " + rs2.getString("marks5"));
                lblSemester.setText("Semester:- " + rs2.getString("Semester"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        cancel = new JButton("Back");
        cancel.setBounds(250, 500, 120, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new Marks("");
    }
}
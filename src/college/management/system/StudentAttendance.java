package college.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class StudentAttendance extends JFrame implements ActionListener {

    JLabel l1,l2;
    JButton submit,cancel;
    Choice c2,fh,sh;

    StudentAttendance(){
        getContentPane().setBackground(Color.WHITE);


        add(new JLabel("Select Roll Number"));
        setBounds(10,20,100,18);
        add(c2);

        l1 = new JLabel("First Half");
        setBounds(10,40,100,18);
        add(l1);

        fh = new Choice();
        setBounds(110,20,100,18);
        fh.add("Present");
        fh.add("Absent");
        fh.add("Leave");
        add(fh);

        l2 = new JLabel("Second Half");
        setBounds(10,60,100,18);
        add(l2);

        sh = new Choice();
        setBounds(110,40,100,18);
        sh.add("Present");
        sh.add("Absent");
        sh.add("Leave");
        add(sh);

        c2 = new Choice();
        try{
            connection c = new connection();
            ResultSet rs = c.statement.executeQuery("select * from student");
            while(rs.next()){
                c2.add(rs.getString("RollNo"));
            }
        }catch(Exception e) {
            e.printStackTrace();
        }

        submit =new JButton("Submit");
        setBounds(10,200,100,18);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        setBounds(110,200,100,18);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);



        setVisible(true);
        setSize(400,400);
        setLocation(500,150);

    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == submit){
            String f = fh.getSelectedItem();
            String s = sh.getSelectedItem();
            String dt = new java.util.Date().toString();
            String id=c2.getSelectedItem();
            String qry = "insert into StudentAttendance values("+ id +",'"+dt+"','"+f+"','"+s+"')";

            try{
                connection c1 = new connection();
                c1.statement.executeUpdate(qry);
                JOptionPane.showMessageDialog(null,"Attendance confirmed");
                this.setVisible(false);
            }catch(Exception ee){
                ee.printStackTrace();
            }
        }
        else{
            this.setVisible(false);
        }
    }

    public static void main(String s[]){
        new StudentAttendance();
    }
}

package college.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class TeacherLeave extends JFrame implements ActionListener {

        Choice choiceEmoloyeeID, choTime;
        JDateChooser selDate;
        JButton Submit, Cancel;

    TeacherLeave(){
        getContentPane().setBackground(new Color(210,232,252));

        JLabel heading = new JLabel("Applay Leave (Teacher)");
        heading.setBounds(40,50,300,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        add(heading);

        JLabel employeeID = new JLabel("Search by Employee ID");
        employeeID.setBounds(60,100,200,20);
        employeeID.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(employeeID);

        choiceEmoloyeeID = new Choice();
        choiceEmoloyeeID.setBounds(60,130,200,20);
        add(choiceEmoloyeeID);

        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("select * from teacher");
            while (resultSet.next()){
                choiceEmoloyeeID.add(resultSet.getString("EmployeeID"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(60,180,200,20);
        lbldate.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(lbldate);

        selDate = new JDateChooser();
        selDate.setBounds(60,210,200,25);
        add(selDate);

        JLabel time = new JLabel("Time Duration");
        time.setBounds(60,260,200,20);
        time.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(time);

        choTime = new Choice();
        choTime.setBounds(60,290,200,20);
        choTime.add("Full Day");
        choTime.add("Half Day");
        add(choTime);

        Submit = new JButton("Submit");
        Submit.setBounds(60,350,100,25);
        Submit.setBackground(Color.BLACK);
        Submit.setForeground(Color.white);
        Submit.addActionListener(this);
        add(Submit);

        Cancel = new JButton("Cancel");
        Cancel.setBounds(200,350,100,25);
        Cancel.setBackground(Color.BLACK);
        Cancel.setForeground(Color.WHITE);
        Cancel.addActionListener(this);
        add(Cancel);



        setSize(500,550);
        setLocation(500,100);
        setLayout(null);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == Submit){
            String employeeID = choiceEmoloyeeID.getSelectedItem();
            String date = ((JTextField) selDate.getDateEditor().getUiComponent()).getText();
            String duration = choTime.getSelectedItem();

            String Q = "insert into TeacherLeave values('"+employeeID+"', '"+date+"', '"+duration+"')";
            try {
                connection c = new connection();
                c.statement.executeUpdate(Q);
                JOptionPane.showMessageDialog(null, "Leave Comfirmed");
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }

        }else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new TeacherLeave();
    }
}

package college.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Random;

public class TeacherLeaveDetails extends JFrame implements ActionListener {
    Choice choiceEmployeeID;

    JTable table;

    JButton Search, Print, Cancel;

    TeacherLeaveDetails(){
        getContentPane().setBackground(new Color(167,137,212));

        JLabel heading = new JLabel("Search by Employee ID");
        heading.setBounds(20,20,150,20);
        add(heading);

        choiceEmployeeID = new Choice();
        choiceEmployeeID.setBounds(180,20,150,20);
        add(choiceEmployeeID);

        try {
            connection c= new connection();
            ResultSet resultSet = c.statement.executeQuery("select * from teacher");
            while (resultSet.next()){
                choiceEmployeeID.add(resultSet.getString("EmployeeID"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        table = new JTable();
        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("select * from TeacherLeave");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0,100,900,600);
        add(scrollPane);

        Search = new JButton("Search");
        Search.setBounds(20,70,80,20);
        Search.addActionListener(this);
        add(Search);

        Print = new JButton("Print");
        Print.setBounds(120,70,80,20);
        Print.addActionListener(this);
        add(Print);


        Cancel = new JButton("Cancel");
        Cancel.setBounds(220,70,80,20);
        Cancel.addActionListener(this);
        add(Cancel);



        setSize(900,700);
        setLocation(280,60);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == Search){
            String q = "select * from TeacherLeave where EmployeeID = '"+choiceEmployeeID.getSelectedItem()+"'";

            try {
                connection c = new connection();
                ResultSet resultSet = c.statement.executeQuery(q);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            }catch (Exception E){
                E.printStackTrace();
            }
        }else if(e.getSource() == Print){
            try {
                table.print();
            }catch (Exception E) {
                E.printStackTrace();
            }
        } else {
            setVisible(false);

        }

    }

    public static void main(String[] args) {
        new TeacherLeaveDetails();

    }
}

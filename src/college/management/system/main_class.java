package college.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_class extends JFrame  implements ActionListener {
    main_class(){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/collegepro.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1540,770, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        add(img);

        JMenuBar mb = new JMenuBar();

        //new information

        JMenu newInfo = new JMenu("New Information");
        newInfo.setForeground(Color.BLACK);
        mb.add(newInfo);

        JMenuItem facultyInfo = new JMenuItem("Add Faculty Information");
        facultyInfo.setBackground(Color.white);
        facultyInfo.addActionListener(this);
        newInfo.add(facultyInfo);

        JMenuItem studentInfo = new JMenuItem("Add Student Information");
        studentInfo.setBackground(Color.white);
        studentInfo.addActionListener(this);
        newInfo.add(studentInfo);
//details
        JMenu details = new JMenu("View Details");
        details.setForeground(Color.BLACK);
        mb.add(details);

        JMenuItem facultydetails = new JMenuItem("View Faculty Details");
        facultydetails.setBackground(Color.white);
        facultydetails.addActionListener(this);
        details.add(facultydetails);

        JMenuItem studentdetails = new JMenuItem("View Student Details");
        studentdetails.setBackground(Color.white);
        studentdetails.addActionListener(this);
        details.add(studentdetails);


//Leave Details

        JMenu leaveDetails= new JMenu("Leave Details");
        leaveDetails.setForeground(Color.BLACK);
        mb.add(leaveDetails);

        JMenuItem facultyleave= new JMenuItem("Apply Faculty Leave");
        facultyleave.setBackground(Color.white);
        facultyleave.addActionListener(this);
        leaveDetails.add(facultyleave);

        JMenuItem facultyleaveDetails= new JMenuItem("Faculty Leave Details");
        facultyleaveDetails.setBackground(Color.white);
        facultyleaveDetails.addActionListener(this);
        leaveDetails.add(facultyleaveDetails);

//Exams


        JMenu exam= new JMenu("Examination");
        exam.setForeground(Color.BLACK);
        mb.add(exam);

        JMenuItem ExaminationDetails= new JMenuItem("Examination Result");
        ExaminationDetails.setBackground(Color.white);
        ExaminationDetails.addActionListener(this);
        exam.add(ExaminationDetails);

        JMenuItem EnterMarks= new JMenuItem("Enter Marks");
        EnterMarks.setBackground(Color.white);
        EnterMarks.addActionListener(this);
        exam.add(EnterMarks);
//update Info

        JMenu updateInfo= new JMenu("Update Details");
        updateInfo.setForeground(Color.BLACK);
        mb.add(updateInfo);

        JMenuItem updatefacultyInfo= new JMenuItem("Update Faculty Details");
        updatefacultyInfo.setBackground(Color.white);
        updatefacultyInfo.addActionListener(this);
        updateInfo.add(updatefacultyInfo);

        JMenuItem updatestudentInfo= new JMenuItem("Update Student Details");
        updatestudentInfo.setBackground(Color.white);
        updatestudentInfo.addActionListener(this);
        updateInfo.add(updatestudentInfo);
//Fee


        JMenu Fee= new JMenu("Fee Details");
        Fee.setForeground(Color.BLACK);
        mb.add(Fee);

        JMenuItem FeeStructure= new JMenuItem("Fee structure");
        FeeStructure.setBackground(Color.white);
        FeeStructure.addActionListener(this);
        Fee.add(FeeStructure);

        JMenuItem Feeform= new JMenuItem("Student Fee Form");
        Feeform.setBackground(Color.white);
        Feeform.addActionListener(this);
        Fee.add(Feeform);

//Exit

        JMenu exit= new JMenu("Exit");
        exit.setForeground(Color.BLACK);
        mb.add(exit);

        JMenuItem Exit= new JMenuItem("Exit");
        Exit.setBackground(Color.white);
        Exit.addActionListener(this);
        exit.add(Exit);


        setJMenuBar(mb);


        setSize(1540,850);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String sm = e.getActionCommand();

        if (sm.equals("Exit")) {
            System.exit(15);

        } else if (sm.equals("Add Faculty Information")) {
            new AddFaculty();

        } else if (sm.equals("Add Student Information")) {
            new AddStudent();

        } else if (sm.equals("View Faculty Details")) {
            new TeacherDetails();

        } else if (sm.equals("View Student Details")) {
            new StudentDetails();

        } else if (sm.equals("Apply Faculty Leave")) {
            new TeacherLeave();

        } else if (sm.equals("Faculty Leave Details")) {
            new TeacherLeaveDetails();

        } else if (sm.equals("Update Faculty Details")) {
            new UpdateTeacher();

        }else if (sm.equals("Update Student Details")) {
            new UpdateStudent();

        } else if (sm.equals("Enter Marks")) {
            new EnterMarks();

        } else if (sm.equals("Examination Result")) {
            new ExaminationDetails();

        } else if (sm.equals("Fee structure")) {
            new FeeStructure();

        }else if (sm.equals("Student Fee Form")) {
            new StudentFeeForm();

        }


    }
    public static void main(String[] args){
        new main_class();

    }
}

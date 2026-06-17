package college.management.system;

import com.mysql.cj.protocol.Resultset;
import com.mysql.cj.util.DnsSrv;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JTextField textFieldName;

    JPasswordField passwordField;

    JButton Login, Back;

    Login() {

        JLabel LabelName = new JLabel("Username");
        LabelName.setBounds(40, 30, 100, 35);
        LabelName.setFont(new Font("serif",Font.BOLD,22));
        add(LabelName);

        textFieldName = new JTextField();
        textFieldName.setBounds(170, 40, 150, 25);
        add(textFieldName);

        JLabel Labelpass = new JLabel("Password");
        Labelpass.setBounds(40, 105, 100, 35);
        Labelpass.setFont(new Font("serif",Font.BOLD,23));
        add(Labelpass);

        passwordField = new JPasswordField();
        passwordField.setBounds(170, 110, 150, 25);
        add(passwordField);

        Login = new JButton("Login");
        Login.setBounds(40, 190, 120, 30);
        Login.setBackground(Color.black);
        Login.setForeground(Color.white);
        Login.addActionListener(this);
        add(Login);

        Back = new JButton("back");
        Back.setBounds(200, 190, 120, 30);
        Back.setBackground(Color.black);
        Back.setForeground(Color.white);
        Back.addActionListener(this);
        add(Back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/second.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(350, 20, 200, 200);
        add(img);


        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/logback.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel image = new JLabel(i33);
        image.setBounds(0, 0, 600, 300);
        add(image);


        setSize(600, 300);
        setLocation(450, 200);
        setLayout(null);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == Login){
            String username = textFieldName.getText();
            String password = passwordField.getText();

            String query = "select * from Login where username='"+username+"' and password = '"+password+"'";
            try {
                connection c = new connection();
                ResultSet resultset = c.statement.executeQuery(query);
                if (resultset.next()){
                    setVisible(false);
                    new main_class();
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid username or password");

                }

            }catch (Exception E){
                E.printStackTrace();
            }

        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}

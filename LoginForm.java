package mypack;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame implements ActionListener {
    JTextField u = new JTextField();
    JPasswordField p = new JPasswordField();
    JButton b = new JButton("Login");

    LoginForm() {
        setLayout(new GridLayout(3, 2));

        add(new JLabel("Username:"));
        add(u);
        add(new JLabel("Password:"));
        add(p);
        add(new JLabel(""));
        add(b);

        b.addActionListener(this);
        setSize(300, 200);
        setDefaultCloseOperation(3);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (u.getText().equals("admin") &&
            new String(p.getPassword()).equals("1234"))
            JOptionPane.showMessageDialog(this, "Login Successful");
        else
            JOptionPane.showMessageDialog(this, "Invalid Login");
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
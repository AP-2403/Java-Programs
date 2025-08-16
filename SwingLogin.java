
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingLogin{
    public static void main(String[] args) {
        JFrame frame = new JFrame("Login");
        JLabel l1 = new JLabel("Login :");
        JLabel l2 = new JLabel("Password :");
        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();
        JTextField tf3 = new JTextField();
        JButton ok = new JButton("OK");
        JButton reset = new JButton("RESET");
	frame.setLayout(new GridLayout(3,4,10,10));
        tf3.setVisible(false);

        ok.addActionListener(e -> {
            String login = tf1.getText();
            String password = tf2.getText();
            tf3.setText("Login: " + login + ", Password: " + password);
            tf3.setVisible(true);
        });

        reset.addActionListener(e -> {
            tf1.setText("");
            tf2.setText("");
            tf3.setVisible(false);
        });

        frame.add(l1);frame.add(tf1);frame.add(ok);
        frame.add(l2);frame.add(tf2);frame.add(reset);
        frame.add("");frame.add(tf3);frame.add("");
                
        frame.setSize(450, 400);
   
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

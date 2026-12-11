/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class SignUpWindow extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField tfUsername;
    JPasswordField pfPassword;
    JButton btSignUp, btCancel;
    JFrame f;
    JLabel background;

    public SignUpWindow() {
        f = new JFrame("Sign Up");
        f.setLayout(null);
        f.setBackground(Color.WHITE);

        background = new JLabel();
        background.setBounds(0, 0, 580, 350);
        background.setLayout(null);
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("FMS/icon/14.jpg"));
        Image i1 = img.getImage().getScaledInstance(580, 350, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(i1));
        f.add(background);

        l1 = new JLabel("Create New Account");
        l1.setBounds(180, 30, 250, 30);
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setForeground(Color.BLACK);
        background.add(l1);

        l2 = new JLabel("Username:");
        l2.setBounds(100, 100, 150, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 18));
        l2.setForeground(Color.BLACK);
        background.add(l2);

        tfUsername = new JTextField();
        tfUsername.setBounds(250, 100, 180, 30);
        background.add(tfUsername);

        l3 = new JLabel("Password:");
        l3.setBounds(100, 150, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 18));
        l3.setForeground(Color.BLACK);
        background.add(l3);

        pfPassword = new JPasswordField();
        pfPassword.setBounds(250, 150, 180, 30);
        background.add(pfPassword);

        btSignUp = new JButton("Sign Up");
        btSignUp.setBounds(150, 220, 100, 30);
        btSignUp.setBackground(Color.BLACK);
        btSignUp.setForeground(Color.WHITE);
        btSignUp.addActionListener(this);
        background.add(btSignUp);

        btCancel = new JButton("Cancel");
        btCancel.setBounds(280, 220, 100, 30);
        btCancel.setBackground(Color.BLACK);
        btCancel.setForeground(Color.WHITE);
        btCancel.addActionListener(this);
        background.add(btCancel);

        f.setSize(580, 350);
        f.setLocation(300, 100);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btSignUp) {
            String username = tfUsername.getText();
            String password = new String(pfPassword.getPassword());

            // ✅ Check for empty fields
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please fill all fields.");
                return;
            }

            // ✅ Password must contain more than one word (must include at least one space)
            if (!password.contains(" ")) {
                JOptionPane.showMessageDialog(f, "Password must contain more than eight word (include spaces).");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();

                // ✅ Check if username already exists
                String check = "SELECT * FROM signup WHERE username='" + username + "'";
                ResultSet rs = obj.stm.executeQuery(check);
                if (rs.next()) {
                    JOptionPane.showMessageDialog(f, "Username already exists! Please choose another.");
                    return;
                }

                // ✅ Insert new user
                String q = "INSERT INTO signup(username, password) VALUES('" + username + "', '" + password + "')";
                int result = obj.stm.executeUpdate(q);
                if (result == 1) {
                    JOptionPane.showMessageDialog(f, "Sign Up Successful!");
                    f.setVisible(false);
                    new Login(); // Go back to login screen
                } else {
                    JOptionPane.showMessageDialog(f, "Error during sign up.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == btCancel) {
            f.setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new SignUpWindow();
    }
}

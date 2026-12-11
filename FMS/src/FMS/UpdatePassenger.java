/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UpdatePassenger extends JFrame implements ActionListener {

    Font f, f1;
    Choice ch;
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12;
    JButton bt1, bt2;
    JTextField tf1, tf2, tf4, tf5, tf6, tf7, tf8, tf9;
    JDateChooser dateChooser;
    JPanel p1, p2, p3;

    public UpdatePassenger() {
        super("Update Passenger");
        setLocation(450, 10);
        setSize(740, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 18);

        ch = new Choice();

        // Load usernames into Choice
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT username FROM passenger";
            ResultSet rs = obj.stm.executeQuery(q);
            while (rs.next()) {
                ch.add(rs.getString("username"));
            }
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Labels
        l1 = new JLabel("Update Passenger Details", JLabel.CENTER);
        l2 = new JLabel("Username");
        l3 = new JLabel("Name");
        l4 = new JLabel("Age");
        l5 = new JLabel("Date of Birth");
        l6 = new JLabel("Address");
        l7 = new JLabel("Phone");
        l8 = new JLabel("Email");
        l9 = new JLabel("Nationality");
        l10 = new JLabel("Gender");
        l11 = new JLabel("Passport");

        // Text fields
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();
        tf6 = new JTextField();
        tf7 = new JTextField();
        tf8 = new JTextField();
        tf9 = new JTextField();

        // Date chooser for DOB
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");

        // Buttons
        bt1 = new JButton("Update Passenger");
        bt2 = new JButton("Back");

        // Set fonts
        l1.setFont(f);
        l2.setFont(f1);
        l3.setFont(f1);
        l4.setFont(f1);
        l5.setFont(f1);
        l6.setFont(f1);
        l7.setFont(f1);
        l8.setFont(f1);
        l9.setFont(f1);
        l10.setFont(f1);
        l11.setFont(f1);
        ch.setFont(f1);

        tf1.setFont(f1);
        tf2.setFont(f1);
        tf4.setFont(f1);
        tf5.setFont(f1);
        tf6.setFont(f1);
        tf7.setFont(f1);
        tf8.setFont(f1);
        tf9.setFont(f1);
        dateChooser.setFont(f1);

        bt1.setFont(f1);
        bt2.setFont(f1);

        bt1.setBackground(Color.BLUE);
        bt1.setForeground(Color.WHITE);
        bt2.setBackground(Color.RED);
        bt2.setForeground(Color.WHITE);

        // Panels and layout
        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(11, 2, 10, 10));
        p2.add(l2);
        p2.add(ch);
        p2.add(l3);
        p2.add(tf1);
        p2.add(l4);
        p2.add(tf2);
        p2.add(l5);
        p2.add(dateChooser);
        p2.add(l6);
        p2.add(tf4);
        p2.add(l7);
        p2.add(tf5);
        p2.add(l8);
        p2.add(tf6);
        p2.add(l9);
        p2.add(tf7);
        p2.add(l10);
        p2.add(tf8);
        p2.add(l11);
        p2.add(tf9);
        p2.add(bt1);
        p2.add(bt2);

        p3 = new JPanel();
        p3.setLayout(new GridLayout(1, 1, 10, 10));
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("FMS/icon/16.jpg"));
        Image img1 = img.getImage().getScaledInstance(300, 500, Image.SCALE_SMOOTH);
        ImageIcon ic1 = new ImageIcon(img1);
        l12 = new JLabel(ic1);
        p3.add(l12);

        setLayout(new BorderLayout(10, 10));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);
        add(p3, BorderLayout.WEST);

        // Add action listeners
        bt1.addActionListener(this);
        bt2.addActionListener(this);

        // Load passenger details when username is selected
        ch.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                loadPassengerDetails();
            }
        });

        // Load details for initially selected username
        if (ch.getItemCount() > 0) {
            ch.select(0);
            loadPassengerDetails();
        }
    }

    private void loadPassengerDetails() {
        try {
            ConnectionClass obj = new ConnectionClass();
            String username = ch.getSelectedItem();
            String q = "SELECT * FROM passenger WHERE username = '" + username + "'";
            ResultSet rs = obj.stm.executeQuery(q);
            if (rs.next()) {
                tf1.setText(rs.getString("name"));
                tf2.setText(rs.getString("age"));

                // Parse dob string to Date for JDateChooser
                String dobStr = rs.getString("dob");
                if (dobStr != null && !dobStr.isEmpty()) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date dobDate = sdf.parse(dobStr);
                    dateChooser.setDate(dobDate);
                } else {
                    dateChooser.setDate(null);
                }

                tf4.setText(rs.getString("address"));
                tf5.setText(rs.getString("phone"));
                tf6.setText(rs.getString("email"));
                tf7.setText(rs.getString("nationality"));
                tf8.setText(rs.getString("gender"));
                tf9.setText(rs.getString("passport"));
            }
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) {
            String username = ch.getSelectedItem();
            String name = tf1.getText().trim();
            String ageStr = tf2.getText().trim();

            Date dobDate = dateChooser.getDate();
            String dob = null;
            if (dobDate != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                dob = sdf.format(dobDate);
            }

            String address = tf4.getText().trim();
            String phone = tf5.getText().trim();
            String email = tf6.getText().trim();
            String nationality = tf7.getText().trim();
            String gender = tf8.getText().trim();
            String passport = tf9.getText().trim();

            // Validation checks
            if (name.isEmpty() || ageStr.isEmpty() || dob == null || address.isEmpty() || phone.isEmpty()
                    || email.isEmpty() || nationality.isEmpty() || gender.isEmpty() || passport.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields.");
                return;
            }

            if (name.contains(" ")) {
                JOptionPane.showMessageDialog(null, "Name should not contain spaces.");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageStr);
                if (age <= 0) {
                    JOptionPane.showMessageDialog(null, "Age must be a positive number.");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Age must be a valid number.");
                return;
            }

            if (!phone.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(null, "Phone number must be exactly 10 digits.");
                return;
            }

            if (!email.contains("@")) {
                JOptionPane.showMessageDialog(null, "Email must contain '@'.");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "UPDATE passenger SET name=?, age=?, dob=?, address=?, phone=?, email=?, nationality=?, gender=?, passport=? WHERE username=?";
                PreparedStatement pst = obj.con.prepareStatement(q);
                pst.setString(1, name);
                pst.setInt(2, age);
                pst.setString(3, dob);
                pst.setString(4, address);
                pst.setString(5, phone);
                pst.setString(6, email);
                pst.setString(7, nationality);
                pst.setString(8, gender);
                pst.setString(9, passport);
                pst.setString(10, username);

                int result = pst.executeUpdate();
                if (result == 1) {
                    JOptionPane.showMessageDialog(null, "Your data successfully updated!");
                    this.setVisible(false);
                    new ViewPassenger().setVisible(true);  // Assuming this class exists
                } else {
                    JOptionPane.showMessageDialog(null, "Update failed. Please fill all details carefully.");
                }
                pst.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error occurred while updating data.");
            }
        } else if (e.getSource() == bt2) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new UpdatePassenger().setVisible(true);
    }
}


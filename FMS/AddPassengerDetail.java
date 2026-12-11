/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AddPassengerDetail extends JFrame implements ActionListener
{
    JButton bt1,bt2;
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
    JTextField tf1,tf2,tf3,tf5,tf6,tf7,tf8,tf9,tf10;
    JFrame f;
    JDateChooser dateChooser;  // JCalendar component for DOB

    AddPassengerDetail()
    {
        f=new JFrame ("Add Passenger Detail");
        f.setBackground(Color.WHITE);
        f.setLayout(null);

        l1=new JLabel();
        l1.setBounds(0,0,900,600);
        l1.setLayout(null);

        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("FMS/icon/12.jpeg"));
        Image i1=img.getImage().getScaledInstance(900,600,Image.SCALE_SMOOTH);
        ImageIcon img2=new ImageIcon(i1);
        l1.setIcon(img2);

        // Username
        l2=new JLabel("Username:");
        l2.setBounds(50,120,150,30);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l2);
        f.add(l1);

        // Title
        l3=new JLabel("Welcome to AirLines of India");
        l3.setBounds(250,30,550,50);
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l3);

        tf1= new JTextField();
        tf1.setBounds(200, 120, 150,30);
        l1.add(tf1);

        // Name
        l4=new JLabel("Name");
        l4.setBounds(450,120,150,30);
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l4);

        tf2= new JTextField();
        tf2.setBounds(600, 120, 200,30);
        l1.add(tf2);

        // Age
        l5=new JLabel("Age");
        l5.setBounds(50,170,150,30);
        l5.setForeground(Color.BLACK);
        l5.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l5);

        tf3= new JTextField();
        tf3.setBounds(200,170,150,30);
        l1.add(tf3);

        // DOB label
        l6=new JLabel("Date of Birth:");
        l6.setBounds(450,170,150,30);
        l6.setForeground(Color.BLACK);
        l6.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l6);

        // JDateChooser instead of JTextField for DOB
        dateChooser = new JDateChooser();
        dateChooser.setBounds(600,170,200,30);
        dateChooser.setDateFormatString("yyyy-MM-dd");  // set date format
        l1.add(dateChooser);

        // Address
        l7=new JLabel("Address:");
        l7.setBounds(50,220,150,30);
        l7.setForeground(Color.BLACK);
        l7.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l7);

        tf5= new JTextField();
        tf5.setBounds(200,220,150,30);
        l1.add(tf5);

        // Phone
        l8=new JLabel("Phone:");
        l8.setBounds(450,220,150,30);
        l8.setForeground(Color.BLACK);
        l8.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l8);

        tf6= new JTextField();
        tf6.setBounds(600,220,200,30);
        l1.add(tf6);

        // Email
        l9=new JLabel("Email ID:");
        l9.setBounds(450,270,120,30);
        l9.setForeground(Color.BLACK);
        l9.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l9);

        tf7= new JTextField();
        tf7.setBounds(600,270,200,30);
        l1.add(tf7);

        // Nationality
        l10=new JLabel("Nationality:");
        l10.setBounds(50,270,150,30);
        l10.setForeground(Color.BLACK);
        l10.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l10);

        tf8= new JTextField();
        tf8.setBounds(200,270,150,30);
        l1.add(tf8);

        // Gender
        l11=new JLabel("Gender:");
        l11.setBounds(50,320,150,30);
        l11.setForeground(Color.BLACK);
        l11.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l11);

        tf9= new JTextField();
        tf9.setBounds(200,320,150,30);
        l1.add(tf9);

        // Passport
        l12=new JLabel("Passport:");
        l12.setBounds(450,320,150,30);
        l12.setForeground(Color.BLACK);
        l12.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l12);

        tf10= new JTextField();
        tf10.setBounds(600,320,200,30);
        l1.add(tf10);

        // Buttons
        bt1= new JButton("Save");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.WHITE);
        bt1.setBounds(250,420,150,40);
        bt1.addActionListener(this);
        l1.add(bt1);

        bt2= new JButton("Close");
        bt2.setBackground(Color.BLACK);
        bt2.setForeground(Color.WHITE);
        bt2.setBounds(450,420,150,40);
        bt2.addActionListener(this);
        l1.add(bt2);

        f.setVisible(true);
        f.setSize(900,600);
        f.setLocation(300,100);
    }

    private boolean isValidInput(String username, String name, String gender, String dob, String ageStr, String phone, String email, String passport) {
        if (!username.matches("^[A-Za-z0-9_]+$")) return false;
        if (!name.matches("^[A-Za-z ]+$")) return false;
        if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other")) return false;
        if (!dob.matches("^\\d{4}-\\d{2}-\\d{2}$")) return false; // yyyy-MM-dd

        int age;
        try {
            age = Integer.parseInt(ageStr);
            if (age < 1 || age > 120) return false;
        } catch (NumberFormatException e) {
            return false;
        }

        if (!phone.matches("^[0-9]{10}$")) return false;  // exactly 10 digits
        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) return false;
        if (!passport.matches("^[A-Z0-9]+$")) return false;

        return true;
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == bt1) {
            String username = tf1.getText().trim();
            String name = tf2.getText().trim();
            String age = tf3.getText().trim();

            // Get date from JDateChooser as formatted string yyyy-MM-dd
            Date selectedDate = dateChooser.getDate();
            if (selectedDate == null) {
                JOptionPane.showMessageDialog(null, "Please select a valid Date of Birth.");
                return;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dob = sdf.format(selectedDate);

            String address = tf5.getText().trim();
            String phone = tf6.getText().trim();
            String email = tf7.getText().trim();
            String nationality = tf8.getText().trim();
            String gender = tf9.getText().trim();
            String passport = tf10.getText().trim().toUpperCase();

            if (!isValidInput(username, name, gender, dob, age, phone, email, passport)) {
                JOptionPane.showMessageDialog(null, "Invalid input detected! Please check all fields:\n"
                    + "- Username: letters, digits, underscores only\n"
                    + "- Name: alphabets and spaces only\n"
                    + "- Gender: Male, Female, or Other\n"
                    + "- DOB: yyyy-MM-dd format\n"
                    + "- Age: numeric, 1-120\n"
                    + "- Phone: exactly 10 digits\n"
                    + "- Email: valid email format\n"
                    + "- Passport: uppercase letters and digits only");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "INSERT INTO passenger (username, name, age, dob, address, phone, email, nationality, gender, passport) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = obj.con.prepareStatement(q);

                pst.setString(1, username);
                pst.setString(2, name);
                pst.setInt(3, Integer.parseInt(age));
                pst.setString(4, dob);
                pst.setString(5, address);
                pst.setString(6, phone);
                pst.setString(7, email);
                pst.setString(8, nationality);
                pst.setString(9, gender);
                pst.setString(10, passport);

                int rowsInserted = pst.executeUpdate();

                if (rowsInserted > 0) {
                    JOptionPane.showMessageDialog(null, "Details Entered Successfully!");
                    f.setVisible(false);
                    // new HomePage(); // Uncomment if HomePage class exists
                } else {
                    JOptionPane.showMessageDialog(null, "No rows inserted. Please check your data.");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }

        if (e.getSource() == bt2) {
            JOptionPane.showMessageDialog(null, "Are You Sure?");
            f.setVisible(false);
        }
    }

    public static void main(String[] args)
    {
        new AddPassengerDetail();
    }
}


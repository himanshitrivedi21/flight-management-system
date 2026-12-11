/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class FlightJourney extends JFrame implements ActionListener {

    JFrame f;
    JLabel l1, l2, l3;
    JButton b, b2;
    Choice ch1, ch2;
    Font F1;

    FlightJourney() {
        f = new JFrame("Select Source & Destination");
        f.setBackground(Color.GREEN);
        f.setLayout(null);

        l1 = new JLabel();
        l1.setBounds(0, 0, 500, 270);
        l1.setLayout(null);

        // Load and scale background image
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("FMS/Icon/16.jpg"));
        Image img1 = img.getImage().getScaledInstance(700, 370, Image.SCALE_SMOOTH);
        ImageIcon ic1 = new ImageIcon(img1);
        l1.setIcon(ic1);

        l2 = new JLabel("Source");
        l2.setBounds(40, 60, 150, 30);
        l2.setForeground(Color.WHITE);
        F1 = new Font("Arial", Font.BOLD, 21);
        l2.setFont(F1);
        l1.add(l2);

        l3 = new JLabel("Destination");
        l3.setBounds(40, 120, 150, 30);
        l3.setForeground(Color.WHITE);
        l3.setFont(F1);
        l1.add(l3);

        ch1 = new Choice();
        ch1.setBounds(240, 60, 190, 25);

        ch2 = new Choice();
        ch2.setBounds(240, 120, 190, 25);

        // Fetch unique source & destination from database
        try {
            ConnectionClass obj = new ConnectionClass();
            String q1 = "SELECT DISTINCT source FROM bookedflight";
            ResultSet rest1 = obj.stm.executeQuery(q1);
            while (rest1.next()) {
                ch1.add(rest1.getString("source"));
            }

            String q2 = "SELECT DISTINCT destination FROM bookedflight";
            ResultSet rest2 = obj.stm.executeQuery(q2);
            while (rest2.next()) {
                ch2.add(rest2.getString("destination"));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        ch1.setFont(F1);
        ch2.setFont(F1);
        l1.add(ch1);
        l1.add(ch2);

        b = new JButton("Search");
        b.setBounds(140, 185, 100, 30);
        b.addActionListener(this);
        l1.add(b);

        b2 = new JButton("Close");
        b2.setBounds(260, 185, 100, 30);
        b2.addActionListener(this);
        b2.setBackground(Color.RED);
        b2.setForeground(Color.WHITE);
        l1.add(b2);

        f.add(l1);
        f.setSize(500, 270);
        f.setLocation(150, 250);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b2) {
            f.setVisible(false);
        }
        if (ae.getSource() == b) {
            f.setVisible(false);
            new FlightJourneyDetails(ch1.getSelectedItem(), ch2.getSelectedItem());
        }
    }

    public static void main(String[] args) {
        new FlightJourney();
    }
}

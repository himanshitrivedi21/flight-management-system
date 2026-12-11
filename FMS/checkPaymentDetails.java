/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class checkPaymentDetails extends JFrame {
    private JTextField textField;
    private JTable table;
    private JLabel labelBackground;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new checkPaymentDetails());
    }

    public checkPaymentDetails() {
        initialize();
    }

    private void initialize() {
        setTitle("Payment Details");
        getContentPane().setBackground(Color.WHITE);
        setSize(960, 590);
        setLayout(null);
        setLocation(40, 20);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Username Label
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        usernameLabel.setBounds(190, 160, 150, 26);
        add(usernameLabel);

        // Username TextField
        textField = new JTextField();
        textField.setFont(new Font("Arial", Font.BOLD, 14));
        textField.setBounds(300, 160, 150, 26);
        add(textField);

        // Table to show payment details
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(93, 297, 766, 180);
        add(scrollPane);

        // Show Button
        JButton showButton = new JButton("Show");
        showButton.setFont(new Font("Arial", Font.BOLD, 14));
        showButton.setBackground(Color.BLACK);
        showButton.setForeground(Color.WHITE);
        showButton.setBounds(500, 160, 150, 26);
        add(showButton);

        // Title Label
        JLabel titleLabel = new JLabel("Check Payment Details");
        titleLabel.setForeground(Color.BLUE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 33));
        titleLabel.setBounds(291, 17, 800, 39);
        add(titleLabel);

        // Column labels (optional, just decorative)
        JLabel tidLabel = new JLabel("Ticket Id");
        tidLabel.setFont(new Font("Arial", Font.BOLD, 14));
        tidLabel.setBounds(117, 262, 108, 26);
        add(tidLabel);

        JLabel priceLabel = new JLabel("Price");
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        priceLabel.setBounds(237, 268, 38, 14);
        add(priceLabel);

        JLabel journeyDateLabel = new JLabel("Journey Date");
        journeyDateLabel.setFont(new Font("Arial", Font.BOLD, 14));
        journeyDateLabel.setBounds(362, 264, 101, 24);
        add(journeyDateLabel);

        JLabel journeyTimeLabel = new JLabel("Journey Time");
        journeyTimeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        journeyTimeLabel.setBounds(485, 268, 114, 14);
        add(journeyTimeLabel);

        JLabel usernameTblLabel = new JLabel("Username");
        usernameTblLabel.setFont(new Font("Arial", Font.BOLD, 14));
        usernameTblLabel.setBounds(620, 269, 101, 19);
        add(usernameTblLabel);

        JLabel statusLabel = new JLabel("Status");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setBounds(752, 264, 86, 24);
        add(statusLabel);

        // Background image label
        labelBackground = new JLabel();
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("FMS/Icon/11.jpg"));
        Image img = icon.getImage().getScaledInstance(960, 590, Image.SCALE_SMOOTH);
        labelBackground.setIcon(new ImageIcon(img));
        labelBackground.setBounds(0, 0, 960, 590);
        add(labelBackground);

        // Bring other components to front (so they are visible above background)
        usernameLabel.setOpaque(false);
        textField.setOpaque(true);
        showButton.setOpaque(true);
        titleLabel.setOpaque(false);
        tidLabel.setOpaque(false);
        priceLabel.setOpaque(false);
        journeyDateLabel.setOpaque(false);
        journeyTimeLabel.setOpaque(false);
        usernameTblLabel.setOpaque(false);
        statusLabel.setOpaque(false);
        scrollPane.setOpaque(false);
        table.setOpaque(false);

        // Button action listener
        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String usn = textField.getText().trim();
                if (usn.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a username");
                    return;
                }

                try {
                    ConnectionClass obj = new ConnectionClass();
                    String query = "SELECT tid, price, journey_date, journey_time, username, status FROM bookedFlight WHERE username=? AND status='success'";
                    PreparedStatement pst = obj.con.prepareStatement(query);
                    pst.setString(1, usn);
                    ResultSet rs = pst.executeQuery();

                    // Use DbUtils from rs2xml.jar to populate table
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                    table.setFont(new Font("Arial", Font.BOLD, 14));
                    table.setRowHeight(25);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error fetching data");
                }
            }
        });

        setVisible(true);
    }
}

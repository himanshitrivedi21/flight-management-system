/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;
import com.toedter.calendar.JDateChooser;

public class BookFlight extends JFrame implements ActionListener {

    JButton btBook, btBack;
    JLabel lTitle, lTicketId, lSource, lDestination, lClass, lPrice, lFlightCode, lFlightName, lJourneyDate, lJourneyTime, lUsername, lName;
    JPanel pTitle, pForm;
    JTextField tfTicketId, tfFlightName, tfJourneyTime, tfName;
    Choice chSource, chDestination, chClass, chPrice, chFlightCode, chUsername;
    JDateChooser dcJourneyDate;  // Using JDateChooser here

    public BookFlight() {
        super("Book Flight");
        setLocation(50, 10);
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Font fTitle = new Font("Arial", Font.BOLD, 25);
        Font fLabel = new Font("Arial", Font.BOLD, 18);

        // Initialize components
        chSource = new Choice();
        chDestination = new Choice();
        chClass = new Choice();
        chPrice = new Choice();
        chFlightCode = new Choice();
        chUsername = new Choice();

        tfTicketId = new JTextField();
        tfFlightName = new JTextField();
        tfJourneyTime = new JTextField();
        tfName = new JTextField();

        dcJourneyDate = new JDateChooser();
        dcJourneyDate.setDateFormatString("yyyy-MM-dd");

        tfTicketId.setEditable(false);
        tfFlightName.setEditable(false);
        tfName.setEditable(false);

        // Generate random ticket id
        Random r = new Random();
        tfTicketId.setText("" + Math.abs(r.nextInt() % 100000));
        tfTicketId.setForeground(Color.red);

        // Load sources and usernames from DB
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT DISTINCT source FROM flight");
            while (rs.next()) {
                chSource.add(rs.getString("source"));
            }
            rs.close();

            ResultSet rs2 = obj.stm.executeQuery("SELECT DISTINCT username FROM passenger");
            while (rs2.next()) {
                chUsername.add(rs2.getString("username"));
            }
            rs2.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Labels
        lTitle = new JLabel("BOOK FLIGHT", JLabel.CENTER);
        lTitle.setFont(fTitle);
        lTitle.setForeground(new Color(232, 2, 125));

        lTicketId = new JLabel("Ticket ID:");
        lSource = new JLabel("Source:");
        lDestination = new JLabel("Destination:");
        lClass = new JLabel("Class:");
        lPrice = new JLabel("Price:");
        lFlightCode = new JLabel("Flight Code:");
        lFlightName = new JLabel("Flight Name:");
        lJourneyDate = new JLabel("Journey Date:");
        lJourneyTime = new JLabel("Journey Time (HH:MM):");
        lUsername = new JLabel("User Name:");
        lName = new JLabel("Name:");

        JLabel[] labels = {lTicketId, lSource, lDestination, lClass, lPrice, lFlightCode, lFlightName, lJourneyDate, lJourneyTime, lUsername, lName};
        for (JLabel label : labels) {
            label.setFont(fLabel);
            label.setForeground(new Color(232, 2, 125));
        }

        Choice[] choices = {chSource, chDestination, chClass, chPrice, chFlightCode, chUsername};
        for (Choice ch : choices) {
            ch.setFont(fLabel);
        }

        JTextField[] textFields = {tfTicketId, tfFlightName, tfJourneyTime, tfName};
        for (JTextField tf : textFields) {
            tf.setFont(fLabel);
        }

        dcJourneyDate.setFont(fLabel);

        btBook = new JButton("Book Flight");
        btBack = new JButton("Back");
        btBook.setFont(fLabel);
        btBack.setFont(fLabel);
        btBook.setBackground(new Color(232, 2, 125));
        btBook.setForeground(Color.white);
        btBack.setBackground(Color.black);
        btBack.setForeground(new Color(232, 2, 125));

        btBook.addActionListener(this);
        btBack.addActionListener(this);

        // Layout
        pTitle = new JPanel(new GridLayout(1, 1, 10, 10));
        pTitle.add(lTitle);

        pForm = new JPanel(new GridLayout(12, 2, 10, 10));
        pForm.add(lTicketId); pForm.add(tfTicketId);
        pForm.add(lSource); pForm.add(chSource);
        pForm.add(lDestination); pForm.add(chDestination);
        pForm.add(lClass); pForm.add(chClass);
        pForm.add(lPrice); pForm.add(chPrice);
        pForm.add(lFlightCode); pForm.add(chFlightCode);
        pForm.add(lFlightName); pForm.add(tfFlightName);
        pForm.add(lJourneyDate); pForm.add(dcJourneyDate);
        pForm.add(lJourneyTime); pForm.add(tfJourneyTime);
        pForm.add(lUsername); pForm.add(chUsername);
        pForm.add(lName); pForm.add(tfName);
        pForm.add(btBook); pForm.add(btBack);

        setLayout(new BorderLayout(10, 10));
        add(pTitle, BorderLayout.NORTH);
        add(pForm, BorderLayout.CENTER);

        // Add listeners to update dependent fields
        chSource.addItemListener(e -> updateDestinations());
        chDestination.addItemListener(e -> updateClasses());
        chClass.addItemListener(e -> updatePrices());
        chPrice.addItemListener(e -> updateFlightCodes());
        chFlightCode.addItemListener(e -> updateFlightName());
        chUsername.addItemListener(e -> updatePassengerName());

        // Initialize dependent fields
        if (chSource.getItemCount() > 0) {
            chSource.select(0);
            updateDestinations();
        }
        if (chUsername.getItemCount() > 0) {
            chUsername.select(0);
            updatePassengerName();
        }
    }

    private void updateDestinations() {
        chDestination.removeAll();
        String source = chSource.getSelectedItem();
        if (source == null) return;
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT DISTINCT destination FROM flight WHERE source='" + source + "'");
            while (rs.next()) {
                chDestination.add(rs.getString("destination"));
            }
            rs.close();
            if (chDestination.getItemCount() > 0) {
                chDestination.select(0);
                updateClasses();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updateClasses() {
        chClass.removeAll();
        String source = chSource.getSelectedItem();
        String destination = chDestination.getSelectedItem();
        if (destination == null) return;
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT DISTINCT class_name FROM flight WHERE source='" + source + "' AND destination='" + destination + "'");
            while (rs.next()) {
                chClass.add(rs.getString("class_name"));
            }
            rs.close();
            if (chClass.getItemCount() > 0) {
                chClass.select(0);
                updatePrices();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updatePrices() {
        chPrice.removeAll();
        String source = chSource.getSelectedItem();
        String destination = chDestination.getSelectedItem();
        String className = chClass.getSelectedItem();
        if (className == null) return;
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT DISTINCT price FROM flight WHERE source='" + source + "' AND destination='" + destination + "' AND class_name='" + className + "'");
            while (rs.next()) {
                chPrice.add(rs.getString("price"));
            }
            rs.close();
            if (chPrice.getItemCount() > 0) {
                chPrice.select(0);
                updateFlightCodes();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updateFlightCodes() {
        chFlightCode.removeAll();
        String source = chSource.getSelectedItem();
        String destination = chDestination.getSelectedItem();
        String className = chClass.getSelectedItem();
        String price = chPrice.getSelectedItem();
        if (price == null) return;
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT DISTINCT f_code FROM flight WHERE source='" + source + "' AND destination='" + destination + "' AND class_name='" + className + "' AND price='" + price + "'");
            while (rs.next()) {
                chFlightCode.add(rs.getString("f_code"));
            }
            rs.close();
            if (chFlightCode.getItemCount() > 0) {
                chFlightCode.select(0);
                updateFlightName();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updateFlightName() {
        String source = chSource.getSelectedItem();
        String destination = chDestination.getSelectedItem();
        String className = chClass.getSelectedItem();
        String price = chPrice.getSelectedItem();
        String fCode = chFlightCode.getSelectedItem();
        if (fCode == null) return;
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT f_name FROM flight WHERE source='" + source + "' AND destination='" + destination + "' AND class_name='" + className + "' AND price='" + price + "' AND f_code='" + fCode + "'");
            if (rs.next()) {
                tfFlightName.setText(rs.getString("f_name"));
            }
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updatePassengerName() {
        String username = chUsername.getSelectedItem();
        if (username == null) return;
        try {
            ConnectionClass obj = new ConnectionClass();
            ResultSet rs = obj.stm.executeQuery("SELECT name FROM passenger WHERE username='" + username + "'");
            if (rs.next()) {
                tfName.setText(rs.getString("name"));
            }
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btBook) {
            String tid = tfTicketId.getText();
            String source = chSource.getSelectedItem();
            String destination = chDestination.getSelectedItem();
            String className = chClass.getSelectedItem();
            String price = chPrice.getSelectedItem();
            String fcode = chFlightCode.getSelectedItem();
            String fname = tfFlightName.getText();
            String jtime = tfJourneyTime.getText();
            String username = chUsername.getSelectedItem();
            String name = tfName.getText();
            String status = "Success";

            // Validate journey date from JDateChooser
            java.util.Date selectedDate = dcJourneyDate.getDate();
            if (selectedDate == null) {
                JOptionPane.showMessageDialog(this, "Please select journey date.");
                return;
            }

            java.time.LocalDate journeyDate = new java.sql.Date(selectedDate.getTime()).toLocalDate();
            if (journeyDate.isBefore(java.time.LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "Journey date cannot be in the past.");
                return;
            }

            // Validate journey time format HH:mm
            if (jtime.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter journey time.");
                return;
            }
            try {
                java.time.LocalTime.parse(jtime);
            } catch (java.time.format.DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid time! Please enter time in HH:mm format.");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();

                // Generate a unique seat number for this flight
                int seatNo;
                boolean unique = false;
                Random r = new Random();

                do {
                    seatNo = r.nextInt(100) + 1; // Seats 1-100
                    String checkQuery = "SELECT * FROM bookedFlight WHERE fcode=? AND journey_date=? AND seat_no=?";
                    PreparedStatement checkStmt = obj.con.prepareStatement(checkQuery);
                    checkStmt.setString(1, fcode);
                    checkStmt.setString(2, journeyDate.toString());
                    checkStmt.setInt(3, seatNo);
                    ResultSet rs = checkStmt.executeQuery();
                    if (!rs.next()) {
                        unique = true; // seat is free
                    }
                    rs.close();
                    checkStmt.close();
                } while (!unique);

                // Insert booking with unique seat number
                String q = "INSERT INTO bookedFlight (tid, source, destination, class_name, fcode, fname, journey_date, journey_time, username, name, status, price, seat_no) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = obj.con.prepareStatement(q);
                pst.setString(1, tid);
                pst.setString(2, source);
                pst.setString(3, destination);
                pst.setString(4, className);
                pst.setString(5, fcode);
                pst.setString(6, fname);
                pst.setString(7, journeyDate.toString());
                pst.setString(8, jtime);
                pst.setString(9, username);
                pst.setString(10, name);
                pst.setString(11, status);
                pst.setString(12, price);
                pst.setInt(13, seatNo);

                int result = pst.executeUpdate();
                pst.close();

                if (result == 1) {
                    JOptionPane.showMessageDialog(this, "Flight booked successfully! Your Seat No: " + seatNo);
                    this.setVisible(false);

                    Payment paymentPage = new Payment(tid, source, destination, className, price, seatNo);
                    paymentPage.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Booking failed. Please fill all details carefully.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error occurred while booking flight.");
            }

        } else if (e.getSource() == btBack) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new BookFlight().setVisible(true);
    }
}


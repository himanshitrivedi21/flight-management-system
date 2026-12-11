/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;


import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;

// iText imports (only for PDF generation)
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class FlightZone extends JFrame {
    
    private JTable table;
    private Choice ch1;

    public static void main(String[] args) {
        new FlightZone().setVisible(true);
    }

    public FlightZone() {
        // Window properties
        getContentPane().setBackground(new Color(77, 157, 227));
        getContentPane().setFont(new Font("Arial", Font.BOLD, 18));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLayout(null);
        setLocation(100, 50);

        // Heading
        JLabel flightDetails = new JLabel("Air India Flight Information");
        flightDetails.setFont(new Font("Arial", Font.BOLD, 33));
        flightDetails.setForeground(new Color(15, 11, 1));
        flightDetails.setBounds(250, 20, 651, 35);
        add(flightDetails);

        // Flight Code Label
        JLabel flightCode = new JLabel("Flight Code");
        flightCode.setFont(new Font("Arial", Font.BOLD, 18));
        flightCode.setBounds(100, 100, 150, 30);
        flightCode.setForeground(new Color(15, 11, 1));
        add(flightCode);

        // Choice Box
        ch1 = new Choice();
        ch1.setBounds(290, 103, 200, 35);
        ch1.setFont(new Font("Arial", Font.BOLD, 18));
        try {
            ConnectionClass con = new ConnectionClass();
            String str = "SELECT DISTINCT f_code FROM flight";
            ResultSet rs = con.stm.executeQuery(str);
            while (rs.next()) {
                ch1.add(rs.getString("f_code"));
            }
        } catch (Exception exx) {
            exx.printStackTrace();
        }
        add(ch1);

        // Show Details Button
        JButton bt = new JButton("Show Details");
        bt.setFont(new Font("Arial", Font.BOLD, 20));
        bt.setBounds(560, 100, 220, 30);
        bt.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    ConnectionClass con = new ConnectionClass();
                    String str = "SELECT * FROM flight WHERE f_code = '" + ch1.getSelectedItem() + "'";
                    ResultSet rs = con.stm.executeQuery(str);
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        add(bt);

        // ✅ Download PDF Button
        JButton downloadBtn = new JButton("Download PDF");
        downloadBtn.setFont(new Font("Arial", Font.BOLD, 20));
        downloadBtn.setBounds(560, 150, 220, 30);
        downloadBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    // Fetch the selected flight details
                    ConnectionClass con = new ConnectionClass();
                    String str = "SELECT * FROM flight WHERE f_code = '" + ch1.getSelectedItem() + "'";
                    ResultSet rs = con.stm.executeQuery(str);

                    // Create PDF
                    String filePath = "flight_details.pdf";
                    Document document = new Document();
                    PdfWriter.getInstance(document, new FileOutputStream(filePath));
                    document.open();

                    // ✅ Use iText font explicitly to avoid conflict
                    com.itextpdf.text.Font pdfFont = new com.itextpdf.text.Font(
                            com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.BOLD);

                    document.add(new Paragraph("Selected Flight Details\n\n", pdfFont));

                    while (rs.next()) {
                        document.add(new Paragraph("Flight Code: " + rs.getString("f_code"), pdfFont));
                        document.add(new Paragraph("Flight Name: " + rs.getString("f_name"), pdfFont));
                        document.add(new Paragraph("Source: " + rs.getString("source"), pdfFont));
                        document.add(new Paragraph("Destination: " + rs.getString("destination"), pdfFont));
                        document.add(new Paragraph("Capacity: " + rs.getString("capacity"), pdfFont));
                        document.add(new Paragraph("Class Name: " + rs.getString("class_name"), pdfFont));
                        document.add(new Paragraph("Price: " + rs.getString("price"), pdfFont));
                    }

                    document.close();

                    // Auto-open after download
                    Desktop.getDesktop().open(new File(filePath));

                } catch (DocumentException | java.io.IOException | SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
        add(downloadBtn);

        // Table
        table = new JTable();
        table.setBackground(Color.WHITE);
        table.setBounds(23, 250, 800, 300);
        table.setFont(new Font("Arial", Font.BOLD, 14));
        add(table);

        // Column Labels
        JLabel flightC = new JLabel("Flight Code");
        flightC.setFont(new Font("Arial", Font.BOLD, 14));
        flightC.setBounds(33, 220, 126, 16);
        add(flightC);

        JLabel flightName = new JLabel("Flight Name");
        flightName.setFont(new Font("Arial", Font.BOLD, 14));
        flightName.setBounds(155, 220, 120, 16);
        add(flightName);

        JLabel source = new JLabel("Source");
        source.setFont(new Font("Arial", Font.BOLD, 14));
        source.setBounds(275, 220, 104, 16);
        add(source);

        JLabel destination = new JLabel("Destination");
        destination.setFont(new Font("Arial", Font.BOLD, 14));
        destination.setBounds(380, 220, 120, 16);
        add(destination);

        JLabel capacity = new JLabel("Capacity");
        capacity.setFont(new Font("Arial", Font.BOLD, 14));
        capacity.setBounds(497, 220, 111, 16);
        add(capacity);

        JLabel className = new JLabel("Class Name");
        className.setFont(new Font("Arial", Font.BOLD, 14));
        className.setBounds(610, 220, 120, 16);
        add(className);

        JLabel price = new JLabel("Price");
        price.setFont(new Font("Arial", Font.BOLD, 14));
        price.setBounds(740, 220, 111, 16);
        add(price);

        setVisible(true);
    }
}


/*public class FlightZone extends JFrame {
    
    private JTable table;
    private JTextField t;
    Choice ch1;

    public static void main(String[] args) {
        new FlightZone().setVisible(true);
    }

    public FlightZone() {
        
        getContentPane().setBackground(new Color(77, 157, 227));
        getContentPane().setFont(new Font("Arial", Font.BOLD, 18));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 523);
        setLayout(null);
        setVisible(true);

        // Heading
        JLabel flightDetails = new JLabel("Air India Flight Information");
        flightDetails.setFont(new Font("Arial", Font.BOLD, 33));
        flightDetails.setForeground(new Color(15, 11, 1));
        flightDetails.setBounds(250, 20, 651, 35);
        add(flightDetails);

        // Flight Code Label
        JLabel flightCode = new JLabel("Flight Code");
        flightCode.setFont(new Font("Arial", Font.BOLD, 18));
        flightCode.setBounds(100, 100, 150, 30);
        flightCode.setForeground(new Color(15, 11, 1));
        add(flightCode);

// Button to show details
        JButton bt = new JButton("Show Details");
        bt.setFont(new Font("Arial", Font.BOLD, 20));
        bt.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    ConnectionClass con = new ConnectionClass();
                    String str = "select * from flight where f_code = '" + ch1.getSelectedItem() + "'";
                    ResultSet rs = con.stm.executeQuery(str);
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
bt.setBounds(560,100,220,30);
add(bt);

 // Table
        table = new JTable();
        table.setBackground(Color.WHITE);
        table.setBounds(23, 250, 800, 300);
        table.setFont(new Font("Arial", Font.BOLD, 14));
        add(table);

 // Choice Box
        ch1 = new Choice();
        ch1.setBounds(290, 103, 200, 35);
        ch1.setFont(new Font("Arial", Font.BOLD, 18));
try {
            ConnectionClass con = new ConnectionClass();
            String str = "select distinct f_code from flight";
            ResultSet rs = con.stm.executeQuery(str);
            while (rs.next()) {
                ch1.add(rs.getString("f_code"));
            }
        } catch (Exception exx) {
            exx.printStackTrace();
        }
        add(ch1);

        // Labels for flight details
        JLabel flightC = new JLabel("Flight Code");
        flightC.setFont(new Font("Arial", Font.BOLD, 14));
        flightC.setBounds(33, 220, 126, 16);
        flightC.setForeground(new Color(15, 11, 1));
        add(flightC);

        JLabel flightName = new JLabel("Flight Name");
        flightName.setFont(new Font("Arial", Font.BOLD, 14));
        flightName.setBounds(155, 220, 120, 16);
        flightName.setForeground(new Color(15, 11, 1));
        add(flightName);

        JLabel source = new JLabel("Source");
        source.setFont(new Font("Arial", Font.BOLD, 14));
        source.setBounds(275, 220, 104, 16);
        source.setForeground(new Color(15, 11, 1));
        add(source);

        JLabel destination = new JLabel("Destination");
        destination.setFont(new Font("Arial", Font.BOLD, 14));
        destination.setBounds(380, 220, 120, 16);
        destination.setForeground(new Color(15, 11, 1));
        add(destination);

        JLabel capacity = new JLabel("Capacity");
        capacity.setFont(new Font("Arial", Font.BOLD, 14));
        capacity.setBounds(497, 220, 111, 16);
        capacity.setForeground(new Color(15, 11, 1));
        add(capacity);

        JLabel className = new JLabel("Class Name");
        className.setFont(new Font("Arial", Font.BOLD, 14));
        className.setBounds(610, 220, 120, 16);
        className.setForeground(new Color(15, 11, 1));
        add(className);

        JLabel price = new JLabel("Price");
        price.setFont(new Font("Arial", Font.BOLD, 14));
        price.setBounds(740, 220, 111, 16);
        price.setForeground(new Color(15, 11, 1));
        add(price);

        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setSize(900, 650);
        setLocation(100, 50);
        setVisible(true);
    }
}*/

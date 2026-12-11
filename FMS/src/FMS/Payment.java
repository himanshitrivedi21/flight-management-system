/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileOutputStream;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class Payment extends JFrame implements ActionListener {

    JLabel lTitle, lTid, lSource, lDestination, lClass, lPrice, lSeatNo, lPaymentMethod, lCardNumber, lUpiId;
    JTextField tfTid, tfSource, tfDestination, tfClass, tfPrice, tfSeatNo, tfCardNumber, tfUpiId;
    JRadioButton rbCard, rbUpi;
    ButtonGroup bgPayment;
    JButton btnPay, btnDownloadTicket;
    boolean paymentDone = false;

    String tid, source, destination, className, price;
    int seatNo;

    public Payment(String tid, String source, String destination, String className, String price, int seatNo) {
        super("Payment Page");
        this.tid = tid;
        this.source = source;
        this.destination = destination;
        this.className = className;
        this.price = price;
        this.seatNo = seatNo;

        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Use GridBagLayout for better alignment
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        lTitle = new JLabel("Payment Details", JLabel.CENTER);
        lTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 28));
        lTitle.setForeground(new Color(232, 2, 125));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lTitle, gbc);

        gbc.gridwidth = 1;

        // Ticket info
        lTid = new JLabel("Ticket ID:"); tfTid = new JTextField(tid); tfTid.setEditable(false);
        lSource = new JLabel("Source:"); tfSource = new JTextField(source); tfSource.setEditable(false);
        lDestination = new JLabel("Destination:"); tfDestination = new JTextField(destination); tfDestination.setEditable(false);
        lClass = new JLabel("Class:"); tfClass = new JTextField(className); tfClass.setEditable(false);
        lPrice = new JLabel("Price:"); tfPrice = new JTextField(price); tfPrice.setEditable(false);
        lSeatNo = new JLabel("Seat No:"); tfSeatNo = new JTextField(String.valueOf(seatNo)); tfSeatNo.setEditable(false);

        // Add fields
        gbc.gridx = 0; gbc.gridy = 1; add(lTid, gbc); gbc.gridx = 1; add(tfTid, gbc);
        gbc.gridx = 0; gbc.gridy = 2; add(lSource, gbc); gbc.gridx = 1; add(tfSource, gbc);
        gbc.gridx = 0; gbc.gridy = 3; add(lDestination, gbc); gbc.gridx = 1; add(tfDestination, gbc);
        gbc.gridx = 0; gbc.gridy = 4; add(lClass, gbc); gbc.gridx = 1; add(tfClass, gbc);
        gbc.gridx = 0; gbc.gridy = 5; add(lPrice, gbc); gbc.gridx = 1; add(tfPrice, gbc);
        gbc.gridx = 0; gbc.gridy = 6; add(lSeatNo, gbc); gbc.gridx = 1; add(tfSeatNo, gbc);

        // Payment Method
        lPaymentMethod = new JLabel("Payment Method:");
        rbCard = new JRadioButton("Card");
        rbUpi = new JRadioButton("UPI");
        bgPayment = new ButtonGroup();
        bgPayment.add(rbCard); bgPayment.add(rbUpi);
        JPanel paymentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        paymentPanel.add(rbCard); paymentPanel.add(rbUpi);

        gbc.gridx = 0; gbc.gridy = 7; add(lPaymentMethod, gbc); gbc.gridx = 1; add(paymentPanel, gbc);

        // Card & UPI Fields
        lCardNumber = new JLabel("Card Number:"); tfCardNumber = new JTextField();
        lUpiId = new JLabel("UPI ID:"); tfUpiId = new JTextField();
        lCardNumber.setVisible(false); tfCardNumber.setVisible(false);
        lUpiId.setVisible(false); tfUpiId.setVisible(false);

        rbCard.addActionListener(e -> { lCardNumber.setVisible(true); tfCardNumber.setVisible(true); lUpiId.setVisible(false); tfUpiId.setVisible(false); });
        rbUpi.addActionListener(e -> { lCardNumber.setVisible(false); tfCardNumber.setVisible(false); lUpiId.setVisible(true); tfUpiId.setVisible(true); });

        gbc.gridx = 0; gbc.gridy = 8; add(lCardNumber, gbc); gbc.gridx = 1; add(tfCardNumber, gbc);
        gbc.gridx = 0; gbc.gridy = 9; add(lUpiId, gbc); gbc.gridx = 1; add(tfUpiId, gbc);

        // Buttons
        btnPay = new JButton("Pay");
        btnDownloadTicket = new JButton("Download Ticket"); btnDownloadTicket.setEnabled(false);
        btnPay.addActionListener(this); btnDownloadTicket.addActionListener(this);

        gbc.gridx = 0; gbc.gridy = 10; add(btnPay, gbc);
        gbc.gridx = 1; add(btnDownloadTicket, gbc);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnPay) {
            if (!rbCard.isSelected() && !rbUpi.isSelected()) { JOptionPane.showMessageDialog(this, "Select a payment method."); return; }
            if (rbCard.isSelected()) { String cardNum = tfCardNumber.getText().trim(); if (cardNum.isEmpty() || cardNum.length()!=16 || !cardNum.matches("\\d+")) { JOptionPane.showMessageDialog(this,"Enter valid 16-digit card."); return; } }
            if (rbUpi.isSelected()) { String upi = tfUpiId.getText().trim(); if (upi.isEmpty() || !upi.contains("@")) { JOptionPane.showMessageDialog(this,"Enter valid UPI ID."); return; } }

            paymentDone = true; JOptionPane.showMessageDialog(this, "Payment successful!"); btnDownloadTicket.setEnabled(true); btnPay.setEnabled(false);

        } else if (e.getSource() == btnDownloadTicket) {
            if (!paymentDone) { JOptionPane.showMessageDialog(this,"Complete payment first."); return; }
            try {
                String filename = "Ticket_" + tid + ".pdf";
                Document doc = new Document();
                PdfWriter.getInstance(doc,new FileOutputStream(filename));
                doc.open();
                com.itextpdf.text.Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD,22, BaseColor.BLUE);
                Paragraph title = new Paragraph("Flight Ticket",titleFont); title.setAlignment(Element.ALIGN_CENTER); doc.add(title);
                doc.add(new Paragraph(" "));
                com.itextpdf.text.Font infoFont = FontFactory.getFont(FontFactory.HELVETICA,16,BaseColor.BLACK);
                doc.add(new Paragraph("Ticket ID: "+tid,infoFont));
                doc.add(new Paragraph("Source: "+source,infoFont));
                doc.add(new Paragraph("Destination: "+destination,infoFont));
                doc.add(new Paragraph("Class: "+className,infoFont));
                doc.add(new Paragraph("Price: "+price,infoFont));
                doc.add(new Paragraph("Seat No: "+seatNo,infoFont));
                doc.close();
                JOptionPane.showMessageDialog(this,"Ticket downloaded as "+filename);
                if (Desktop.isDesktopSupported()) Desktop.getDesktop().open(new File(filename));
            } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); ex.printStackTrace(); }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Payment("12345","New York","London","Economy","500",12).setVisible(true));
    }
}


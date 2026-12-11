/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class CancelTicket extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13, l14;
    JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9, tf10, tf11;
    JButton bt1, bt2;
    JPanel p1, p2, p3;
    Choice ch1;
    Font f, f1;

    public CancelTicket() {
        super("Cancel Airlines India Flight");
        setSize(1100, 650);
        setLocation(50, 10);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 18);

        ch1 = new Choice();

        // Load ticket IDs with status 'Success'
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT DISTINCT tid FROM bookedflight WHERE status='Success'";
            ResultSet rs = obj.stm.executeQuery(q);
            while (rs.next()) {
                String tid = rs.getString("tid");
                System.out.println("Adding ticket id: " + tid);
                ch1.add(tid);
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Labels
        l1 = new JLabel("Cancel Your Flight Ticket", JLabel.CENTER);
        l1.setFont(f);
        l1.setForeground(new Color(176, 4, 21));

        l2 = new JLabel("Ticket Id");
        l3 = new JLabel("Source");
        l4 = new JLabel("Destination");
        l5 = new JLabel("Class");
        l6 = new JLabel("Price");
        l7 = new JLabel("Flight Code");
        l8 = new JLabel("Flight Name");
        l9 = new JLabel("Journey Date");
        l10 = new JLabel("Journey Time");
        l11 = new JLabel("Username");
        l12 = new JLabel(); // For image
        l13 = new JLabel("Name");
        l14 = new JLabel("Reason");

        JLabel[] labels = {l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l13, l14};
        for (JLabel label : labels) {
            label.setFont(f1);
            label.setForeground(new Color(20, 2, 117));
        }
        ch1.setFont(f1);

        // TextFields
        tf1 = new JTextField(); // source
        tf2 = new JTextField(); // destination
        tf3 = new JTextField(); // class
        tf4 = new JTextField(); // price
        tf5 = new JTextField(); // flight code
        tf6 = new JTextField(); // flight name
        tf7 = new JTextField(); // journey date
        tf8 = new JTextField(); // journey time
        tf9 = new JTextField(); // username
        tf10 = new JTextField(); // name
        tf11 = new JTextField(); // reason (editable)

        JTextField[] fields = {tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9, tf10};
        for (JTextField tf : fields) {
            tf.setEditable(false);
            tf.setFont(f1);
        }
        tf11.setFont(f1);

        // Buttons
        bt1 = new JButton("Cancel Flight");
        bt2 = new JButton("Back");

        bt1.setFont(f1);
        bt2.setFont(f1);

        bt1.setBackground(new Color(176, 4, 21));
        bt1.setForeground(Color.WHITE);
        bt2.setBackground(Color.BLACK);
        bt2.setForeground(new Color(230, 225, 225));

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        // Panels and Layout
        p1 = new JPanel(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel(new GridLayout(13, 2, 10, 10));
        p2.add(l2); p2.add(ch1);
        p2.add(l3); p2.add(tf1);
        p2.add(l4); p2.add(tf2);
        p2.add(l5); p2.add(tf3);
        p2.add(l6); p2.add(tf4);
        p2.add(l7); p2.add(tf5);
        p2.add(l8); p2.add(tf6);
        p2.add(l9); p2.add(tf7);
        p2.add(l10); p2.add(tf8);
        p2.add(l11); p2.add(tf9);
        p2.add(l13); p2.add(tf10);
        p2.add(l14); p2.add(tf11);
        p2.add(bt1); p2.add(bt2);

        p3 = new JPanel(new GridLayout(1, 1, 10, 10));
        try {
            ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("FMS/Icon/16.jpg"));
            Image img1 = img.getImage().getScaledInstance(600, 350, Image.SCALE_SMOOTH);
            l12.setIcon(new ImageIcon(img1));
        } catch (Exception e) {
            System.out.println("Image not found!");
        }
        p3.add(l12);

        setLayout(new BorderLayout(10, 10));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);
        add(p3, BorderLayout.WEST);

        // Load first ticket details if available
if (ch1.getItemCount() > 0) {
    loadTicketDetails(ch1.getSelectedItem());  // CORRECT method to get selected item
}


        ch1.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    loadTicketDetails(ch1.getSelectedItem());
                }
            }
        });
    }

    private void loadTicketDetails(String tid) {
        System.out.println("Loading details for ticket ID: " + tid);
        try {
            ConnectionClass obj = new ConnectionClass();
            String q1 = "SELECT * FROM bookedflight WHERE tid='" + tid + "'";
            ResultSet rs = obj.stm.executeQuery(q1);
            if (rs.next()) {
                tf1.setText(rs.getString("source"));
                tf2.setText(rs.getString("destination"));
                tf3.setText(rs.getString("class_name"));
                tf4.setText(rs.getString("price"));
                tf5.setText(rs.getString("fcode"));
                tf6.setText(rs.getString("fname"));
                tf7.setText(rs.getString("journey_date"));
                tf8.setText(rs.getString("journey_time"));
                tf9.setText(rs.getString("username"));
                tf10.setText(rs.getString("name"));
            } else {
                JOptionPane.showMessageDialog(this, "No details found for ticket ID: " + tid);
                // Clear fields if no data
                tf1.setText("");
                tf2.setText("");
                tf3.setText("");
                tf4.setText("");
                tf5.setText("");
                tf6.setText("");
                tf7.setText("");
                tf8.setText("");
                tf9.setText("");
                tf10.setText("");
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == bt1) {
            String tid = ch1.getSelectedItem();
            String reason = tf11.getText().trim();

            if (reason.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a reason for cancellation.");
                return;
            }

            try {
                ConnectionClass obj3 = new ConnectionClass();

                String ql = "INSERT INTO cancelFlight (tid, source, destination, class_name, price, fcode, fname, journey_date, journey_time, username, name, reason) VALUES " +
                        "('" + tid + "', '" + tf1.getText() + "', '" + tf2.getText() + "', '" + tf3.getText() + "', '" + tf4.getText() + "', '" + tf5.getText() + "', '" + tf6.getText() + "', '" + tf7.getText() + "', '" + tf8.getText() + "', '" + tf9.getText() + "', '" + tf10.getText() + "', '" + reason + "')";

                String q2 = "UPDATE bookedflight SET status='cancel' WHERE tid='" + tid + "'";

                int insertCount = obj3.stm.executeUpdate(ql);

                if (insertCount == 1) {
                    obj3.stm.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null, "Your flight successfully canceled");
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Error in cancellation, please try again.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error occurred: " + ex.getMessage());
            }
        } else if (ae.getSource() == bt2) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new CancelTicket().setVisible(true);
    }
}

/*import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class CancelFlight extends JFrame implements ActionListener, ItemListener {
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13, l14;
    JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9, tf10, tf11;
    JButton bt1, bt2;
    JPanel p1, p2, p3;
    Choice ch1;
    Font f, f1;

    public CancelFlight() {
        super("Cancel Airlines India Flight");
        setSize(1100, 650);
        setLocation(50, 10);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 18);

        ch1 = new Choice();

        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "select distinct tid from bookedflight where status='Success'";
            ResultSet rest = obj.stm.executeQuery(q);
            while (rest.next()) {
                ch1.add(rest.getString("tid"));
            }
            rest.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        l1 = new JLabel("Cancel Your Flight Ticket", JLabel.CENTER);
        l1.setFont(f);
        l1.setForeground(new Color(176, 4, 21));

        l2 = new JLabel("Ticket Id");
        l3 = new JLabel("Source");
        l4 = new JLabel("Destination");
        l5 = new JLabel("Class");
        l6 = new JLabel("Price");
        l7 = new JLabel("Flight Code");
        l8 = new JLabel("Flight Name");
        l9 = new JLabel("Journey Date");
        l10 = new JLabel("Journey Time");
        l11 = new JLabel("Username");
        l12 = new JLabel(); // For image
        l13 = new JLabel("Name");
        l14 = new JLabel("Reason");

        JLabel[] labels = {l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l13, l14};
        for (JLabel label : labels) {
            label.setFont(f1);
            label.setForeground(new Color(20, 2, 117));
        }
        ch1.setFont(f1);

        tf1 = new JTextField(); // Source
        tf2 = new JTextField(); // Destination
        tf3 = new JTextField(); // Class
        tf4 = new JTextField(); // Price
        tf5 = new JTextField(); // Flight Code
        tf6 = new JTextField(); // Flight Name
        tf7 = new JTextField(); // Journey Date
        tf8 = new JTextField(); // Journey Time
        tf9 = new JTextField(); // Username
        tf10 = new JTextField(); // Name
        tf11 = new JTextField(); // Reason (user input)

        // Set all fields except reason editable false
        JTextField[] fields = {tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9, tf10};
        for (JTextField tf : fields) {
            tf.setEditable(false);
            tf.setFont(f1);
        }
        tf11.setFont(f1); // Reason is editable

        bt1 = new JButton("Cancel Flight");
        bt2 = new JButton("Back");

        bt1.setFont(f1);
        bt2.setFont(f1);

        bt1.setBackground(new Color(176, 4, 21));
        bt1.setForeground(Color.WHITE);
        bt2.setBackground(Color.BLACK);
        bt2.setForeground(new Color(230, 225, 225));

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(13, 2, 10, 10));

        p2.add(l2);
        p2.add(ch1);
        p2.add(l3);
        p2.add(tf1);
        p2.add(l4);
        p2.add(tf2);
        p2.add(l5);
        p2.add(tf3);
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
        p2.add(l13);
        p2.add(tf10);
        p2.add(l14);
        p2.add(tf11);
        p2.add(bt1);
        p2.add(bt2);

        p3 = new JPanel();
        p3.setLayout(new GridLayout(1, 1, 10, 10));

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("FMS/Icon/16.jpg"));
        Image img1 = img.getImage().getScaledInstance(600, 350, Image.SCALE_SMOOTH);
        ImageIcon icl = new ImageIcon(img1);
        l12.setIcon(icl);
        p3.add(l12);

        setLayout(new BorderLayout(10, 10));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);
        add(p3, BorderLayout.WEST);

        ch1.addItemListener(this);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == ch1 && e.getStateChange() == ItemEvent.SELECTED) {
            String tid = ch1.getSelectedItem();
            try {
                ConnectionClass obj = new ConnectionClass();
                String q1 = "select * from bookedflight where tid='" + tid + "'";
                ResultSet rest1 = obj.stm.executeQuery(q1);
                if (rest1.next()) {
                    tf1.setText(rest1.getString("source"));
                    tf2.setText(rest1.getString("destination"));
                    tf3.setText(rest1.getString("class_name"));
                    tf4.setText(rest1.getString("price"));
                    tf5.setText(rest1.getString("fcode"));
                    tf6.setText(rest1.getString("fname"));
                    tf7.setText(rest1.getString("journey_date"));
                    tf8.setText(rest1.getString("journey_time"));
                    tf9.setText(rest1.getString("username"));
                    tf10.setText(rest1.getString("name"));
                }
                rest1.close();
            } catch (Exception exx) {
                exx.printStackTrace();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == bt1) {
            String tid = ch1.getSelectedItem();
            String source = tf1.getText();
            String destination = tf2.getText();
            String classname = tf3.getText();
            String price = tf4.getText();
            String fcode = tf5.getText();
            String fname = tf6.getText();
            String jdate = tf7.getText();
            String jtime = tf8.getText();
            String username = tf9.getText();
            String name = tf10.getText();
            String reason = tf11.getText().trim();
            String status = "cancel";

            if (reason.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a reason for cancellation.");
                return;
            }

            try {
                ConnectionClass obj3 = new ConnectionClass();
                String ql = "insert into cancelFlight values ('" + tid + "', '" + source + "', '" + destination + "', '" + classname + "','" + price + "','" + fcode + "','" + fname + "','" + jdate + "','" + jtime + "','" + username + "','" + name + "','" + reason + "')";
                String q2 = "update bookedflight set status='" + status + "' where tid='" + tid + "'";
                int aa = obj3.stm.executeUpdate(ql);
                if (aa == 1) {
                    obj3.stm.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null, "Your flight successfully canceled");
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Please! Fill all details carefully");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        if (ae.getSource() == bt2) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new CancelFlight().setVisible(true);
    }
}
*/
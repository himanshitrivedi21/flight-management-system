/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class FlightJourneyDetails extends JFrame {
    JTable t;
    String[] x = {"Ticket ID", "Source", "Destination", "Class", "Price", "Flight Code", "Flight Name", "Journey Date", "Journey Time", "Username", "Name"};
    String[][] y = new String[20][11];
    Font f;

    FlightJourneyDetails(String src, String dst) {
        super("Flight Journey Details");
        setSize(1300, 400);
        setLocation(0, 10);
        f = new Font("MS UI Gothic", Font.BOLD, 17);

        int i = 0; // row counter
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT * FROM bookedflight WHERE source='" + src + "' AND destination='" + dst + "'";
            ResultSet rest = obj.stm.executeQuery(q);

            while (rest.next() && i < 20) {
                int j = 0; // column counter
                y[i][j++] = rest.getString("tid");
                y[i][j++] = rest.getString("source");
                y[i][j++] = rest.getString("destination");
                y[i][j++] = rest.getString("class_name");
                y[i][j++] = rest.getString("price");
                y[i][j++] = rest.getString("fcode");
                y[i][j++] = rest.getString("fname");
                y[i][j++] = rest.getString("journey_date");
                y[i][j++] = rest.getString("journey_time");
                y[i][j++] = rest.getString("username");
                y[i][j++] = rest.getString("name");
                i++;
            }
            t = new JTable(y, x);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        t.setFont(f);
        t.setBackground(Color.BLACK);
        t.setForeground(Color.WHITE);
        t.setRowHeight(25);

        JScrollPane js = new JScrollPane(t);
        add(js);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FlightJourneyDetails("Delhi", "Mumbai");
    }
}

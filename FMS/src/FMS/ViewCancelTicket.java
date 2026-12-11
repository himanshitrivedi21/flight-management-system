/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class ViewCancelTicket extends JFrame {

    JTable table;
    String[] columnNames = {
        "Ticket ID", "Source", "Destination", "Class", "Price", "Flight Code",
        "Flight Name", "Journey Date", "Journey Time", "Username", "Name", "Reason"
    };
    String[][] data = new String[100][12];  // Up to 100 cancelled tickets
    Font tableFont;

    public ViewCancelTicket() {
        super("All Cancelled Flight Details");

        setSize(1300, 400);
        setLocation(100, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set black background for the frame content pane
        getContentPane().setBackground(Color.BLACK);

        tableFont = new Font("Arial", Font.PLAIN, 16);

        try {
            ConnectionClass conn = new ConnectionClass();
            String query = "SELECT * FROM cancelFlight";
            ResultSet rs = conn.stm.executeQuery(query);

            int i = 0;
            while (rs.next() && i < 100) {
                data[i][0] = rs.getString("tid");
                data[i][1] = rs.getString("source");
                data[i][2] = rs.getString("destination");
                data[i][3] = rs.getString("class_name");
                data[i][4] = rs.getString("price");
                data[i][5] = rs.getString("fcode");
                data[i][6] = rs.getString("fname");
                data[i][7] = rs.getString("journey_date");
                data[i][8] = rs.getString("journey_time");
                data[i][9] = rs.getString("username");
                data[i][10] = rs.getString("name");
                data[i][11] = rs.getString("reason");
                i++;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable(data, columnNames);
        table.setFont(tableFont);
        table.setRowHeight(25);
        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);
        table.setGridColor(Color.GRAY);

        // Set table header background and foreground for contrast
        table.getTableHeader().setBackground(Color.DARK_GRAY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));

        // Set preferred widths to encourage horizontal scrolling
        int[] columnWidths = {100, 150, 150, 80, 80, 100, 150, 120, 100, 120, 150, 250};
        for (int col = 0; col < columnWidths.length; col++) {
            table.getColumnModel().getColumn(col).setPreferredWidth(columnWidths[col]);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBackground(Color.BLACK);
        scrollPane.getViewport().setBackground(Color.BLACK);

        // Always show both scrollbars
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        add(scrollPane);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ViewCancelTicket().setVisible(true);
        });
    }
}

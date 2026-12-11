/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;

public class ViewBookFlight extends JFrame {
    
    JTable t;
    String x[]={"Ticket ID", "Source", "Destination", "Class", "Flight Code", "Flight Name", "Journey Date", "Journey Time", "Username", "Name", "Status", "Price"};
    String y[][]= new String[50][12];
    int i=0,j=0;
    Font f;
    ViewBookFlight()
    {
        super("Booked Flight Detail");
        setSize(1300,400);
        setLocation(0,20);
        f=new Font("Arial",Font.BOLD,17);
        
        try
        {
             ConnectionClass obj = new ConnectionClass();
             String q="Select * from bookedFlight";
             ResultSet rest=obj.stm.executeQuery(q);
             while(rest.next())
             {
                 y[i][j++]=rest.getString("tid");
                 y[i][j++]=rest.getString("source");
                 y[i][j++]=rest.getString("destination");
                 y[i][j++]=rest.getString("class_name");
                 y[i][j++]=rest.getString("fcode");
                 y[i][j++]=rest.getString("fname");
                 y[i][j++]=rest.getString("journey_date");
                 y[i][j++]=rest.getString("journey_time");
                 y[i][j++]=rest.getString("username");
                 y[i][j++]=rest.getString("name");
                 y[i][j++]=rest.getString("status");
                 y[i][j++]=rest.getString("price");
                 i++;
                 j=0;
             }
             t=new JTable(y,x);
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        t.setFont(f);
        t.setBackground(Color.BLACK);
        t.setForeground(Color.WHITE);
        JScrollPane js=new JScrollPane(t);
        js.setPreferredSize(new Dimension(1250, 350));
        add(js);
    }
    public static void main(String[] args)
    {
        new ViewBookFlight().setVisible(true);
    }
}

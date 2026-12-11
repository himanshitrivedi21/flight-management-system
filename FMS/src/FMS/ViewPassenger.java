/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class ViewPassenger extends JFrame
{
    JTable t;
    String x[]={"Username","Name","Age","Date of Birth","Phone","Email ID","Nationality","Gender","Passport","Address"};
    String y[][]= new String[50][10];
    int i=0,j=0;
    Font f;
    
    ViewPassenger()
    {
        super("All Passenger Detail");
        setSize(1300,400);
        setLocation(0,20);
        f=new Font("Arial",Font.BOLD,17);
        
        try
        {
             ConnectionClass obj = new ConnectionClass();
             String q="Select * from passenger";
             ResultSet rest=obj.stm.executeQuery(q);
             while(rest.next())
             {
                 y[i][j++]=rest.getString("username");
                 y[i][j++]=rest.getString("name");
                 y[i][j++]=rest.getString("age");
                 y[i][j++]=rest.getString("dob");
                 y[i][j++]=rest.getString("phone");
                 y[i][j++]=rest.getString("email");
                 y[i][j++]=rest.getString("nationality");
                 y[i][j++]=rest.getString("gender");
                 y[i][j++]=rest.getString("passport");
                  y[i][j++]=rest.getString("address");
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
        new ViewPassenger().setVisible(true);
    }
}

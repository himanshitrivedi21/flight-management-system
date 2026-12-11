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

public class HomePage extends JFrame implements ActionListener{
    
    JLabel l1,l2;
    Font f,f1,f2;
    
    HomePage()
    {
        super("Airlines India HomePage");
        setSize(1550,800);
        setLocation(0,20);
        
        f=new Font("Lucida Fax",Font.BOLD,20);
        f1=new Font("Gadugi",Font.BOLD,18);
        f2=new Font("MS UI Gothic",Font.BOLD,18);
        
         l1 = new JLabel();
        l1.setBounds(0, 0, 1550, 800);
        l1.setLayout(null);
        
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("FMS/icon/13.jpg"));
        Image i1=img.getImage().getScaledInstance(1550,800,Image.SCALE_SMOOTH);
        ImageIcon img2=new ImageIcon(i1);
        l1.setIcon(img2);
        
        JMenuBar m1= new JMenuBar();
        JMenu men1=new JMenu("Passenger Profile");
        JMenuItem ment1=new JMenuItem("Add Passenger Profile");
        JMenuItem ment2=new JMenuItem("View Passenger Profile");
        men1.add(ment1);
        men1.add(ment2);
        m1.add(men1);
        
        JMenu men2=new JMenu("Manage Passenger");
        JMenuItem ment3=new JMenuItem("Update Passenger Profile");
        men2.add(ment3);
        m1.add(men2);
        
        JMenu men3=new JMenu("Your Flight");
        JMenuItem ment4=new JMenuItem("Book Flight");
        JMenuItem ment6=new JMenuItem("view Book Flight");
        men3.add(ment4);
        men3.add(ment6);
        m1.add(men3);
        
        
        JMenu men4=new JMenu("Journey Details");
        JMenuItem ment7=new JMenuItem("Flight Details");
        JMenuItem ment8=new JMenuItem("Flight Zone");
        men4.add(ment7);
        men4.add(ment8);
        m1.add(men4);
        
        
        JMenu men5=new JMenu("Cancellation");
        JMenuItem ment9 =new JMenuItem("Cancel Ticket");
        JMenuItem ment10=new JMenuItem("View Cancel Ticket");
        men5.add(ment9);
        men5.add(ment10);
        m1.add(men5);
        
        
        JMenu men6=new JMenu("Bill");
        JMenuItem ment11 =new JMenuItem("Check Payment");
        men6.add(ment11);
        m1.add(men6);
        
        
        JMenu men7=new JMenu("Logout");
        JMenuItem ment12 =new JMenuItem("Exit");
        men7.add(ment12);
        m1.add(men7);
        
        men1.setFont(f);
        men2.setFont(f);
        men3.setFont(f);
        men4.setFont(f);
        men5.setFont(f);
        men6.setFont(f);
        men7.setFont(f);
        
        ment1.setFont(f1);
        ment2.setFont(f1);
        ment3.setFont(f1);
        ment4.setFont(f1);
        ment6.setFont(f1);
        ment7.setFont(f1);
        ment8.setFont(f1);
        ment9.setFont(f1);
        ment10.setFont(f1);
        ment11.setFont(f1);
        ment12.setFont(f1);
        
        
        men7.setForeground(Color.red);
        ment12.setForeground(Color.red);
        
        ment1.addActionListener(this);
        ment2.addActionListener(this);
        ment3.addActionListener(this); 
        ment4.addActionListener(this);
        ment6.addActionListener(this);
        ment7.addActionListener(this);
        ment8.addActionListener(this);
        ment9.addActionListener(this);
        ment10.addActionListener(this);
        ment11.addActionListener(this);
        ment12.addActionListener(this);
        setJMenuBar(m1);
        add(l1);
        
        
        
        
    }
    public void actionPerformed(ActionEvent e) {
        
       String cmd=e.getActionCommand();
       
       if(cmd.equals("Add Passenger Profile"))
       {
           new AddPassengerDetail().setVisible(true);
           
       }
       
       else if(cmd.equals("View Passenger Profile"))
       {
           new ViewPassenger().setVisible(true);
           
       }
       
       else if(cmd.equals("Update Passenger Profile"))
       {
           new UpdatePassenger().setVisible(true);
           
       }
      
       
       else if(cmd.equals("Book Flight"))
       {
           new BookFlight().setVisible(true);
           
       }
       
    
       
       else if(cmd.equals("view Book Flight"))
       {
           new ViewBookFlight().setVisible(true);
           
       }
      
       
       else if(cmd.equals("Flight Details"))
       {
           new FlightJourney().setVisible(true);
           
       }
       
       else if(cmd.equals("Flight Zone"))
       {
           new FlightZone().setVisible(true);
           
       }
       
       else if(cmd.equals("Cancel Ticket"))
       {
           new CancelTicket().setVisible(true);
           
       }
       
       
       else if(cmd.equals("View Cancel Ticket"))
       {
           new ViewCancelTicket().setVisible(true);
           
       }
       
       
       else if(cmd.equals("Check Payment"))
       {
           new checkPaymentDetails().setVisible(true);
           
       }
       
       
       else if(cmd.equals("Exit"))
       {
           System.exit(0);
           
       }
    
       
    }
      public static void main(String[] args)
    {
        new HomePage().setVisible(true);
    }
}

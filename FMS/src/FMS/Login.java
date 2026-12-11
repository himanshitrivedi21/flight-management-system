/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FMS;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener
{
    JLabel l1,l2,l3,l4;
    JButton bt1,bt2;
    JPasswordField pf;
    JTextField tf;
    JFrame f;
  
    Login()
    {
        f=new JFrame ("Login Account");
        f.setBackground(Color.WHITE);
        f.setLayout(null);
        
        l1=new JLabel();
        l1.setBounds(0,0,580,350);
        l1.setLayout(null);
        
        ImageIcon img=new ImageIcon(ClassLoader.getSystemResource("FMS/icon/11.jpg"));
        Image i1=img.getImage().getScaledInstance(580,350,Image.SCALE_SMOOTH);
        ImageIcon img2=new ImageIcon(i1);
        l1.setIcon(img2);
        
        l2=new JLabel("Username:");
        l2.setBounds(100,100,150,30);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l2);
        f.add(l1);
        
        l3=new JLabel("Login Account");
        l3.setBounds(200,30,200,30);
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l3);
        
        l4=new JLabel("Password:");
        l4.setBounds(100,150,150,30);
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Arial",Font.BOLD,20));
        l1.add(l4);
        
        tf= new JTextField();
        tf.setBounds(250, 100, 180,30);
        l1.add(tf);
        
        pf= new JPasswordField();
        pf.setBounds(250,150, 180,30);
        l1.add(pf);
        
        bt1= new JButton("Login");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.WHITE);
        bt1.setBounds(150,220,100,30);
        bt1.addActionListener(this);
        l1.add(bt1);
        
        bt2= new JButton("Sign Up");
        bt2.setBackground(Color.BLACK);
        bt2.setForeground(Color.WHITE);
        bt2.setBounds(280, 220, 100, 30);
        bt2.addActionListener(this);
        l1.add(bt2);
        
        f.setSize(580, 350);
        f.setLocation(300, 100);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==bt1)
        {
            String Username=tf.getText();
            String pass=pf.getText();
            try
            {
              ConnectionClass obj=new ConnectionClass();
              String q="select * from signup where username='"+Username+"' and password='"+pass+"'";
              ResultSet rs=obj.stm.executeQuery(q);
              if(rs.next())
              {
                  new HomePage().setVisible(true);
                  f.setVisible(false);
              }
              else
              {
                  JOptionPane.showMessageDialog(null, "Invalid Username or Password!");
                   f.setVisible(false);
                   f.setVisible(false);
              }
            }
            catch(Exception ex)
            {
             ex.printStackTrace();
            }
                    
        }
        if(e.getSource()==bt2)
        {
            f.setVisible(false);
            new SignUpWindow();  
        }
    }
    
    public static void main(String[] args)
    {
        new Login();
    }
}

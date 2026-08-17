package view;

import controller.mainController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class mainView extends JFrame{
    private mainController controller;
    private JLabel label1;
    private JButton btn1, btn2;
    private JPanel panel1, panel2, panel3, panel4, mainPanel;
    
    
    public mainView(mainController controller){
    	this.controller = controller; 
        label1 = new JLabel("Gestion des contacts");
        label1.setForeground(Color.blue);
        label1.setFont(new Font("Arial", Font.PLAIN, 24));
        btn1 = new JButton("Contacts");
        btn2 = new JButton("Groups");
        
        btn1.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		controller.openContacts();
        	}
        });
        
        btn2.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		controller.openGroupes();
        	}
        });
        
        
        
        panel1 = new JPanel();
        panel1.add(label1);
        
        panel2 = new JPanel();
        panel2.add(btn1);
        
        panel3 = new JPanel();
        panel3.add(btn2);
        
        panel4 = new JPanel();
        panel4.setLayout(new BoxLayout(panel4, BoxLayout.Y_AXIS));
        panel4.add(panel2);
        panel4.add(panel3);
        
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(panel1, BorderLayout.NORTH);
        mainPanel.add(panel4, BorderLayout.WEST);
        
        
        
        this.add(mainPanel);
        this.setTitle("Projet NFA035");
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(420,100);
        this.setSize(700,700);
        
    }
}

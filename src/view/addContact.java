package view;

import controller.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;
import model.*;

public class addContact extends JFrame {

	private contactsController controller;
	private JLabel label1, label2, label3, label4, label5, label6, label7;
	private JTextField textfield1, textfield2, textfield3;
	private DefaultTableModel model1;
	private JTable table1;
	private JCheckBox checkbox1, checkbox2, checkbox3, checkbox4, checkbox5;
	private JButton btn1, btn2;
	private JPanel panel1, panel2, panel3, panel4, panel5, panel6, panel7, panel8, panel9, mainPanel;
	private String[] header = { "Region Code", "Phone number" };
	private JScrollPane JScrollPane1;
        Contact contact;
        //private ArrayList<Groupe> groupes = controller.getGroups();

	public addContact(contactsController controller) {
		this.controller = controller;
		label1 = new JLabel("Gestion des contacts");
		label1.setForeground(Color.blue);
		label1.setFont(new Font("Arial", Font.PLAIN, 24));

		panel1 = new JPanel();
		panel1.add(label1);

		label2 = new JLabel("New Contact");
		label2.setForeground(Color.red);
		label2.setFont(new Font("Arial", Font.PLAIN, 21));

		panel2 = new JPanel();
		panel2.add(label2);

		label3 = new JLabel("First name");
		textfield1 = new JTextField(15);

		panel3 = new JPanel();
		panel3.add(label3);
		panel3.add(textfield1);

		label4 = new JLabel("Last name");
		textfield2 = new JTextField(15);

		panel4 = new JPanel();
		panel4.add(label4);
		panel4.add(textfield2);

		label5 = new JLabel("City");
		textfield3 = new JTextField(15);

		panel5 = new JPanel();
		panel5.add(label5);
		panel5.add(textfield3);

		label6 = new JLabel("Phone numbers");

		model1 = new DefaultTableModel(header, 7);
		table1 = new JTable(model1);

		panel9 = new JPanel();
		panel9.setLayout(new BoxLayout(panel9, BoxLayout.Y_AXIS));
		panel9.add(panel3);
		panel9.add(panel4);
		panel9.add(panel5);

		panel6 = new JPanel();
		panel6.setPreferredSize(new Dimension(100, 300));
		panel6.setLayout(new BorderLayout());

		panel6.add(label6, BorderLayout.NORTH);

		JScrollPane1 = new JScrollPane(table1);
		JScrollPane1.setPreferredSize(new Dimension(100, 300));
		panel6.add(JScrollPane1, BorderLayout.CENTER);

		label7 = new JLabel("Add the contact to Groups");

		checkbox1 = new JCheckBox("No Groups", true);
//                checkbox1.addItemListener(new ItemListener(){
//
//                    @Override
//                    public void itemStateChanged(ItemEvent e) {
//                        
//                    }
//                    
//                });
		checkbox2 = new JCheckBox("Family", false);
//                checkbox2.addItemListener(new ItemListener(){
//                    public void itemStateChanged(ItemEvent e){
//                        for(Groupe g: groupes){
//                            if(g.getNom().equals(checkbox2)){
//                                g.addContact(contact);
//                                break;
//                            }
//                        }
//                        
//                    }
//                });
		checkbox3 = new JCheckBox("Friends", false);
//                checkbox3.addItemListener(new ItemListener(){
//                    public void itemStateChanged(ItemEvent e){
//                        for(Groupe g: groupes){
//                            if(g.getNom().equals(checkbox3)){
//                                g.addContact(contact);
//                                break;
//                            }
//                        }
//                        
//                    }
//                });
		checkbox4 = new JCheckBox("Co-Workers", false);
//                checkbox3.addItemListener(new ItemListener(){
//                    public void itemStateChanged(ItemEvent e){
//                        for(Groupe g: groupes){
//                            if(g.getNom().equals(checkbox3)){
//                                g.addContact(contact);
//                                break;
//                            }
//                        }
//                        
//                    }
//                });
		checkbox5 = new JCheckBox("....", false);

		btn1 = new JButton("Save");
		btn1.addActionListener(this::save);
		btn2 = new JButton("Cancel");
		btn2.addActionListener(this::cancel);

		panel7 = new JPanel();
		panel7.setLayout(new BoxLayout(panel7, BoxLayout.Y_AXIS));
		panel7.add(panel9);
		panel7.add(panel6);
		panel7.add(label7);
		panel7.add(checkbox1);
		panel7.add(checkbox2);
		panel7.add(checkbox3);
		panel7.add(checkbox4);
		panel7.add(checkbox5);

		panel8 = new JPanel();
		panel8.setLayout(new FlowLayout(FlowLayout.RIGHT));
		panel8.add(btn1);
		panel8.add(btn2);

		mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(panel1, BorderLayout.NORTH);
		mainPanel.add(panel2, BorderLayout.WEST);
		mainPanel.add(panel7, BorderLayout.EAST);
		mainPanel.add(panel8, BorderLayout.SOUTH);

		this.add(mainPanel);
		this.setTitle("Projet NFA035");
		this.setVisible(true);
		this.setLocation(420, 420);
		this.setSize(700, 700);
	}

	public void save(ActionEvent e) {
		if (textfield1.getText().isEmpty() || textfield2.getText().isEmpty() || model1.getValueAt(0, 0) == null) {
			JOptionPane.showMessageDialog(this, "Un contact doit avoir un nom, un prenom et un numero de telephonne",
					"Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		} else {
			if (textfield3.getText().isEmpty()) {
				contact = new Contact( textfield2.getText(), textfield1.getText());
				int counter = model1.getRowCount();
				int count = 0;
				for(int j = 0; j < counter; j++) {
					if(model1.getValueAt(j, 0) != null) {
						count++;
					} else {
						break;
					}
				}
				
				for (int i = 0; i < count; i++) {
					if(model1.getValueAt(i, 0) == null) {
						break;
					} else {
						String regCode = (String)model1.getValueAt(i, 0);
						String numero = (String)model1.getValueAt(i, 1);
						contact.ajouterNum(regCode, numero);
					}
					
				}

			} else {
				contact = new Contact(textfield2.getText(),textfield1.getText(),  textfield3.getText());
				int counter = model1.getRowCount();
				int count = 0;
				for(int j = 0; j < counter; j++) {
					if(model1.getValueAt(j, 0) != null) {
						count++;
					} else {
						break;
					}
				}
				
				for (int i = 0; i < count; i++) {
					if(model1.getValueAt(i, 0) == null) {
						break;
					} else {
						String regCode = (String) model1.getValueAt(i, 0) ;
						String numero = (String) model1.getValueAt(i, 1);
						contact.ajouterNum(regCode, numero);
					}
					
				}
			}
			controller.addToGestion(contact);
		}

		controller.saveContacts();
		controller.showListContacts();
		dispose();
	}

	public void cancel(ActionEvent e) {
		int option = JOptionPane.showConfirmDialog(this,
				"Vous voulez quitter cette fenetre?", "Confirmation",
				JOptionPane.YES_NO_OPTION);
		if (option == JOptionPane.YES_OPTION) {
			dispose();
		}
	}

}

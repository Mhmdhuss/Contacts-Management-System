package view;

import javax.swing.*;
import controller.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashSet;
import javax.swing.event.*;
import model.*;

public class contactsView extends JFrame {

    private contactsController controller;
    private JLabel label1, label2, label3;
    private JTextField textfield1;
    private JButton btn1, btn2, btn3, btn4, btn5, btn6, btn7;
    private JList list1;
    public DefaultListModel<Contact> listModel;
    private JPanel panel1, panel2, panel3, panel4, panel5, panel6, panel7, panel8, panel9, panel10, mainPanel;

    public contactsView(contactsController controller) {
        this.controller = controller;

        label1 = new JLabel("Gestion des contacts");
        label1.setForeground(Color.blue);
        label1.setFont(new Font("Arial", Font.PLAIN, 24));

        label2 = new JLabel("Contacts");
        label2.setForeground(Color.red);
        label2.setFont(new Font("Arial", Font.PLAIN, 21));

        label3 = new JLabel("Search");
        textfield1 = new JTextField(30);
        textfield1.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                search();
            }

            public void changedUpdate(DocumentEvent e) {
                search();
            }

            public void removeUpdate(DocumentEvent e) {
                search();
            }

        });

        btn1 = new JButton("Sort by First name");
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                 controller.sorteContacts("prenom");
            }
        });

        btn2 = new JButton("Sort by Last name");
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                 controller.sorteContacts("nom");
            }
        });

        btn3 = new JButton("Sort by City");
        btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                 controller.sorteContacts("ville");
            }
        });

        btn4 = new JButton("Add new Contact");
        btn4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new addContact(controller);
            }
        });

        listModel = new DefaultListModel<Contact>();

        list1 = new JList(listModel);

        btn5 = new JButton("View");
        btn5.addActionListener(this::viewContact);
        btn6 = new JButton("Update");
        btn6.addActionListener(this::updateContact);
        btn7 = new JButton("Delete");
        btn7.addActionListener(this::deleteContact);

        panel1 = new JPanel();
        panel1.add(label1);

        panel2 = new JPanel();
        panel2.add(label2);

        panel3 = new JPanel();
        panel3.add(btn1);

        panel4 = new JPanel();
        panel4.add(btn2);

        panel5 = new JPanel();
        panel5.add(btn3);

        panel6 = new JPanel();
        panel6.add(btn4);

        panel7 = new JPanel();
        panel7.setLayout(new BoxLayout(panel7, BoxLayout.Y_AXIS));
        panel7.add(panel2);
        panel7.add(panel3);
        panel7.add(panel4);
        panel7.add(panel5);
        panel7.add(panel6);

        panel8 = new JPanel();
        panel8.add(label3);
        panel8.add(textfield1);

        panel10 = new JPanel();
        panel10.add(btn5);
        panel10.add(btn6);
        panel10.add(btn7);

        panel9 = new JPanel();
        panel9.setLayout(new BorderLayout());
        panel9.add(panel8, BorderLayout.NORTH);
        panel9.add(new JScrollPane(list1), BorderLayout.CENTER);
        panel9.add(panel10, BorderLayout.SOUTH);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(panel1, BorderLayout.NORTH);
        mainPanel.add(panel7, BorderLayout.WEST);
        mainPanel.add(panel9, BorderLayout.EAST);

        this.add(mainPanel);
        this.setTitle("Projet NFA035");
        this.setLocation(420, 200);
        this.setVisible(true);
        this.setSize(700, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public void showContacts(ArrayList<Contact> c) {
        listModel.clear();
        for (Contact contact : c) {
            listModel.addElement(contact);
        }
    }

    public void search() {
        String text = textfield1.getText();
        ArrayList<Contact> res = controller.searchContact(text);
        showContacts(res);
    }

    public void deleteContact(ActionEvent e) {
        Contact c = (Contact) list1.getSelectedValue();
        controller.deleteContact(c);
        controller.showListContacts();
        controller.saveContacts();
    }

    public void viewContact(ActionEvent e) {
        Contact c = (Contact) list1.getSelectedValue();
        new viewContact(c);
    }

    public void updateContact(ActionEvent e) {
        Contact c = (Contact) list1.getSelectedValue();
        new updateContact(controller, c);
    }

}

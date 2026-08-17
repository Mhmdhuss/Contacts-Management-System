package view;

import controller.*;
import model.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

public class addGroupe extends JFrame {

    private groupesController controller;
    private JLabel label1, label2, label3, label4;
    private JTextField textfield1, textfield2;
    private DefaultTableModel model1;
    private JTable table1;
    private JButton btn1, btn2;
    private String[] headers = {"Contact name", "City", "Add to group"};
    private JPanel panel1, panel2, panel3, panel4, panel5, panel6, mainPanel;
    

    public addGroupe(groupesController controller) {
        this.controller = controller;

        label1 = new JLabel("Gestion des contacts");
        label1.setForeground(Color.blue);
        label1.setFont(new Font("Arial", Font.PLAIN, 24));

        label2 = new JLabel("View Contact");
        label2.setForeground(Color.red);
        label2.setFont(new Font("Arial", Font.PLAIN, 21));

        label3 = new JLabel("Group name");
        textfield1 = new JTextField(15);

        label4 = new JLabel("Description");
        textfield2 = new JTextField(15);

        model1 = new DefaultTableModel(headers, 0) {
            public Class<?> getColumnClass(int column) {
                switch (column) {
                    case 0:
                        return String.class;
                    case 1:
                        return String.class;
                    case 2:
                        return Boolean.class;
                    default:
                        return String.class;
                }
            }
        };
        table1 = new JTable(model1);

        btn1 = new JButton("Save Group");
        btn1.addActionListener(this::addGroup);

        btn2 = new JButton("Cancle");
        btn2.addActionListener(this::Cancel);

        panel1 = new JPanel();
        panel1.add(label1);

        panel2 = new JPanel();
        panel2.add(label2);

        panel3 = new JPanel();
        panel3.add(label3);
        panel3.add(textfield1);

        panel4 = new JPanel();
        panel4.add(label4);
        panel4.add(textfield2);

        panel6 = new JPanel();
        panel6.add(btn1);
        panel6.add(btn2);

        panel5 = new JPanel();
        panel5.setLayout(new BoxLayout(panel5, BoxLayout.Y_AXIS));
        panel5.add(panel3);
        panel5.add(panel4);
        panel5.add(new JScrollPane(table1));
        panel5.add(panel6);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(panel1, BorderLayout.NORTH);
        mainPanel.add(panel2, BorderLayout.WEST);
        mainPanel.add(panel5, BorderLayout.EAST);

        this.add(mainPanel);
        this.setVisible(true);
        this.setLocation(420, 420);
        this.setSize(700, 700);

        showAllContacts(controller.showAllContacts());

    }

    public void addGroup(ActionEvent e) {
            Groupe groupePourAjouter;
        if (textfield1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Un groupe dois au moin avoir un nom",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        } else {
            if (textfield2.getText().isEmpty()) {
                groupePourAjouter = new Groupe(textfield1.getText());
                for(int i = 0; i < model1.getRowCount(); i ++){
                    Boolean chkd = Boolean.valueOf((Boolean)model1.getValueAt(i, 2));
                    if(chkd == true){
                        groupePourAjouter.addContact((Contact) model1.getValueAt(i, 0));
                    }
                }
            } else {
                groupePourAjouter = new Groupe(textfield1.getText(),textfield2.getText());
                for(int i = 0; i < model1.getRowCount(); i ++){
                    Boolean chkd = Boolean.valueOf((Boolean)model1.getValueAt(i, 2));
                    if(chkd == true){
                        groupePourAjouter.addContact((Contact) model1.getValueAt(i, 0));
                    }
                }
            }
            controller.addToGestion(groupePourAjouter);
        }

        controller.saveGroups();
        controller.showGroupes();
        dispose();
    }

    public void Cancel(ActionEvent e) {
        int option = JOptionPane.showConfirmDialog(this,
                "Vous voulez quitter cette fenetre?", "Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    public void showAllContacts(ArrayList<Contact> c) {
        ArrayList<Contact> contacts = new ArrayList<>(c);
        for (Contact x : contacts) {
            model1.insertRow(0, new Object[]{x, x.getVille(), new Boolean(false)});
        }
    }
}

package view;

import javax.swing.*;
import controller.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.*;
import model.*;

public class groupesView extends JFrame {

    private groupesController controller;
    private JLabel label1, label2, label3;
    private JButton btn1, btn2, btn3;
    private DefaultTableModel model1, model2;
    String[] header1 = {"Group name", "Nb of contacts"};
    String[] header2 = {"Contact Name", "Contact City"};
    private JTable tabel1, tabel2;
    private JPanel panel1, panel2, panel3, panel4, panel5, panel6, panel7, mainPanel;

    public groupesView(groupesController controller) {
        this.controller = controller;

        label1 = new JLabel("Gestion des contacts");
        label1.setForeground(Color.blue);
        label1.setFont(new Font("Arial", Font.PLAIN, 24));

        label2 = new JLabel("View Contact");
        label2.setForeground(Color.red);
        label2.setFont(new Font("Arial", Font.PLAIN, 21));

        label3 = new JLabel("List of groups");

        btn1 = new JButton("Add new Group");
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new addGroupe(controller);
            }
        });

        model1 = new DefaultTableModel(header1, 7);

        model2 = new DefaultTableModel(header2, 7);

        tabel1 = new JTable(model1);
        tabel1.addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent e) {
                //model2 = new DefaultTableModel(header2, 7);
                int selectedRow = tabel1.getSelectedRow();
                Groupe g = (Groupe) model1.getValueAt(selectedRow, 0);
                int counter = model2.getRowCount();
                int count = 0;
                for (int j = 0; j < counter; j++) {
                    if (model2.getValueAt(j, 0) != null) {
                        count++;
                    } else {
                        break;
                    }
                }
                int i = 0;
                for (Contact c : g.getContacts()) {
                    model2.setValueAt(c.afficher(), i, 0);
                    model2.setValueAt(c.getVille(), i, 1);
                    i++;
                }
                for(int k = i ; k < 7 ; k++){
                    model2.setValueAt(null, k, 0);
                    model2.setValueAt(null, k, 1);
                }

            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
        });
        tabel2 = new JTable(model2);
        tabel2.addMouseListener(new MouseListener(){

            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = tabel2.getSelectedRow();
                for(Contact c: controller.showAllContacts()){
                    if( (c.getPrenom()+ " " + c.getNom()).equals(model2.getValueAt(selectedRow, 0))){
                        new viewContact(c);
                    }
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
            
        });

        btn2 = new JButton("Update Group");
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new updateGroupe(controller, (Groupe)model1.getValueAt(tabel1.getSelectedRow(), 0));
            }
        });

        btn3 = new JButton("Delete");
        btn3.addActionListener(this::delete);

        panel1 = new JPanel();
        panel1.add(label1);

        panel2 = new JPanel();
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.Y_AXIS));
        panel2.add(label2);
        panel2.add(btn1);

        panel5 = new JPanel();
        panel5.add(btn2);
        panel5.add(btn3);

        panel6 = new JPanel();
        panel6.setLayout(new BoxLayout(panel6, BoxLayout.Y_AXIS));
        panel6.add(label3);
        panel6.add(new JScrollPane(tabel1));
        panel6.add(new JScrollPane(tabel2));
        panel6.add(panel5);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(panel1, BorderLayout.NORTH);
        mainPanel.add(panel2, BorderLayout.WEST);
        mainPanel.add(panel6, BorderLayout.EAST);

        this.add(mainPanel);
        this.setVisible(true);
        this.setLocation(420, 420);
        this.setSize(700, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public void delete(ActionEvent e) {
        int option;
        Groupe G = (Groupe) model1.getValueAt(tabel1.getSelectedRow(), 0);

        option = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment annuler? Toutes les modifications seront perdues.", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            controller.deleteGroupe(G);

            controller.showGroupes();
            controller.saveGroups();

        }

    }

    public void showGroupes(ArrayList<Groupe> g) {
        //model1 = new DefaultTableModel(header1, 7);
        int i = 0;
        while (i < g.size()) {
            for (Groupe x : g) {
                model1.setValueAt(x, i, 0);
                model1.setValueAt(x.showNumContacts(), i, 1);
                i++;
            }
        }
    }

}

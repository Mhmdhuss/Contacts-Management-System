package view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import model.Contact;
import model.PhoneNumber;

public class viewContact extends JFrame{
        private Contact c;
	private JLabel label1, label2, label3, label4, label5, label6, label7;
	private JTextField textfield1, textfield2, textfield3;
	private DefaultTableModel model1;
	private JTable table1;
	private JCheckBox checkbox1, checkbox2, checkbox3, checkbox4, checkbox5;
	private JButton btn1, btn2;
	private JPanel panel1, panel2, panel3, panel4, panel5, panel6, panel7, panel8, panel9, mainPanel;
	private String[] header = { "Region Code", "Phone number" };
	private JScrollPane JScrollPane1;
        
        
	public viewContact( Contact c) {
            
            this.c = c;
            
            label1 = new JLabel("Gestion des contacts");
		label1.setForeground(Color.blue);
		label1.setFont(new Font("Arial", Font.PLAIN, 24));

		panel1 = new JPanel();
		panel1.add(label1);

		label2 = new JLabel("View Contact");
		label2.setForeground(Color.red);
		label2.setFont(new Font("Arial", Font.PLAIN, 21));

		panel2 = new JPanel();
		panel2.add(label2);

		label3 = new JLabel("First name");
		textfield1 = new JTextField(15);
		textfield1.setText(c.getPrenom());
                textfield1.setEnabled(false);

		panel3 = new JPanel();
		panel3.add(label3);
		panel3.add(textfield1);

		label4 = new JLabel("Last name");
		textfield2 = new JTextField(15);
		textfield2.setText(c.getNom());
                textfield2.setEnabled(false);

		panel4 = new JPanel();
		panel4.add(label4);
		panel4.add(textfield2);

		label5 = new JLabel("City");
		textfield3 = new JTextField(15);
		if(!(c.getVille() == null)) {
			textfield3.setText(c.getVille());
		}
                textfield3.setEnabled(false);

		panel5 = new JPanel();
		panel5.add(label5);
		panel5.add(textfield3);

		label6 = new JLabel("Phone numbers");

		model1 = new DefaultTableModel(header, 7);
			ArrayList<PhoneNumber> Numero =  new ArrayList<>(c.getNumero());
			for(int i = 0; i < Numero.size(); i++) {
				for(PhoneNumber pN : Numero) {
					String[] Num = { pN.getRegionCode(), pN.getNumero()};
					model1.setValueAt(Num[0], i, 0);
					model1.setValueAt(Num[1], i, 1);
				}
			}
                        
		table1 = new JTable(model1);
                table1.setEnabled(false);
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
		checkbox2 = new JCheckBox("Family", false);
		checkbox3 = new JCheckBox("Friends", false);
		checkbox4 = new JCheckBox("Co-Workers", false);
		checkbox5 = new JCheckBox("....", false);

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


		mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(panel1, BorderLayout.NORTH);
		mainPanel.add(panel2, BorderLayout.WEST);
		mainPanel.add(panel7, BorderLayout.EAST);

		this.add(mainPanel);
		this.setTitle("Projet NFA035");
		this.setVisible(true);
		this.setLocation(420, 300);
		this.setSize(700, 700);
	}
        
}



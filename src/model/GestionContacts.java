package model;

import java.io.Serializable;
import java.util.*;
import model.*;

public class GestionContacts implements Serializable {
	private ArrayList<Contact> contacts;

	public GestionContacts() {
		contacts = new ArrayList<Contact>();
	}

	public void addContact(Contact c) {
		contacts.add(c);
	}

	public ArrayList<Contact> getContact() {
		return contacts;
	}

	public void deleteContact(Contact c) {
		contacts.remove(c);
	}

	public ArrayList<Contact> chercher(String s) {
		ArrayList<Contact> res = new ArrayList<>();
		for (Contact c : contacts) {
			if (c.getPrenom().toLowerCase().startsWith(s.toLowerCase())) {
				res.add(c);
			}
		}
		return res;
	}
}

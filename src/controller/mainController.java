package controller;

import java.util.*;
import model.*;
import utils.FileManager;
import view.*;

public class mainController {
	private GestionContacts contacts;
	private GestionGroupes groups;
	private mainView main;

	public mainController() {
		this.contacts = new GestionContacts();
		this.groups = new GestionGroupes();
		new mainView(this);
	}

	public void openContacts() {
		chargerDonnees();
		new contactsController(contacts, groups);
	}

	public void openGroupes() {
            chargerDonnees();
            new groupesController(contacts, groups);
            
	}

    public void chargerDonnees(){
        contacts = (GestionContacts) FileManager.loadFromFile("Contacts.data");
        groups = (GestionGroupes) FileManager.loadFromFile("Groupes.data");
    }
}

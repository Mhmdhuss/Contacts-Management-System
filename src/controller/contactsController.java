package controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import model.*;
import utils.FileManager;
import utils.Sorter;
import view.*;

public final class contactsController {
	private GestionContacts gestionC;
	private GestionGroupes gestionG;
	contactsView view;

	public contactsController(GestionContacts contacts, GestionGroupes groups) {
		gestionC = contacts;
		gestionG = groups;

		view = new contactsView(this);
		          
		showListContacts();

	}

	public void showListContacts() {
		view.showContacts(gestionC.getContact());
	}

	public ArrayList<Contact> searchContact(String s) {
		return gestionC.chercher(s);
	}

	public void saveContacts() {
		FileManager.save(gestionC, "Contacts.data");
	}

	public void addToGestion(Contact c) {
		gestionC.addContact(c);
	}
	
	public void deleteContact(Contact c) {
		gestionC.deleteContact(c);
	}
	
	public ArrayList<Contact> getContacts() {
		return gestionC.getContact();
	}
        
        public void updateContact(Contact c1, Contact c2){
            gestionC.deleteContact(c1);
            gestionC.addContact(c2);
        }
        
        public void sorteContacts(String critere) {
        Comparator<Contact> comparator;
        switch (critere) {
            case "nom":
                comparator = Sorter.byLastName();
                break;
            case "ville":
                comparator = Sorter.byCity();
                break;
            default:
                comparator = Sorter.byFirstName();
        }
        gestionC.getContact().sort(comparator);
        showListContacts();
    }
        
    public ArrayList<Groupe> getGroups(){
        return gestionG.getGroupes();
    }
    
    
}

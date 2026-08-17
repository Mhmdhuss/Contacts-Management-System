package model;

import java.io.Serializable;
import java.util.*;

public class Contact implements Serializable {
	private String nom;
	private String prenom;
	private String ville;
	private ArrayList<PhoneNumber> phoneNumbers;
	private HashSet<Groupe> groups;

	public Contact(String nom, String prenom, String ville) {
		this.nom = nom;
		this.prenom = prenom;
		this.ville = ville;

		phoneNumbers = new ArrayList<PhoneNumber>();
		groups = new HashSet<Groupe>();
	}

	public Contact(String nom, String prenom) {
		this.nom = nom;
		this.prenom = prenom;

		phoneNumbers = new ArrayList<PhoneNumber>();
		groups = new HashSet<Groupe>();
	}

	public void setNom(String n) {
		nom = n;
	}

	public void setPrenom(String p) {
		prenom = p;
	}

	public void setVille(String v) {
		ville = v;
	}

	public void ajouterNum(String reg, String num) {
		phoneNumbers.add(new PhoneNumber(reg, num));
	}

	public void ajouterGroup(Groupe g) {
		groups.add(g);
	}

	public String getNom() {
		return nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public String getVille() {
		return ville;
	}

	public ArrayList<PhoneNumber> getNumero() {
		return phoneNumbers;
	}

	public HashSet<Groupe> getGroups() {
		return groups;
	}

	public String toString() {
		return prenom + " " + nom + " - " + ville;
	}
        
        public String afficher(){
            return prenom +" " + nom; 
        }

}

package model;

import java.io.Serializable;
import java.util.HashSet;

public class Groupe implements Serializable {
    private String nom;
    private String desc;
    private HashSet<Contact> contacts;
    
    public Groupe(String n, String d){
        nom = n;
        desc = d;
        
        contacts = new HashSet<Contact> ();
    }
    
    public Groupe(String n){
        nom = n;        
        contacts = new HashSet<Contact> ();
    }
    
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
    
    public HashSet<Contact> getContacts(){
        return new HashSet<Contact>(contacts);
    }
    
    public void addContact(Contact c){
        contacts.add(c);
    }
    
    public String toString(){
        return  nom;
    }
    
    public int showNumContacts(){
        int i = 0;
        for(Contact c : contacts){
            i++;
        }
        return i;
    }
}

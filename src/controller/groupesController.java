package controller;

import model.*;
import controller.*;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import utils.FileManager;
import view.*;

public class groupesController implements Observer{
    private GestionContacts gestionC;
    private GestionGroupes gestionG;
    private groupesView view;
    
    public groupesController(GestionContacts c, GestionGroupes g){
        gestionC = c;
        gestionG = g;
        
        view = new groupesView(this);
        showGroupes();
    }
    
    public void showGroupes(){
        view.showGroupes(gestionG.getGroupes());
    }
    
    public void addToGestion(Groupe gr){
        gestionG.addGroupe(gr);
    }
    
    public void deleteGroupe(Groupe g){
        gestionG.deleteGroupe(g);
    }
    
    
    public void saveGroups(){
        FileManager.save(gestionG, "Groupes.data");
    }
    
    public int getNumContact(){
        int res = 0;
        for(Contact c : gestionC.getContact()){
            res++;
        }
        return res;
    
    }
    
    public ArrayList<Contact> showAllContacts(){
        return gestionC.getContact();
    }
    
    public void updateGroupe(Groupe encien, Groupe nouveau){
        gestionG.deleteGroupe(encien);
        gestionG.addGroupe(nouveau);
        saveGroups();
        view.showGroupes(gestionG.getGroupes());
    }

    @Override
    public void update(Observable o, Object arg) {
        ArrayList<Groupe> g = gestionG.getGroupes();
        saveGroups();
        view.showGroupes(g);
        
    }
    
}

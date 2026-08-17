package model;

import java.io.Serializable;
import java.util.*;

public class GestionGroupes  extends Observable implements Serializable{
    private ArrayList<Groupe> groupes;
    
    public GestionGroupes(){
        groupes = new ArrayList<Groupe> ();
    }
    
    public void addGroupe(Groupe g){
        groupes.add(g);
    }
    
    public ArrayList<Groupe> getGroupes(){
        return new ArrayList<Groupe> (groupes);
    }
    
    public void deleteGroupe(Groupe g){
        Iterator<Groupe> it = groupes.iterator();
        Groupe test;
        while(it.hasNext()){
            test = it.next();
            if(test.equals(g)){
                it.remove();
                break;
            }
        }
//        this.setChanged();
//        this.notifyObservers();
        
    }
    
    public String toString(){
        return groupes + "";
    }
}

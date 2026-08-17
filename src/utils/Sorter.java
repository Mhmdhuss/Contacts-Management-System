package utils;

import model.Contact;
import java.util.Comparator;

public class Sorter {
    public static Comparator<Contact> byFirstName() {
        return Comparator.comparing(Contact::getPrenom);
    }

    public static Comparator<Contact> byLastName() {
        return Comparator.comparing(Contact::getNom);
    }

    public static Comparator<Contact> byCity() {
        return Comparator.comparing(Contact::getVille);
    }
}

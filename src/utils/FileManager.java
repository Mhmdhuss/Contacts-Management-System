package utils;

import java.io.*;

public class FileManager {
    public static void save(Object c, String file){
        try{
             File f = new File(file);
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream ois = new ObjectOutputStream(fos);
            
            ois.writeObject(c);
            ois.close();
        } catch(FileNotFoundException e){
            System.out.println("File not found");
        } catch(IOException e1){
            System.out.println("IOException found");
        } 
       
    }
    
    public static Object loadFromFile(String folder){
        Object o = null;
        try{
            File f = new File(folder);
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            
            o = ois.readObject();
            ois.close();
            
        }catch(FileNotFoundException e){
            System.out.println("File not found");
        } catch(ClassNotFoundException e){
            System.out.println("File not found");
        }
            catch(IOException e){
            System.out.println("IOException found");
        }
        return o;
    }
}

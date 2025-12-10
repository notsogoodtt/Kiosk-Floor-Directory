import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILENAME = "directory.dat";
    
    public static ArrayList<DirectoryEntry> loadData() {
        ArrayList<DirectoryEntry> data = new ArrayList<>();
        try {
            File f = new File(FILENAME);
            if (!f.exists()) return data;
            
            FileInputStream fis = new FileInputStream(FILENAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            data = (ArrayList<DirectoryEntry>) ois.readObject();
            ois.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
    
    public static void saveData(ArrayList<DirectoryEntry> data) {
        try {
            FileOutputStream fos = new FileOutputStream(FILENAME);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(data);
            oos.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
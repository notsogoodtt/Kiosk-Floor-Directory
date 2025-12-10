import java.util.ArrayList;
import java.util.stream.Collectors;

public class DirectoryManager {
    private ArrayList<DirectoryEntry> directory;
    
    public DirectoryManager() {
        this.directory = FileHandler.loadData();
    }
    
    public ArrayList<DirectoryEntry> getList() { return directory; }
    
    public void save() { FileHandler.saveData(directory); }
    
    public void addEntry(DirectoryEntry entry) { directory.add(entry); }
    
    public boolean deleteEntry(String id) {
        return directory.removeIf(e -> e.getId().equals(id));
    }
    
    public DirectoryEntry findEntry(String id) {
        for (DirectoryEntry e : directory) {
            if (e.getId().equals(id)) return e;
        }
        return null;
    }
    
    public String generateId() {
        int count = 1;
        while (findEntry(String.valueOf(count)) != null) {
            count++;
        }
        return String.valueOf(count);
    }
    
    public ArrayList<DirectoryEntry> search(String query, String category) {
        ArrayList<DirectoryEntry> results = new ArrayList<>();
        for (DirectoryEntry e : directory) {
            boolean matchesCategory = category.equals("All") || e.getCategory().equals(category);
            boolean matchesName = e.getName().toLowerCase().contains(query.toLowerCase());
            
            if (matchesCategory && matchesName) {
                results.add(e);
            }
        }
        return results;
    }
}
import java.io.Serializable;
import javax.swing.ImageIcon;

public abstract class DirectoryEntry implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String name;
    private int floor;
    private String unitNumber;
    private String description;
    private ImageIcon image;
    
    public DirectoryEntry(String id, String name, int floor, String unitNumber, String description) {
        this.id = id;
        this.name = name;
        this.floor = floor;
        this.unitNumber = unitNumber;
        this.description = description;
        this.image = null;
    }
    
    public abstract String getCategory();
    
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }
    
    public String getUnitNumber() { return unitNumber; }
    public void setUnitNumber(String unit) { this.unitNumber = unit; }
    
    public String getDescription() { return description; }
    public void setDescription(String desc) { this.description = desc; }
    
    public ImageIcon getImage() { return image; }
    public void setImage(ImageIcon img) { this.image = img; }
    
    @Override
    public String toString() {
        return String.format("%-20s [Floor %d - %s]", name, floor, unitNumber);
    }
}
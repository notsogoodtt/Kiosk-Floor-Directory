public class RetailEntry extends DirectoryEntry {
    private static final long serialVersionUID = 1L;
    
    public RetailEntry(String id, String name, int floor, String unitNumber, String description) {
        super(id, name, floor, unitNumber, description);
    }
    
    @Override
    public String getCategory() {
        return "Retail";
    }
}
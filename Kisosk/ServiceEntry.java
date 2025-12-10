public class ServiceEntry extends DirectoryEntry {
    private static final long serialVersionUID = 1L;
    
    public ServiceEntry(String id, String name, int floor, String unitNumber, String description) {
        super(id, name, floor, unitNumber, description);
    }
    
    @Override
    public String getCategory() {
        return "Service";
    }
}
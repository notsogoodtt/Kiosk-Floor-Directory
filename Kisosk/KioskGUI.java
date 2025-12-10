import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class KioskGUI extends JFrame {
    
    private DirectoryManager manager;
    private DefaultListModel<DirectoryEntry> listModel;
    private JList<DirectoryEntry> entryList;
    
    private JLabel detailsImageLabel;
    private JTextArea detailsArea;
    private JLabel titleLabel;
    
    private JLayeredPane mapLayer;
    private JLabel mapBackground;
    private int currentFloor = 1;
    
    private ArrayList<JButton> floor1Buttons = new ArrayList<>();
    private ArrayList<JButton> floor2Buttons = new ArrayList<>();
    
    private JPanel adminPanel;
    private boolean isAdminMode = false;
    
    private final Color THEME_COLOR = new Color(0, 51, 102); 
    private final Color BG_COLOR = new Color(245, 245, 250); 

    public KioskGUI() {
        manager = new DirectoryManager();
        
        setTitle("Mall Directory Kiosk");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createAdminPanel(), BorderLayout.SOUTH);
        
        refreshList("", "All"); 
        setVisible(true);
    }
    
    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(THEME_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel brand = new JLabel("MALL DIRECTORY");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 24));
        brand.setForeground(Color.WHITE);
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setOpaque(false);
        
        JTextField searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");
        
        searchBtn.addActionListener(e -> refreshList(searchField.getText(), "All"));
        
        searchPanel.add(new JLabel("Find: "));
        searchPanel.getComponent(0).setForeground(Color.WHITE);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        panel.add(brand, BorderLayout.WEST);
        panel.add(searchPanel, BorderLayout.EAST);
        return panel;
    }
    
    private JSplitPane createMainContent() {
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        titleLabel = new JLabel("Welcome!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(THEME_COLOR);
        
        detailsImageLabel = new JLabel();
        detailsImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        detailsImageLabel.setPreferredSize(new Dimension(300, 200));
        detailsImageLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        detailsImageLabel.setText("Select a store on the map to get details");
        
        detailsArea = new JTextArea(10, 20);
        detailsArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setBackground(BG_COLOR);
        
        JPanel infoPanel = new JPanel(new BorderLayout(5, 5));
        infoPanel.add(titleLabel, BorderLayout.NORTH);
        infoPanel.add(detailsImageLabel, BorderLayout.CENTER);
        infoPanel.add(new JScrollPane(detailsArea), BorderLayout.SOUTH);
        
        leftPanel.add(infoPanel, BorderLayout.NORTH);
        
        listModel = new DefaultListModel<>();
        entryList = new JList<>(listModel);
        entryList.addListSelectionListener(this::displaySelectedEntry);
        JScrollPane listScroll = new JScrollPane(entryList);
        listScroll.setBorder(BorderFactory.createTitledBorder("Directory Listing"));
        leftPanel.add(listScroll, BorderLayout.CENTER);

        mapLayer = new JLayeredPane();
        mapLayer.setPreferredSize(new Dimension(1000, 700));
        mapLayer.setLayout(null); 
        
        mapBackground = new JLabel();
        mapBackground.setBounds(0, 0, 1000, 600);
        mapLayer.add(mapBackground, Integer.valueOf(0));

        JButton btnL1 = new JButton("Level 1");
        btnL1.setBounds(20, 20, 100, 40);
        btnL1.setBackground(Color.WHITE);
        btnL1.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnL1.addActionListener(e -> switchFloor(1));
        
        JButton btnL2 = new JButton("Level 2");
        btnL2.setBounds(130, 20, 100, 40);
        btnL2.setBackground(Color.WHITE);
        btnL2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnL2.addActionListener(e -> switchFloor(2));
        
        mapLayer.add(btnL1, Integer.valueOf(2));
        mapLayer.add(btnL2, Integer.valueOf(2));

        //1st floor
        addMapButton("Nike", 97, 64, 254, 132, 1); 
        addMapButton("Adidas", 670, 64, 261, 132, 1);
        addMapButton("McDonalds", 97, 415, 253, 100, 1);
        addMapButton("Jollibee", 677, 415, 254, 100, 1);
        addMapButton("Rolex", 821, 196, 110, 220, 1);
        addMapButton("BDO", 98, 196, 112, 220,  1); 
        
        //2nd floor
        addMapButton("Cinema", 79, 432, 859, 103, 2);
        addMapButton("Food Court", 80, 69, 748, 90, 2);
        addMapButton("Food Court", 80, 157, 114, 276, 2);
        addMapButton("Arcade", 829, 68, 110, 365, 2);

        switchFloor(1);

        JScrollPane mapScroll = new JScrollPane(mapLayer);
        
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, mapScroll);
        split.setDividerLocation(350);
        return split;
    }

    private void addMapButton(String storeName, int x, int y, int w, int h, int floor) {
        JButton btn = new JButton();
        btn.setBounds(x, y, w, h);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false); 
        btn.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setToolTipText(storeName);
        
        btn.addActionListener(e -> findAndSelectStore(storeName));
        
        mapLayer.add(btn, Integer.valueOf(1)); 
        
        if (floor == 1) floor1Buttons.add(btn);
        else floor2Buttons.add(btn);
    }
    
    private void switchFloor(int floor) {
        currentFloor = floor;
        
        try {
            ImageIcon icon = new ImageIcon("images/mall_map_" + floor + ".png");
            mapBackground.setIcon(icon);
        } catch (Exception e) {
            mapBackground.setText("Image not found: images/mall_map_" + floor + ".png");
        }
        
        for (JButton btn : floor1Buttons) btn.setVisible(floor == 1);
        for (JButton btn : floor2Buttons) btn.setVisible(floor == 2);
        
        mapLayer.repaint();
    }

    private void findAndSelectStore(String name) {
        ArrayList<DirectoryEntry> results = manager.search(name, "All");
        if (!results.isEmpty()) {
            entryList.setSelectedValue(results.get(0), true);
        } else {
            JOptionPane.showMessageDialog(this, "Store '" + name + "' not found in database.");
        }
    }
    
    private JPanel createAdminPanel() {
        JPanel container = new JPanel(new BorderLayout());
        
        JButton loginBtn = new JButton("Admin Access");
        loginBtn.setBackground(Color.LIGHT_GRAY);
        loginBtn.addActionListener(e -> toggleAdminMode());
        
        adminPanel = new JPanel(new FlowLayout());
        adminPanel.setVisible(false);
        adminPanel.setBackground(new Color(255, 230, 230)); 
        
        JButton addRetail = new JButton("Add Retail");
        JButton addDining = new JButton("Add Dining");
        JButton addService = new JButton("Add Service");
        JButton addEnt = new JButton("Add Entertainment");
        JButton editBtn = new JButton("Edit/Photo");
        JButton delBtn = new JButton("Delete");
        JButton saveBtn = new JButton("Save Changes");
        
        addRetail.addActionListener(e -> addEntry("Retail"));
        addDining.addActionListener(e -> addEntry("Dining"));
        addService.addActionListener(e -> addEntry("Service"));
        addEnt.addActionListener(e -> addEntry("Entertainment"));
        editBtn.addActionListener(e -> editEntry());
        delBtn.addActionListener(e -> deleteEntry());
        saveBtn.addActionListener(e -> {
            manager.save();
            JOptionPane.showMessageDialog(this, "Directory Saved!");
        });
        
        adminPanel.add(addRetail);
        adminPanel.add(addDining);
        adminPanel.add(addService);
        adminPanel.add(addEnt);
        adminPanel.add(editBtn);
        adminPanel.add(delBtn);
        adminPanel.add(saveBtn);
        
        container.add(loginBtn, BorderLayout.WEST);
        container.add(adminPanel, BorderLayout.CENTER);
        return container;
    }
        
    private void refreshList(String query, String category) {
        listModel.clear();
        ArrayList<DirectoryEntry> results = manager.search(query, category);
        for (DirectoryEntry e : results) {
            listModel.addElement(e);
        }
    }
    
    private void displaySelectedEntry(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;
        DirectoryEntry selected = entryList.getSelectedValue();
        if (selected != null) {
            titleLabel.setText(selected.getName());
            String info = "Category: " + selected.getCategory() + "\n" +
                          "Location: Floor " + selected.getFloor() + ", Unit " + selected.getUnitNumber() + "\n\n" +
                          "Description:\n" + selected.getDescription();
            detailsArea.setText(info);
            
            if (selected.getImage() != null) {
                Image img = selected.getImage().getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
                detailsImageLabel.setIcon(new ImageIcon(img));
                detailsImageLabel.setText("");
            } else {
                detailsImageLabel.setIcon(null);
                detailsImageLabel.setText("No Image Available");
            }
        }
    }
    
    private void toggleAdminMode() {
        if (!isAdminMode) {
            String pass = JOptionPane.showInputDialog("Enter Admin Password:");
            if ("admin".equals(pass)) { 
                isAdminMode = true;
                adminPanel.setVisible(true);
            }
        } else {
            isAdminMode = false;
            adminPanel.setVisible(false);
        }
    }
    
    private void addEntry(String type) {
        JTextField nameField = new JTextField();
        JTextField floorField = new JTextField();
        JTextField unitField = new JTextField();
        JTextArea descField = new JTextArea(3, 20);
        Object[] message = { "Name:", nameField, "Floor:", floorField, "Unit:", unitField, "Desc:", new JScrollPane(descField) };
        
        if (JOptionPane.showConfirmDialog(this, message, "Add " + type, JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                String id = manager.generateId();
                DirectoryEntry entry;
                
                if (type.equals("Retail")) {entry = new RetailEntry(id, nameField.getText(), Integer.parseInt(floorField.getText()), unitField.getText(), descField.getText());}
                else if (type.equals("Dining")) {entry = new DiningEntry(id, nameField.getText(), Integer.parseInt(floorField.getText()), unitField.getText(), descField.getText());}
                else if (type.equals("Service")) {entry = new ServiceEntry(id, nameField.getText(), Integer.parseInt(floorField.getText()), unitField.getText(), descField.getText());}
                else {entry = new EntertainmentEntry(id, nameField.getText(), Integer.parseInt(floorField.getText()), unitField.getText(), descField.getText());}
                
                manager.addEntry(entry);
                refreshList("", "All");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Invalid Input!"); }
        }
    }
    
    private void editEntry() {
        DirectoryEntry selected = entryList.getSelectedValue();
        if (selected == null) return;
        String[] options = {"Update Details", "Set Photo", "Remove Photo"};
        int choice = JOptionPane.showOptionDialog(this, "Edit " + selected.getName(), "Edit", 0, 3, null, options, options[0]);
        if (choice == 0) { 
            String newDesc = JOptionPane.showInputDialog("Description:", selected.getDescription());
            if (newDesc != null) selected.setDescription(newDesc);
        } else if (choice == 1) { 
            JFileChooser fc = new JFileChooser("images"); 
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                selected.setImage(new ImageIcon(fc.getSelectedFile().getPath()));
            }
        } else if (choice == 2) selected.setImage(null);
        displaySelectedEntry(new ListSelectionEvent(entryList, 0, 0, false)); 
    }
    
    private void deleteEntry() {
        DirectoryEntry selected = entryList.getSelectedValue();
        if (selected != null) {
            manager.deleteEntry(selected.getId());
            refreshList("", "All");
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        SwingUtilities.invokeLater(KioskGUI::new);
    }
}
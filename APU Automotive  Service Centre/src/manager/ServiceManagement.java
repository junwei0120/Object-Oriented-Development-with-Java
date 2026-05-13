package manager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class ServiceManagement extends JFrame {
    
    private static final String SERVICES_FILE_PATH = "src/TextFiles/services.txt";
    private String loggedInEmail;
    
    private JTable serviceTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private int mouseX, mouseY;
    
    public ServiceManagement(String email) {
        this.loggedInEmail = email;
        setTitle("Service Management");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setUndecorated(true);
        
        initComponents();
        loadServiceData();
        enableDragging();
    }
    
    /**
    * Make the frame draggable by clicking and dragging anywhere on it
    */
   private void enableDragging() {
       // Add mouse listener to the main content pane
       addMouseListener(new java.awt.event.MouseAdapter() {
           public void mousePressed(java.awt.event.MouseEvent evt) {
               mouseX = evt.getX();
               mouseY = evt.getY();
           }
       });

       addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
           public void mouseDragged(java.awt.event.MouseEvent evt) {
               // Set new location based on mouse movement
               setLocation(evt.getXOnScreen() - mouseX, evt.getYOnScreen() - mouseY);
           }
       });
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Create a main panel for the top section (contains both top bar and search)
        JPanel topSectionPanel = new JPanel(new BorderLayout());
        topSectionPanel.setBackground(Color.LIGHT_GRAY);
        
        // Top Panel with Back Button, Title, and Add Service Button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.LIGHT_GRAY);
        topPanel.setPreferredSize(new Dimension(900, 50));
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        // Left: Back Button
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            ManagerMainPage managerMain = new ManagerMainPage(loggedInEmail);
            managerMain.setVisible(true);
            dispose();
        });
        
        // Center: Title Label
        JLabel titleLabel = new JLabel("Service Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Right: Add Service Button
        JButton addServiceButton = new JButton("Add Service");
        addServiceButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        addServiceButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addServiceButton.addActionListener(e -> showAddServiceDialog());
        
        // Add components to top panel
        topPanel.add(backButton, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);
        topPanel.add(addServiceButton, BorderLayout.EAST);
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.LIGHT_GRAY);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        searchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchButton.addActionListener(e -> searchServices(searchField.getText().trim()));
        JButton resetButton = new JButton("Reset");
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        resetButton.addActionListener(e -> {
            searchField.setText("");
            loadServiceData();
        });
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadServiceData());
        
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(resetButton);
        searchPanel.add(refreshButton);
        
        // Add both panels to the top section panel
        topSectionPanel.add(topPanel, BorderLayout.NORTH);
        topSectionPanel.add(searchPanel, BorderLayout.SOUTH);
        
        // Table
        String[] columns = {"Service ID", "Service Name", "Service Type", "Duration (mins)", "Price (RM)", "Status", "Actions"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 6;
            }
        };
        
        serviceTable = new JTable(tableModel);
        serviceTable.setRowHeight(60);
        serviceTable.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        serviceTable.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox()));
        
        // Set column widths
        serviceTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        serviceTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        serviceTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        serviceTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        serviceTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        serviceTable.getColumnModel().getColumn(5).setPreferredWidth(80);
        serviceTable.getColumnModel().getColumn(6).setPreferredWidth(150);
        serviceTable.getColumnModel().getColumn(6).setMinWidth(150);
        serviceTable.getColumnModel().getColumn(6).setMaxWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(serviceTable);
        
        // Add all panels
        add(topSectionPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void loadServiceData() {
        File file = new File(SERVICES_FILE_PATH);
        
        // Check if file exists
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, 
                "Services file not found at: " + SERVICES_FILE_PATH + "\nPlease ensure the file exists.",
                "File Not Found", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        List<Object[]> serviceList = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                // Skip header line
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                String[] data = line.split(",\\s*");
                if (data.length >= 6) {
                    Object[] rowData = {
                        data[0].trim(),  // Service ID
                        data[1].trim(),  // Service Name
                        data[2].trim(),  // Service Type
                        data[3].trim(),  // Duration
                        data[4].trim(),  // Price
                        data[5].trim(),  // Status
                        "Actions"
                    };
                    serviceList.add(rowData);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error reading services file!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
        
        tableModel.setRowCount(0);
        for (Object[] row : serviceList) {
            tableModel.addRow(row);
        }
        
        if (serviceList.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No services found in the file.\nPlease add services using the Add Service button.",
                "No Data", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void searchServices(String keyword) {
        if (keyword.isEmpty()) {
            loadServiceData();
            return;
        }
        
        File file = new File(SERVICES_FILE_PATH);
        List<Object[]> searchResults = new ArrayList<>();
        
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "Services file not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                String[] data = line.split(",\\s*");
                if (data.length >= 6) {
                    String serviceName = data[1].trim().toLowerCase();
                    String serviceType = data[2].trim().toLowerCase();
                    String serviceId = data[0].trim().toLowerCase();
                    String keywordLower = keyword.toLowerCase();
                    
                    if (serviceName.contains(keywordLower) || 
                        serviceType.contains(keywordLower) ||
                        serviceId.contains(keywordLower)) {
                        Object[] rowData = {
                            data[0].trim(), data[1].trim(), data[2].trim(),
                            data[3].trim(), data[4].trim(), data[5].trim(), "Actions"
                        };
                        searchResults.add(rowData);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        tableModel.setRowCount(0);
        for (Object[] row : searchResults) {
            tableModel.addRow(row);
        }
        
        if (searchResults.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No services found matching: " + keyword,
                "Search Result", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void showAddServiceDialog() {
        JDialog dialog = new JDialog(this, "Add New Service", true);
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField nameField = new JTextField();
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Major Service", "Normal Service"});
        JTextField durationField = new JTextField();
        JTextField priceField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
        
        formPanel.add(new JLabel("Service Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Service Type:"));
        formPanel.add(typeCombo);
        formPanel.add(new JLabel("Duration (minutes):"));
        formPanel.add(durationField);
        formPanel.add(new JLabel("Price (RM):"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusCombo);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");
        
        saveButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String type = (String) typeCombo.getSelectedItem();
            String duration = durationField.getText().trim();
            String price = priceField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();
            
            if (validateServiceForm(name, duration, price)) {
                addService(name, type, duration, price, status);
                loadServiceData();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Service added successfully!");
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editService(String serviceId) {
        String[] serviceData = getServiceData(serviceId);
        if (serviceData == null) return;
        
        JDialog dialog = new JDialog(this, "Edit Service", true);
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField nameField = new JTextField(serviceData[1]);
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Major Service", "Normal Service"});
        typeCombo.setSelectedItem(serviceData[2]);
        JTextField durationField = new JTextField(serviceData[3]);
        JTextField priceField = new JTextField(serviceData[4]);
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
        statusCombo.setSelectedItem(serviceData[5]);
        
        formPanel.add(new JLabel("Service Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Service Type:"));
        formPanel.add(typeCombo);
        formPanel.add(new JLabel("Duration (minutes):"));
        formPanel.add(durationField);
        formPanel.add(new JLabel("Price (RM):"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusCombo);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");
        
        saveButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String type = (String) typeCombo.getSelectedItem();
            String duration = durationField.getText().trim();
            String price = priceField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();
            
            if (validateServiceForm(name, duration, price)) {
                updateService(serviceId, name, type, duration, price, status);
                loadServiceData();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Service updated successfully!");
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void deleteService(String serviceId, String serviceName) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete service: " + serviceName + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            deleteServiceFromFile(serviceId);
            loadServiceData();
            JOptionPane.showMessageDialog(this, "Service deleted successfully!");
        }
    }
    
    private void addService(String name, String type, String duration, String price, String status) {
        String newId = generateNextServiceId();
        String serviceRecord = String.format("%s,%s,%s,%s,%s,%s",
            newId, name, type, duration, price, status);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SERVICES_FILE_PATH, true))) {
            writer.write(serviceRecord);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving service!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateService(String serviceId, String name, String type, String duration, String price, String status) {
        File file = new File(SERVICES_FILE_PATH);
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    lines.add(line);
                    continue;
                }
                
                if (line.trim().isEmpty()) {
                    lines.add(line);
                    continue;
                }
                
                String[] data = line.split(",\\s*");
                if (data.length >= 6 && data[0].trim().equals(serviceId)) {
                    data[1] = name;
                    data[2] = type;
                    data[3] = duration;
                    data[4] = price;
                    data[5] = status;
                    line = String.join(",", data);
                }
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void deleteServiceFromFile(String serviceId) {
        File file = new File(SERVICES_FILE_PATH);
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    lines.add(line);
                    continue;
                }
                
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length >= 1 && !data[0].trim().equals(serviceId)) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private String generateNextServiceId() {
        int maxNumber = 0;
        File file = new File(SERVICES_FILE_PATH);
        
        if (!file.exists()) return "S001";
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",\\s*");
                if (data.length > 0 && data[0].trim().matches("^S\\d+$")) {
                    int number = Integer.parseInt(data[0].trim().substring(1));
                    if (number > maxNumber) maxNumber = number;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return String.format("S%03d", maxNumber + 1);
    }
    
    private String[] getServiceData(String serviceId) {
        File file = new File(SERVICES_FILE_PATH);
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",\\s*");
                if (data.length >= 6 && data[0].trim().equals(serviceId)) {
                    return data;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private boolean validateServiceForm(String name, String duration, String price) {
        if (name.isEmpty() || duration.isEmpty() || price.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return false;
        }
        
        try {
            int dur = Integer.parseInt(duration);
            if (dur <= 0) {
                JOptionPane.showMessageDialog(this, "Duration must be a positive number!");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Duration must be a valid number!");
            return false;
        }
        
        try {
            double p = Double.parseDouble(price);
            if (p <= 0) {
                JOptionPane.showMessageDialog(this, "Price must be a positive number!");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be a valid number!");
            return false;
        }
        
        return true;
    }
    
    // Button Renderer for Actions column - Only Edit and Delete
    class ButtonRenderer extends JPanel implements javax.swing.table.TableCellRenderer {
        private JButton editButton;
        private JButton deleteButton;
        
        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
            setBackground(Color.WHITE);
            
            editButton = new JButton("Edit");
            editButton.setPreferredSize(new Dimension(80, 25));
            editButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            deleteButton = new JButton("Delete");
            deleteButton.setPreferredSize(new Dimension(80, 25));
            deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            add(editButton);
            add(deleteButton);
        }
        
        @Override
        public java.awt.Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }
    
    // Button Editor for Actions column - Only Edit and Delete
    class ButtonEditor extends AbstractCellEditor implements javax.swing.table.TableCellEditor {
        private JPanel panel;
        private JButton editButton;
        private JButton deleteButton;
        private JTable currentTable;
        
        public ButtonEditor(JCheckBox checkBox) {
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            panel.setBackground(Color.WHITE);
            
            editButton = new JButton("Edit");
            editButton.setPreferredSize(new Dimension(80, 25));
            editButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            deleteButton = new JButton("Delete");
            deleteButton.setPreferredSize(new Dimension(80, 25));
            deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            editButton.addActionListener(e -> {
                int row = currentTable.getSelectedRow();
                if (row >= 0) {
                    String serviceId = (String) currentTable.getValueAt(row, 0);
                    editService(serviceId);
                }
                fireEditingStopped();
            });
            
            deleteButton.addActionListener(e -> {
                int row = currentTable.getSelectedRow();
                if (row >= 0) {
                    String serviceId = (String) currentTable.getValueAt(row, 0);
                    String serviceName = (String) currentTable.getValueAt(row, 1);
                    deleteService(serviceId, serviceName);
                }
                fireEditingStopped();
            });
            
            panel.add(editButton);
            panel.add(deleteButton);
        }
        
        @Override
        public java.awt.Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            currentTable = table;
            currentTable.setRowSelectionInterval(row, row);
            return panel;
        }
        
        @Override
        public Object getCellEditorValue() {
            return "Actions";
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ServiceManagement("admin@example.com").setVisible(true));
    }
}
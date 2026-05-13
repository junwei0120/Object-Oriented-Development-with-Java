package manager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class UserManagement extends JFrame {
    
    private JTabbedPane tabbedPane;
    private static final String USERS_FILE_PATH = "src/TextFiles/users.txt";
    private String loggedInEmail;
    
    // Table models
    private DefaultTableModel managerTableModel;
    private DefaultTableModel technicianTableModel;
    private DefaultTableModel counterTableModel;
    
    // Tables
    private JTable managerTable;
    private JTable technicianTable;
    private JTable counterTable;
    
    private int mouseX, mouseY;
    
    public UserManagement(String email) {
        this.loggedInEmail = email;
        setTitle("User Management");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setUndecorated(true);
        
        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create tabs
        tabbedPane.addTab("Manager Management", createManagerPanel());
        tabbedPane.addTab("Technician Management", createTechnicianPanel());
        tabbedPane.addTab("Counter Management", createCounterPanel());
        
        // Add top panel with back button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.LIGHT_GRAY);
        
        JButton backButton = new JButton("Back");
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            ManagerMainPage managerPage = new ManagerMainPage(loggedInEmail);
            managerPage.setVisible(true);
            dispose();
        });
        
        JLabel titleLabel = new JLabel("User Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        topPanel.add(backButton);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(titleLabel);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // Load data
        loadUserData();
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
    
    
    
    private JPanel createManagerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"ID", "Full Name", "Username", "Email", "Phone", "Status", "Created Date", "Actions"};
        managerTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7;
            }
        };
        
        managerTable = new JTable(managerTableModel);
        managerTable.setRowHeight(75);
        
        // Set custom renderer and editor for Actions column
        managerTable.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        managerTable.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox(), managerTable, "MANAGER"));
        
        // Set column widths
        managerTable.getColumnModel().getColumn(7).setPreferredWidth(150);
        managerTable.getColumnModel().getColumn(7).setMinWidth(150);
        managerTable.getColumnModel().getColumn(7).setMaxWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(managerTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("Add Manager");
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> showAddUserDialog("MANAGER"));
        buttonPanel.add(addButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadUsersByRole("MANAGER"));
        buttonPanel.add(refreshButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createTechnicianPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"ID", "Full Name", "Username", "Email", "Phone", "Status", "Created Date", "Actions"};
        technicianTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7;
            }
        };
        
        technicianTable = new JTable(technicianTableModel);
        technicianTable.setRowHeight(75);
        technicianTable.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        technicianTable.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox(), technicianTable, "TECHNICIAN"));
        
        technicianTable.getColumnModel().getColumn(7).setPreferredWidth(150);
        technicianTable.getColumnModel().getColumn(7).setMinWidth(150);
        technicianTable.getColumnModel().getColumn(7).setMaxWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(technicianTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("Add Technician");
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> showAddUserDialog("TECHNICIAN"));
        buttonPanel.add(addButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadUsersByRole("TECHNICIAN"));
        buttonPanel.add(refreshButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createCounterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"ID", "Full Name", "Username", "Email", "Phone", "Status", "Created Date", "Actions"};
        counterTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7;
            }
        };
        
        counterTable = new JTable(counterTableModel);
        counterTable.setRowHeight(75);
        counterTable.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        counterTable.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox(), counterTable, "COUNTER"));
        
        counterTable.getColumnModel().getColumn(7).setPreferredWidth(150);
        counterTable.getColumnModel().getColumn(7).setMinWidth(150);
        counterTable.getColumnModel().getColumn(7).setMaxWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(counterTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("Add Counter");
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.addActionListener(e -> showAddUserDialog("COUNTER"));
        buttonPanel.add(addButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.addActionListener(e -> loadUsersByRole("COUNTER"));
        buttonPanel.add(refreshButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void loadUserData() {
        loadUsersByRole("MANAGER");
        loadUsersByRole("TECHNICIAN");
        loadUsersByRole("COUNTER");
    }
    
    private void loadUsersByRole(String role) {
        File file = new File(USERS_FILE_PATH);
        List<Object[]> userList = new ArrayList<>();
        
        if (!file.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length >= 9) {
                    String userRole = data[7].trim();
                    if (userRole.equalsIgnoreCase(role)) {
                        Object[] rowData = {
                            data[0].trim(),  // ID
                            data[1].trim(),  // Full Name
                            data[2].trim(),  // Username
                            data[3].trim(),  // Email
                            data[5].trim(),  // Phone
                            data[6].trim(),  // Status
                            data[8].trim(),  // Created Date
                            "Actions"
                        };
                        userList.add(rowData);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        DefaultTableModel model = getTableModelForRole(role);
        model.setRowCount(0);
        for (Object[] row : userList) {
            model.addRow(row);
        }
    }
    
    private DefaultTableModel getTableModelForRole(String role) {
        switch (role) {
            case "MANAGER": return managerTableModel;
            case "TECHNICIAN": return technicianTableModel;
            case "COUNTER": return counterTableModel;
            default: return null;
        }
    }
    
    private void showAddUserDialog(String role) {
        JDialog dialog = new JDialog(this, "Add " + role, true);
        dialog.setSize(400, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField fullNameField = new JTextField();
        JTextField usernameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField phoneField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
        
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(fullNameField);
        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(passwordField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusCombo);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton saveButton = new JButton("Save");
        saveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        saveButton.addActionListener(e -> {
            String fullName = fullNameField.getText().trim();
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String phone = phoneField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();
            
            if (validateForm(fullName, username, email, password, phone)) {
                if (!isEmailExists(email)) {
                    addUser(fullName.toUpperCase(), username, email, password, phone, status, role);
                    loadUsersByRole(role);
                    dialog.dispose();
                    JOptionPane.showMessageDialog(this, "User added successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Email already exists!");
                }
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editUser(String email, String role) {
        String[] userData = getUserData(email);
        if (userData == null) return;
        
        JDialog dialog = new JDialog(this, "Edit User", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField fullNameField = new JTextField(userData[1]);
        JTextField usernameField = new JTextField(userData[2]);
        JTextField phoneField = new JTextField(userData[5]);
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
        statusCombo.setSelectedItem(userData[6]);
        
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(fullNameField);
        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusCombo);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton saveButton = new JButton("Save");
        saveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        saveButton.addActionListener(e -> {
            String fullName = fullNameField.getText().trim();
            String username = usernameField.getText().trim();
            String phone = phoneField.getText().trim();
            String status = (String) statusCombo.getSelectedItem();
            
            if (fullName.isEmpty() || username.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill all fields!");
                return;
            }
            
            updateUser(email, fullName.toUpperCase(), username, phone, status);
            loadUsersByRole(role);
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "User updated successfully!");
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void deleteUser(String email, String role, String fullName) {
        if (email.equals(loggedInEmail)) {
            JOptionPane.showMessageDialog(this, "You cannot delete your own account!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete " + fullName + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            deleteUserFromFile(email);
            loadUsersByRole(role);
            JOptionPane.showMessageDialog(this, "User deleted successfully!");
        }
    }
    
    private void addUser(String fullName, String username, String email, String password, String phone, String status, String role) {
        String newId = generateNextId();
        String createdDate = java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        
        String userRecord = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s",
            newId, fullName, username, email, password, phone, status, role, createdDate);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE_PATH, true))) {
            writer.write(userRecord);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void updateUser(String email, String fullName, String username, String phone, String status) {
        File file = new File(USERS_FILE_PATH);
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            String header = reader.readLine();
            lines.add(header);
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    lines.add(line);
                    continue;
                }
                
                String[] data = line.split(",\\s*");
                if (data.length >= 9 && data[3].trim().equalsIgnoreCase(email)) {
                    data[1] = fullName;
                    data[2] = username;
                    data[5] = phone;
                    data[6] = status;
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
    
    private void deleteUserFromFile(String email) {
        File file = new File(USERS_FILE_PATH);
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            String header = reader.readLine();
            lines.add(header);
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length >= 4 && !data[3].trim().equalsIgnoreCase(email)) {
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
    
    private String generateNextId() {
        int maxNumber = 0;
        File file = new File(USERS_FILE_PATH);
        
        if (!file.exists()) return "U01";
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine();
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",\\s*");
                if (data.length > 0 && data[0].trim().matches("^U\\d+$")) {
                    int number = Integer.parseInt(data[0].trim().substring(1));
                    if (number > maxNumber) maxNumber = number;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return String.format("U%02d", maxNumber + 1);
    }
    
    private String[] getUserData(String email) {
        File file = new File(USERS_FILE_PATH);
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine();
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",\\s*");
                if (data.length >= 9 && data[3].trim().equalsIgnoreCase(email)) {
                    return data;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private boolean isEmailExists(String email) {
        File file = new File(USERS_FILE_PATH);
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine();
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",\\s*");
                if (data.length >= 4 && data[3].trim().equalsIgnoreCase(email)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private boolean validateForm(String fullName, String username, String email, String password, String phone) {
        if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return false;
        }
        if (!fullName.matches("^[A-Za-z\\s]{2,50}$")) {
            JOptionPane.showMessageDialog(this, "Invalid full name!");
            return false;
        }
        if (!username.matches("^[A-Za-z0-9_]{3,20}$")) {
            JOptionPane.showMessageDialog(this, "Invalid username!");
            return false;
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Invalid email!");
            return false;
        }
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters!");
            return false;
        }
        if (!phone.matches("^\\d{10,11}$")) {
            JOptionPane.showMessageDialog(this, "Invalid phone number!");
            return false;
        }
        return true;
    }
    
    // Button Renderer for Actions column
    class ButtonRenderer extends JPanel implements javax.swing.table.TableCellRenderer {
        private JButton editButton;
        private JButton deleteButton;
        
        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
            setBackground(Color.WHITE);
            
            editButton = new JButton("Edit");
            editButton.setBackground(new Color(52, 152, 219));
            editButton.setForeground(Color.WHITE);
            editButton.setFocusPainted(false);
            editButton.setPreferredSize(new Dimension(80, 25));
            editButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            deleteButton = new JButton("Delete");
            deleteButton.setBackground(new Color(231, 76, 60));
            deleteButton.setForeground(Color.WHITE);
            deleteButton.setFocusPainted(false);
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
    
    // Button Editor for Actions column
    class ButtonEditor extends AbstractCellEditor implements javax.swing.table.TableCellEditor {
        private JPanel panel;
        private JButton editButton;
        private JButton deleteButton;
        private int currentRow;
        private JTable currentTable;
        private String currentRole;
        
        public ButtonEditor(JCheckBox checkBox, JTable table, String role) {
            this.currentTable = table;
            this.currentRole = role;
            
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            panel.setBackground(Color.WHITE);
            
            editButton = new JButton("Edit");
            editButton.setBackground(new Color(52, 152, 219));
            editButton.setForeground(Color.WHITE);
            editButton.setFocusPainted(false);
            editButton.setPreferredSize(new Dimension(80, 25));
            editButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            deleteButton = new JButton("Delete");
            deleteButton.setBackground(new Color(231, 76, 60));
            deleteButton.setForeground(Color.WHITE);
            deleteButton.setFocusPainted(false);
            deleteButton.setPreferredSize(new Dimension(80, 25));
            deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            editButton.addActionListener(e -> {
                int row = currentTable.getSelectedRow();
                if (row >= 0) {
                    String email = (String) currentTable.getValueAt(row, 3);
                    editUser(email, currentRole);
                }
                fireEditingStopped();
            });
            
            deleteButton.addActionListener(e -> {
                int row = currentTable.getSelectedRow();
                if (row >= 0) {
                    String email = (String) currentTable.getValueAt(row, 3);
                    String fullName = (String) currentTable.getValueAt(row, 1);
                    deleteUser(email, currentRole, fullName);
                }
                fireEditingStopped();
            });
            
            panel.add(editButton);
            panel.add(deleteButton);
        }
        
        @Override
        public java.awt.Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            currentRow = row;
            currentTable.setRowSelectionInterval(row, row);
            return panel;
        }
        
        @Override
        public Object getCellEditorValue() {
            return "Actions";
        }
    }
}
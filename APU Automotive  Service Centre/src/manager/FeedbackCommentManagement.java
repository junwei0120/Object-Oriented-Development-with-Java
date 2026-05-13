/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package manager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;

// Abstract class for data management
abstract class DataManager {
    protected String filePath;
    
    public DataManager(String filePath) {
        this.filePath = filePath;
    }
    
    public abstract List<String[]> loadData();
    public abstract String[] getHeaders();
}

// Concrete class for Feedback management
class FeedbackManager extends DataManager {
    
    public FeedbackManager(String filePath) {
        super(filePath);
    }
    
    @Override
    public List<String[]> loadData() {
        List<String[]> feedbackList = new ArrayList<>();
        File file = new File(filePath);
        
        if (!file.exists()) return feedbackList;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length >= 4) {
                    feedbackList.add(data);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return feedbackList;
    }
    
    @Override
    public String[] getHeaders() {
        return new String[]{"Appointment ID", "User ID", "Feedback", "Date"};
    }
}

// Concrete class for Comment management
class CommentManager extends DataManager {
    
    public CommentManager(String filePath) {
        super(filePath);
    }
    
    @Override
    public List<String[]> loadData() {
        List<String[]> commentList = new ArrayList<>();
        File file = new File(filePath);
        
        if (!file.exists()) return commentList;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length >= 6) {
                    commentList.add(data);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return commentList;
    }
    
    @Override
    public String[] getHeaders() {
        return new String[]{"Feedback ID", "Appointment ID", "Role Type", "User ID","Rating", "Comment"};
    }
}

// Abstract panel for displaying data
abstract class DataDisplayPanel extends JPanel {
    protected JTable dataTable;
    protected DefaultTableModel tableModel;
    protected TableRowSorter<DefaultTableModel> rowSorter;
    protected DataManager dataManager;
    protected JTextField searchField;
    
    public DataDisplayPanel(DataManager manager) {
        this.dataManager = manager;
        setLayout(new BorderLayout());
        initializeTable();
        initializeSearchPanel();
        loadData();
    }
    
    protected void initializeTable() {
        String[] headers = dataManager.getHeaders();
        tableModel = new DefaultTableModel(headers, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        dataTable = new JTable(tableModel);
        dataTable.setRowHeight(30);
        
        // Add sorting capability
        rowSorter = new TableRowSorter<>(tableModel);
        dataTable.setRowSorter(rowSorter);
        
        JScrollPane scrollPane = new JScrollPane(dataTable);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    protected void initializeSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel searchLabel = new JLabel("Search: ");
        searchField = new JTextField();
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                search();
            }
        });
        
        JButton clearButton = new JButton("Clear");
        clearButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        clearButton.addActionListener(e -> {
            searchField.setText("");
            search();
        });
        
        JPanel searchInputPanel = new JPanel(new BorderLayout());
        searchInputPanel.add(searchLabel, BorderLayout.WEST);
        searchInputPanel.add(searchField, BorderLayout.CENTER);
        
        searchPanel.add(searchInputPanel, BorderLayout.CENTER);
        searchPanel.add(clearButton, BorderLayout.EAST);
        
        add(searchPanel, BorderLayout.NORTH);
    }
    
    protected void search() {
        String searchText = searchField.getText().trim();
        if (searchText.isEmpty()) {
            rowSorter.setRowFilter(null);
        } else {
            rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText));
        }
    }
    
    protected void loadData() {
        tableModel.setRowCount(0);
        List<String[]> data = dataManager.loadData();
        for (String[] row : data) {
            tableModel.addRow(row);
        }
    }
}

// Concrete panel for Feedback display
class FeedbackPanel extends DataDisplayPanel {
    
    public FeedbackPanel(DataManager manager) {
        super(manager);
    }
}

// Concrete panel for Comment display
class CommentPanel extends DataDisplayPanel {
    
    public CommentPanel(DataManager manager) {
        super(manager);
    }
}

// Main Feedback and Comment Management Window
public class FeedbackCommentManagement extends javax.swing.JFrame {
    
    private String userEmail;
    private JTabbedPane tabbedPane;
    private FeedbackManager feedbackManager;
    private CommentManager commentManager;
    private int mouseX, mouseY;
    
    public FeedbackCommentManagement(String email) {
        this.userEmail = email;
        initComponents();
        setupFeedbackCommentSystem();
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
    
    private void setupFeedbackCommentSystem() {
        // Initialize file paths
        String feedbackFilePath = "src/TextFiles/appointment_feedback.txt";
        String commentFilePath = "src/TextFiles/customer_comment.txt";
        
        // Create data managers
        feedbackManager = new FeedbackManager(feedbackFilePath);
        commentManager = new CommentManager(commentFilePath);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create feedback tab
        FeedbackPanel feedbackPanel = new FeedbackPanel(feedbackManager);
        tabbedPane.addTab("Feedback", feedbackPanel);
        
        // Create comment tab
        CommentPanel commentPanel = new CommentPanel(commentManager);
        tabbedPane.addTab("Comments", commentPanel);
        
        // Add tabbed pane to the center of the frame
        getContentPane().add(tabbedPane, java.awt.BorderLayout.CENTER);
        
        // Refresh the layout
        revalidate();
        repaint();
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Feedback & Comment Management");
        setUndecorated(true);
        getContentPane().setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Feedback & Comment Management");
        jPanel1.add(jLabel1);

        backButton.setText("Back");
        backButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        jPanel1.add(backButton);

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        pack();
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }// </editor-fold>

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {
        // Go back to ManagerMainPage
        ManagerMainPage managerPage = new ManagerMainPage(userEmail);
        managerPage.setVisible(true);
        this.dispose();
    }

    // Variables declaration
    private javax.swing.JButton backButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration
    
}
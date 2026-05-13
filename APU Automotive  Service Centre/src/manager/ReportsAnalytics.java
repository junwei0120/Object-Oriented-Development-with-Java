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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// ==================== ENCAPSULATION - Data Models ====================
class Payment {
    private String paymentId;
    private String appointmentId;
    private String userId;
    private String status;
    private double amount;
    private String date;
    
    
    public Payment(String paymentId, String appointmentId, String userId, String status, double amount, String date) {
        this.paymentId = paymentId;
        this.appointmentId = appointmentId;
        this.userId = userId;
        this.status = status;
        this.amount = amount;
        this.date = date;
        
    }
    
    public String getPaymentId() { return paymentId; }
    public String getAppointmentId() { return appointmentId; }
    public String getUserId() { return userId; }
    public String getStatus() { return status; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
}

class FeedbackData {
    private String appointmentId;
    private String userId;
    private String feedback;
    private String date;
    
    public FeedbackData(String appointmentId, String userId, String feedback, String date) {
        this.appointmentId = appointmentId;
        this.userId = userId;
        this.feedback = feedback;
        this.date = date;
    }
    
    public String getAppointmentId() { return appointmentId; }
    public String getUserId() { return userId; }
    public String getFeedback() { return feedback; }
    public String getDate() { return date; }
}

class CommentData {
    private String feedbackId;
    private String appointmentId;
    private String roleType;
    private String userId;
    private String staffId;
    private int rating;
    private String comment;
    
    public CommentData(String feedbackId, String appointmentId, String roleType, String userId, String staffId, int rating, String comment) {
        this.feedbackId = feedbackId;
        this.appointmentId = appointmentId;
        this.roleType = roleType;
        this.userId = userId;
        this.staffId = staffId;
        this.rating = rating;
        this.comment = comment;
    }
    
    public String getFeedbackId() { return feedbackId; }
    public String getAppointmentId() { return appointmentId; }
    public String getRoleType() { return roleType; }
    public String getUserId() { return userId; }
    public String getStaffId() { return staffId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
}

// ==================== ABSTRACTION - Abstract Report Class ====================
abstract class Report {
    protected String title;
    protected List<String[]> data;
    
    public Report(String title) {
        this.title = title;
        this.data = new ArrayList<>();
    }
    
    public abstract void generateReport(List<Payment> payments, List<FeedbackData> feedbacks, List<CommentData> comments);
    public abstract String[][] getTableData();
    public abstract String[] getColumnNames();
    
    public String getTitle() {
        return title;
    }
    
    public String exportToCSV() {
        StringBuilder sb = new StringBuilder();
        // Add headers
        sb.append(String.join(",", getColumnNames())).append("\n");
        // Add data
        for (String[] row : data) {
            sb.append(String.join(",", row)).append("\n");
        }
        return sb.toString();
    }
}

// ==================== INHERITANCE & POLYMORPHISM - Revenue Report ====================
class RevenueReport extends Report {
    private double totalRevenue;
    private double completedRevenue;
    private double pendingRevenue;
    private int completedCount;
    private int pendingCount;
    
    public RevenueReport() {
        super("Revenue Report");
    }
    
    @Override
    public void generateReport(List<Payment> payments, List<FeedbackData> feedbacks, List<CommentData> comments) {
        totalRevenue = 0;
        completedRevenue = 0;
        pendingRevenue = 0;
        completedCount = 0;
        pendingCount = 0;
        
        for (Payment p : payments) {
            totalRevenue += p.getAmount();
            if (p.getStatus().equalsIgnoreCase("Completed")) {
                completedRevenue += p.getAmount();
                completedCount++;
            } else if (p.getStatus().equalsIgnoreCase("Pending")) {
                pendingRevenue += p.getAmount();
                pendingCount++;
            }
        }
        
        data.clear();
        data.add(new String[]{"Total Revenue", String.format("%.2f", totalRevenue)});
        data.add(new String[]{"Completed Revenue", String.format("%.2f", completedRevenue)});
        data.add(new String[]{"Pending Revenue", String.format("%.2f", pendingRevenue)});
        data.add(new String[]{"Completion Rate", String.format("%.1f", getCompletionRate()) + "%"});
        data.add(new String[]{"Total Transactions", String.valueOf(payments.size())});
        data.add(new String[]{"Completed Transactions", String.valueOf(completedCount)});
        data.add(new String[]{"Pending Transactions", String.valueOf(pendingCount)});
    }
    
    private double getCompletionRate() {
        int total = completedCount + pendingCount;
        return total == 0 ? 0 : (completedCount * 100.0 / total);
    }
    
    @Override
    public String[] getColumnNames() {
        return new String[]{"Metric", "Value (RM)"};
    }
    
    @Override
    public String[][] getTableData() {
        return data.toArray(new String[0][]);
    }
}

// ==================== Payment Status Report ====================
class PaymentStatusReport extends Report {
    private List<Payment> paymentList;
    
    public PaymentStatusReport() {
        super("Payment Status Report");
    }
    
    @Override
    public void generateReport(List<Payment> payments, List<FeedbackData> feedbacks, List<CommentData> comments) {
        this.paymentList = payments;
        data.clear();
        for (Payment p : payments) {
            data.add(new String[]{p.getPaymentId(), p.getAppointmentId(), p.getUserId(), 
                                  p.getStatus(), String.format("%.2f", p.getAmount()), p.getDate()});
        }
    }
    
    @Override
    public String[] getColumnNames() {
        return new String[]{"Payment ID", "Appointment ID", "User ID", "Status", "Amount (RM)", "Date"};
    }
    
    @Override
    public String[][] getTableData() {
        return data.toArray(new String[0][]);
    }
    
    public int getCompletedCount() {
        return (int) paymentList.stream().filter(p -> p.getStatus().equalsIgnoreCase("Completed")).count();
    }
    
    public int getPendingCount() {
        return (int) paymentList.stream().filter(p -> p.getStatus().equalsIgnoreCase("Pending")).count();
    }
}

// ==================== Customer Analytics Report ====================
class CustomerAnalyticsReport extends Report {
    private int uniqueCustomers;
    private int totalAppointments;
    private int totalFeedbacks;
    private Map<String, Integer> userActivity;
    
    public CustomerAnalyticsReport() {
        super("Customer Analytics Report");
        userActivity = new HashMap<>();
    }
    
    @Override
    public void generateReport(List<Payment> payments, List<FeedbackData> feedbacks, List<CommentData> comments) {
        Set<String> uniqueUsers = new HashSet<>();
        userActivity.clear();
        
        for (Payment p : payments) {
            uniqueUsers.add(p.getUserId());
            userActivity.put(p.getUserId(), userActivity.getOrDefault(p.getUserId(), 0) + 1);
        }
        
        for (FeedbackData f : feedbacks) {
            uniqueUsers.add(f.getUserId());
        }
        
        uniqueCustomers = uniqueUsers.size();
        totalAppointments = payments.size();
        totalFeedbacks = feedbacks.size();
        
        data.clear();
        data.add(new String[]{"Total Unique Customers", String.valueOf(uniqueCustomers)});
        data.add(new String[]{"Total Appointments", String.valueOf(totalAppointments)});
        data.add(new String[]{"Total Feedbacks", String.valueOf(totalFeedbacks)});
        data.add(new String[]{"Average Appointments per Customer", String.format("%.2f", totalAppointments * 1.0 / uniqueCustomers)});
        data.add(new String[]{"Most Active Customer", getMostActiveCustomer()});
    }
    
    private String getMostActiveCustomer() {
        return userActivity.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(entry -> entry.getKey() + " (" + entry.getValue() + " appointments)")
            .orElse("N/A");
    }
    
    @Override
    public String[] getColumnNames() {
        return new String[]{"Metric", "Value"};
    }
    
    @Override
    public String[][] getTableData() {
        return data.toArray(new String[0][]);
    }
}

// ==================== Revenue by Customer Report ====================
class RevenueByCustomerReport extends Report {
    private List<Object[]> customerData;
    
    public RevenueByCustomerReport() {
        super("Revenue by Customer");
        customerData = new ArrayList<>();
    }
    
    @Override
    public void generateReport(List<Payment> payments, List<FeedbackData> feedbacks, List<CommentData> comments) {
        Map<String, Double> userRevenue = new HashMap<>();
        Map<String, Integer> userTransactions = new HashMap<>();
        
        for (Payment p : payments) {
            if (p.getStatus().equalsIgnoreCase("Completed")) {
                userRevenue.put(p.getUserId(), userRevenue.getOrDefault(p.getUserId(), 0.0) + p.getAmount());
                userTransactions.put(p.getUserId(), userTransactions.getOrDefault(p.getUserId(), 0) + 1);
            }
        }
        
        // Sort by revenue
        List<Map.Entry<String, Double>> sortedList = new ArrayList<>(userRevenue.entrySet());
        sortedList.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        
        customerData.clear();
        int rank = 1;
        for (Map.Entry<String, Double> entry : sortedList) {
            customerData.add(new Object[]{rank++, entry.getKey(), entry.getValue(), userTransactions.get(entry.getKey())});
        }
        
        data.clear();
        for (Object[] row : customerData) {
            data.add(new String[]{String.valueOf(row[0]), String.valueOf(row[1]), 
                                  String.format("%.2f", row[2]), String.valueOf(row[3])});
        }
    }
    
    @Override
    public String[] getColumnNames() {
        return new String[]{"Rank", "User ID", "Total Spent (RM)", "Transactions"};
    }
    
    @Override
    public String[][] getTableData() {
        return data.toArray(new String[0][]);
    }
    
    public double getTotalRevenue() {
        double total = 0;
        for (Object[] row : customerData) {
            total += (double) row[2];
        }
        return total;
    }
    
    public int getTotalCustomers() {
        return customerData.size();
    }
}

// ==================== Report Manager ====================
class ReportManager {
    private List<Payment> payments;
    private List<FeedbackData> feedbacks;
    private List<CommentData> comments;
    private List<Report> reports;
    
    public ReportManager() {
        this.payments = new ArrayList<>();
        this.feedbacks = new ArrayList<>();
        this.comments = new ArrayList<>();
        this.reports = new ArrayList<>();
        loadData();
        initializeReports();
    }
    
    private void loadData() {
        loadPayments();
        loadFeedbacks();
        loadComments();
    }
    
    private void loadPayments() {
        File file = new File("src/TextFiles/payments.txt");
        if (!file.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length >= 6) {
                    payments.add(new Payment(
                        data[0].trim(), data[1].trim(), data[2].trim(),
                        data[3].trim(), Double.parseDouble(data[4].trim()), data[5].trim()
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void loadFeedbacks() {
        File file = new File("src/TextFiles/appointment_feedback.txt");
        if (!file.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length >= 4) {
                    feedbacks.add(new FeedbackData(data[0].trim(), data[1].trim(), data[2].trim(), data[3].trim()));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void loadComments() {
        File file = new File("src/TextFiles/customer_comment.txt");
        if (!file.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length >= 7) {
                    comments.add(new CommentData(
                        data[0].trim(), data[1].trim(), data[2].trim(),
                        data[3].trim(), data[4].trim(), Integer.parseInt(data[5].trim()), data[6].trim()
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void initializeReports() {
        reports.add(new RevenueReport());
        reports.add(new PaymentStatusReport());
        reports.add(new CustomerAnalyticsReport());
        reports.add(new RevenueByCustomerReport());
    }
    
    public void generateAllReports() {
        for (Report report : reports) {
            report.generateReport(payments, feedbacks, comments);
        }
    }
    
    public List<Report> getReports() {
        generateAllReports();
        return reports;
    }
    
    public List<Payment> getPayments() { return payments; }
    public List<FeedbackData> getFeedbacks() { return feedbacks; }
    public List<CommentData> getComments() { return comments; }
}

// ==================== MAIN UI FRAME (With Title in Middle) ====================
public class ReportsAnalytics extends JFrame {
    
    private String userEmail;
    private ReportManager reportManager;
    private JTabbedPane tabbedPane;
    private JPanel topPanel;
    private int mouseX, mouseY;
    
    public ReportsAnalytics(String email) {
        this.userEmail = email;
        this.reportManager = new ReportManager();
        
        setTitle("Reports & Analytics");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setUndecorated(true);  // Remove window decorations for custom draggable title bar

        
        // Create main layout
        setLayout(new BorderLayout());
        
        // Create top panel with BorderLayout to center the title
        topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Left side - Back button
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> backButtonActionPerformed());
        leftPanel.add(backButton);
        
        // Center - Title
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel titleLabel = new JLabel("Reports Analytics");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        centerPanel.add(titleLabel);
        
        // Right side - Export All button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton exportAllButton = new JButton("Export All Reports");
        exportAllButton.addActionListener(e -> exportAllReports());
        rightPanel.add(exportAllButton);
        
        // Add panels to topPanel
        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(centerPanel, BorderLayout.CENTER);
        topPanel.add(rightPanel, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Setup report tabs
        setupReportsTabs();
        enableDragging();
    }
    
    /**
     * Make the frame draggable by clicking and dragging anywhere on the top panel
     */
    private void enableDragging() {
        // Make the top panel draggable
        topPanel.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent evt) {
                mouseX = evt.getX();
                mouseY = evt.getY();
            }
        });

        topPanel.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent evt) {
                setLocation(evt.getXOnScreen() - mouseX, evt.getYOnScreen() - mouseY);
            }
        });
    }
    private void setupReportsTabs() {
        tabbedPane = new JTabbedPane();
        
        // Create report tabs
        for (Report report : reportManager.getReports()) {
            tabbedPane.addTab(report.getTitle(), createReportPanel(report));
        }
        
        add(tabbedPane, BorderLayout.CENTER);
        revalidate();
        repaint();
    }
    
    private JPanel createReportPanel(Report report) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create table with report data
        String[] columns = report.getColumnNames();
        String[][] data = report.getTableData();
        
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        for (String[] row : data) {
            model.addRow(row);
        }
        
        JTable table = new JTable(model);
        
        // Add sorting
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Add export button for this report
        JPanel reportButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton exportButton = new JButton("Export " + report.getTitle());
        exportButton.addActionListener(e -> exportSingleReport(report));
        reportButtonPanel.add(exportButton);
        panel.add(reportButtonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void exportSingleReport(Report report) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save " + report.getTitle());
        fileChooser.setSelectedFile(new File(report.getTitle().replace(" ", "_") + "_" + 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".csv"));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(report.exportToCSV());
                JOptionPane.showMessageDialog(this, 
                    "Report exported successfully!\n" + file.getAbsolutePath(),
                    "Export Successful", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, 
                    "Error exporting report: " + e.getMessage(),
                    "Export Failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void exportAllReports() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save All Reports");
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File directory = fileChooser.getSelectedFile();
            StringBuilder exportLog = new StringBuilder();
            int successCount = 0;
            
            for (Report report : reportManager.getReports()) {
                String filename = report.getTitle().replace(" ", "_") + "_" + 
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".csv";
                File file = new File(directory, filename);
                
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                    writer.write(report.exportToCSV());
                    successCount++;
                    exportLog.append("✓ ").append(report.getTitle()).append("\n");
                } catch (IOException e) {
                    exportLog.append("✗ ").append(report.getTitle()).append(": ").append(e.getMessage()).append("\n");
                }
            }
            
            JOptionPane.showMessageDialog(this, 
                "Export completed!\n\n" + exportLog.toString() + 
                "\nLocation: " + directory.getAbsolutePath(),
                "Export Summary", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void backButtonActionPerformed() {
        ManagerMainPage managerPage = new ManagerMainPage(userEmail);
        managerPage.setVisible(true);
        this.dispose();
    }

}
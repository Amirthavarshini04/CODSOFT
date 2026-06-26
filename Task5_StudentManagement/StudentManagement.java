import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class StudentManagement {

    static ArrayList<String[]> students = new ArrayList<>();
    static DefaultTableModel tableModel;
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        loadFromFile();
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    static void createAndShowGUI() {
        JFrame frame = new JFrame("Student Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 550);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new Color(30, 30, 30));
        frame.setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("🎓 Student Management System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(100, 200, 255));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        // Table
        String[] columns = {"Roll No", "Name", "Grade", "Email", "Phone"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setBackground(new Color(45, 45, 45));
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(70, 70, 70));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.getTableHeader().setBackground(new Color(100, 200, 255));
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setSelectionBackground(new Color(70, 130, 180));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        scrollPane.getViewport().setBackground(new Color(45, 45, 45));
        frame.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(new Color(30, 30, 30));

        JButton addBtn    = createButton("➕ Add",    new Color(46, 139, 87));
        JButton editBtn   = createButton("✏️ Edit",   new Color(70, 130, 180));
        JButton deleteBtn = createButton("🗑️ Delete", new Color(178, 34, 34));
        JButton searchBtn = createButton("🔍 Search", new Color(153, 101, 21));
        JButton showBtn   = createButton("📋 Show All", new Color(75, 0, 130));

        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(showBtn);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Load existing data into table
        refreshTable();

        // Button Actions
        addBtn.addActionListener(e -> addStudent(frame));
        editBtn.addActionListener(e -> editStudent(frame, table));
        deleteBtn.addActionListener(e -> deleteStudent(frame, table));
        searchBtn.addActionListener(e -> searchStudent(frame));
        showBtn.addActionListener(e -> refreshTable());

        frame.setVisible(true);
    }

    static JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    static void addStudent(JFrame frame) {
        JTextField rollField  = new JTextField();
        JTextField nameField  = new JTextField();
        JTextField gradeField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

        Object[] fields = {
            "Roll Number:", rollField,
            "Name:",        nameField,
            "Grade:",       gradeField,
            "Email:",       emailField,
            "Phone:",       phoneField
        };

        int result = JOptionPane.showConfirmDialog(frame, fields, "Add New Student", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String roll  = rollField.getText().trim();
            String name  = nameField.getText().trim();
            String grade = gradeField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();

            if (roll.isEmpty() || name.isEmpty() || grade.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "⚠️ Roll No, Name and Grade are required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check duplicate roll number
            for (String[] s : students) {
                if (s[0].equals(roll)) {
                    JOptionPane.showMessageDialog(frame, "⚠️ Roll Number already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            students.add(new String[]{roll, name, grade, email, phone});
            saveToFile();
            refreshTable();
            JOptionPane.showMessageDialog(frame, "✅ Student added successfully!");
        }
    }

    static void editStudent(JFrame frame, JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(frame, "⚠️ Please select a student to edit!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String roll = (String) tableModel.getValueAt(selectedRow, 0);
        for (String[] s : students) {
            if (s[0].equals(roll)) {
                JTextField nameField  = new JTextField(s[1]);
                JTextField gradeField = new JTextField(s[2]);
                JTextField emailField = new JTextField(s[3]);
                JTextField phoneField = new JTextField(s[4]);

                Object[] fields = {
                    "Name:",  nameField,
                    "Grade:", gradeField,
                    "Email:", emailField,
                    "Phone:", phoneField
                };

                int result = JOptionPane.showConfirmDialog(frame, fields, "Edit Student - " + roll, JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    if (nameField.getText().trim().isEmpty() || gradeField.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "⚠️ Name and Grade cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    s[1] = nameField.getText().trim();
                    s[2] = gradeField.getText().trim();
                    s[3] = emailField.getText().trim();
                    s[4] = phoneField.getText().trim();
                    saveToFile();
                    refreshTable();
                    JOptionPane.showMessageDialog(frame, "✅ Student updated successfully!");
                }
                return;
            }
        }
    }

    static void deleteStudent(JFrame frame, JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(frame, "⚠️ Please select a student to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String roll = (String) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete Roll No: " + roll + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            students.removeIf(s -> s[0].equals(roll));
            saveToFile();
            refreshTable();
            JOptionPane.showMessageDialog(frame, "✅ Student deleted successfully!");
        }
    }

    static void searchStudent(JFrame frame) {
        String query = JOptionPane.showInputDialog(frame, "Enter Roll Number or Name to search:");
        if (query == null || query.trim().isEmpty()) return;

        tableModel.setRowCount(0);
        boolean found = false;
        for (String[] s : students) {
            if (s[0].toLowerCase().contains(query.toLowerCase()) ||
                s[1].toLowerCase().contains(query.toLowerCase())) {
                tableModel.addRow(s);
                found = true;
            }
        }
        if (!found) {
            JOptionPane.showMessageDialog(frame, "❌ No student found for: " + query);
            refreshTable();
        }
    }

    static void refreshTable() {
        tableModel.setRowCount(0);
        for (String[] s : students) {
            tableModel.addRow(s);
        }
    }

    static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (String[] s : students) {
                writer.println(String.join(",", s));
            }
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length == 5) students.add(parts);
            }
        } catch (IOException e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }
}

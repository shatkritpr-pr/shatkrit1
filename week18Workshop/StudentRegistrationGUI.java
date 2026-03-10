package week18Workshop;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.regex.*;

public class StudentRegistrationGUI {
   
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return true;
    }
   
    public static boolean isValidAge(String age) {
        int ageNum = Integer.parseInt(age);
        if (ageNum >= 16 && ageNum <= 100) {
            return true;
        }
        else{
         return false;
     }
    }
   
    public static boolean isValidPhone(String phone) {
        Pattern phonePattern = Pattern.compile("^\\d{10}$");
        Matcher matcher = phonePattern.matcher(phone);
        return matcher.matches();
    }
   
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Registration System");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
       
        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameField = new JTextField(20);
       
        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField(10);
       
        JLabel phoneLabel = new JLabel("Phone Number:");
        JTextField phoneField = new JTextField(15);
       
        JLabel deptLabel = new JLabel("Department:");
        String[] departments = {"CS", "IT", "Business", "Engineering", "Math",
                                "Physics", "Chemistry", "Biology", "Arts", "Law", "Medicine", "Education"};
        JComboBox<String> deptCombo = new JComboBox<>(departments);
       
        JLabel genderLabel = new JLabel("Gender:");
        JRadioButton maleRadio = new JRadioButton("Male");
        JRadioButton femaleRadio = new JRadioButton("Female");
        JRadioButton otherRadio = new JRadioButton("Other");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);
       
        JLabel hobbiesLabel = new JLabel("Hobbies:");
        JCheckBox readingCheck = new JCheckBox("Reading");
        JCheckBox sportsCheck = new JCheckBox("Sports");
        JCheckBox musicCheck = new JCheckBox("Music");
        JCheckBox gamingCheck = new JCheckBox("Gaming");
       
        JButton submitButton = new JButton("Submit");
       
        JPanel formPanel = new JPanel(new GridLayout(10, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
       
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(ageLabel);
        formPanel.add(ageField);
        formPanel.add(phoneLabel);
        formPanel.add(phoneField);
        formPanel.add(deptLabel);
        formPanel.add(deptCombo);
        formPanel.add(genderLabel);
       
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);
        formPanel.add(genderPanel);
       
        formPanel.add(hobbiesLabel);
       
        JPanel hobbiesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        hobbiesPanel.add(readingCheck);
        hobbiesPanel.add(sportsCheck);
        hobbiesPanel.add(musicCheck);
        hobbiesPanel.add(gamingCheck);
        formPanel.add(hobbiesPanel);
       
        formPanel.add(new JLabel());
        formPanel.add(submitButton);
       
        String[] columnHeaders = {"ID", "Name", "Age", "Phone", "Department", "Gender"};
        Object[][] tableData = {
            {1, "Shatkrit Pradhananga", 19, "144445", "CS", "Male"},
            {2, "Sarnim Wagle", 22, "67890", "IT", "Female"},
            {3, "Balen shrestha", 19, "11111", "Networking", "Male"}
        };
       
        DefaultTableModel tableModel = new DefaultTableModel(tableData, columnHeaders) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
       
        JTable readOnlyTable = new JTable(tableModel);
        readOnlyTable.setRowHeight(25);
        readOnlyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
       
        int selectedRow = readOnlyTable.getSelectedRow();
        if (selectedRow != -1) {
            Object id = readOnlyTable.getValueAt(selectedRow, 0);
            Object name = readOnlyTable.getValueAt(selectedRow, 1);
        }
       
        JScrollPane scrollPane = new JScrollPane(readOnlyTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
       
        submitButton.setMnemonic('S');
       
        nameField.setToolTipText("Enter your full name");
        ageField.setToolTipText("Enter your age (16-100)");
        phoneField.setToolTipText("Enter phone number (5-15 digits)");
        deptCombo.setToolTipText("Select your department");
        submitButton.setToolTipText("Click to add student record");
       
        JButton resetButton = new JButton("Reset");
        resetButton.setMnemonic('R');
        resetButton.setToolTipText("Clear all fields");
       
        JButton searchButton = new JButton("Search");
        searchButton.setMnemonic('F');
        searchButton.setToolTipText("Search student by ID");
       
        JButton deleteButton = new JButton("Delete");
        deleteButton.setMnemonic('D');
        deleteButton.setToolTipText("Delete selected student");
       
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(resetButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(deleteButton);
        formPanel.add(new JLabel());
        formPanel.add(buttonPanel);
       
        frame.add(formPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
       
        frame.setVisible(true);
    }
}

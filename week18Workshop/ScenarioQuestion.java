package week18Workshop;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ScenarioQuestion {
   
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Registration");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
       
        JLabel idLabel = new JLabel("Student ID:");
        JTextField idField = new JTextField(15);
       
        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameField = new JTextField(15);
       
        JLabel genderLabel = new JLabel("Gender:");
        JRadioButton maleRadio = new JRadioButton("Male");
        JRadioButton femaleRadio = new JRadioButton("Female");
        JRadioButton otherRadio = new JRadioButton("Other");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);
       
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);
       
        JLabel skillLabel = new JLabel("Programming Skills:");
        JCheckBox javaCheck = new JCheckBox("Java");
        JCheckBox pythonCheck = new JCheckBox("Python");
        JCheckBox cppCheck = new JCheckBox("C++");
        JCheckBox cSharpCheck = new JCheckBox("C#");
        JCheckBox javascriptCheck = new JCheckBox("JavaScript");
       
        JPanel skillPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        skillPanel.add(javaCheck);
        skillPanel.add(pythonCheck);
        skillPanel.add(cppCheck);
        skillPanel.add(cSharpCheck);
        skillPanel.add(javascriptCheck);
       
        JLabel courseLabel = new JLabel("Course:");
        String[] courses = {"BSc", "BBA", "BIT"};
        JComboBox<String> courseCombo = new JComboBox<>(courses);
       
        JButton addButton = new JButton("Add Student");
        JButton viewButton = new JButton("View Students");
        JButton deleteButton = new JButton("Delete Student");
       
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);
       
        JTextArea outputArea = new JTextArea(10, 30);
        JScrollPane scrollPane = new JScrollPane(outputArea);
       
        mainPanel.add(idLabel);
        mainPanel.add(idField);
        mainPanel.add(nameLabel);
        mainPanel.add(nameField);
        mainPanel.add(genderLabel);
        mainPanel.add(genderPanel);
        mainPanel.add(skillLabel);
        mainPanel.add(skillPanel);
        mainPanel.add(courseLabel);
        mainPanel.add(courseCombo);
        mainPanel.add(buttonPanel);
        mainPanel.add(scrollPane);
       
        frame.add(mainPanel);
        frame.setVisible(true);
    }
}

class Student {
    private int id;
    private String name;
    private String gender;
    private String skill;
    private String course;
   
    private static ArrayList<Student> studentList = new ArrayList<>();
   
    public Student(int id, String name, String gender, String skill, String course) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.skill = skill;
        this.course = course;
    }
   
    public int getId() {
        return id;
    }
   
    public String getName() {
        return name;
    }
   
    public String getGender() {
        return gender;
    }
   
    public String getSkill() {
        return skill;
    }
   
    public String getCourse() {
        return course;
    }
   
    public static boolean addStudent(Student student) {
        for (Student s : studentList) {
            if (s.getId() == student.getId()) {
                return false;
            }
        }
        studentList.add(student);
        return true;
    }
   
    public static void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
        }
        for (Student s : studentList) {
            System.out.println("ID: " + s.getId() + ", Name: " + s.getName() +
                             ", Gender: " + s.getGender() + ", Skill: " + s.getSkill() +
                             ", Course: " + s.getCourse());
        }
    }
   
    public static boolean deleteStudent(int id) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                studentList.remove(i);
                return true;
            }
        }
        return false;
    }
}


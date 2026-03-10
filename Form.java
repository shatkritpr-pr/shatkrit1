import javax.swing.*;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.Dimension;


/**
 * Write a description of class Form here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Form extends JFrame
{
    String[] buttons ={"Add","Edit","Delete","Update"};
    public Form(){
    
        setTitle("Student Registration");
        setSize(500,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Student Form");
        titlePanel.add(titleLabel);
        
        JPanel sidePanel= new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel,BoxLayout.Y_AXIS));
         sidePanel.add(Box.createVerticalGlue());
         
        for(String button:buttons){
        JButton btn= new JButton(button);
        sidePanel.add(btn);
        btn.setMaximumSize(new Dimension(100,40));
        sidePanel.add(Box.createVerticalStrut(10));
        }
        sidePanel.add(Box.createVerticalGlue());
        add(titlePanel, BorderLayout.NORTH);
        add(sidePanel,BorderLayout.WEST);
        pack();
        
        
    }
    public static void main(String[] args){
    SwingUtilities.invokeLater(() -> {
    new Form().setVisible(true);
    });
}}

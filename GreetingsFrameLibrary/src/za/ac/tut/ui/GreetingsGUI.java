
package za.ac.tut.ui;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;


public class GreetingsGUI extends JFrame {
    //panels
    private JPanel namePn1;
    private JPanel surnamePn1;
    private JPanel nameAndSurnamePn1;
    private JPanel greetingsAreaPn1;
    private JPanel btnsPn1;
    private JPanel mainPn1;
    private JPanel headingsPn1;
    
    //labels
    private JLabel headingLb1;
    private JLabel nameLb1;
    private JLabel surnameLb1;
    
    //textfields
    private JTextField nameTxtFld;
    private JTextField surnameTxtFld;
    
    //textarea
    private JTextArea greetingsTxtArea;
    
    //buttons
    private JButton greetBtn;
    private JButton clearBtn;
    private JButton exitBtn;
          
    public GreetingsGUI(){
        //configure GUI
        setLayout(new BorderLayout());
        setSize(500, 550);
        setBackground(Color.YELLOW);
        
        //create the panel
        namePn1 = new JPanel(new FlowLayout());
        surnamePn1 = new JPanel(new FlowLayout());
        
        nameAndSurnamePn1 = new JPanel(new GridLayout(2, 1));
        greetingsAreaPn1 = new JPanel(new BorderLayout());
        
        btnsPn1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        mainPn1 = new JPanel(new BorderLayout());
        
        headingsPn1 = new JPanel(new  FlowLayout(FlowLayout.CENTER));
        headingsPn1.setBorder(new BevelBorder(BevelBorder.RAISED));
        
        //create the labels
        headingLb1 = new JLabel("Greetings App");
        nameLb1 = new JLabel("Name: ");
        surnameLb1 = new JLabel("Surname: ");
        
        //create text fields
        nameTxtFld = new JTextField(20);
        surnameTxtFld = new JTextField(20);
        
        //create the text area
        greetingsTxtArea = new JTextArea(25, 40);
        greetingsTxtArea.setEditable(true);
        greetingsTxtArea.setText("Hello [name] [surname] ");
        
        //create the  buttons
        greetBtn = new JButton("Greet");
        clearBtn = new JButton("Clear");
        exitBtn = new JButton("Exit");
        
        //add name label textfield to the name panel
        namePn1.add(nameLb1);
        namePn1.add(nameTxtFld);
        
        //add surname label + textfield to surname panel
        surnamePn1.add(surnameLb1);
        surnamePn1.add(surnameTxtFld);
        
        //add the name and surname pn1 to the collective pn1
        nameAndSurnamePn1.add(namePn1);
        nameAndSurnamePn1.add(surnamePn1);
        
        //add the greetings area to its panel
        greetingsAreaPn1.add(greetingsTxtArea);
        greetingsAreaPn1.setBorder(new TitledBorder(
                new LineBorder(Color.BLACK, 1), " Greetings Text "));
        
        //add buttons to their panel
        btnsPn1.add(greetBtn);
        btnsPn1.add(clearBtn);
        btnsPn1.add(exitBtn);
        
        headingsPn1.add(headingLb1);
        
        //add all the panels to the main pn1
        mainPn1.add(nameAndSurnamePn1, BorderLayout.NORTH);
        mainPn1.add(greetingsAreaPn1, BorderLayout.CENTER);
        mainPn1.add(btnsPn1, BorderLayout.SOUTH);
        
        //add the main pn1 to the frame's pn1
        add(headingsPn1, BorderLayout.NORTH);
        add(mainPn1, BorderLayout.CENTER);
        
        //make the frame visible
        setVisible(true);
        
    }
}

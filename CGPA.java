import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CGPA extends JFrame{
     JFrame frame ;
     JPanel panel;
     JLabel Jb;
     JTextField law;
    JButton btn;
    

 public CGPA(){
    frame = new JFrame();
    frame.setTitle("CGPA Calculator"); 
    frame.setSize(400,400);
    frame.setVisible(true);
    Jb = new JLabel("Enter number of course units:");
    Jb.setBounds(50,50,400,30);
    law = new JTextField("");
    law.setBounds(300,50,100,30);
    
    btn = new JButton("Submit");
    btn.setBounds(300,150,100,30);
    panel = new JPanel(new GridLayout(2,1,10,10));
    panel.setSize(400,400);
    panel.setBounds(100,100,200,200);
    frame.add(panel);
    frame.setContentPane(panel);
    panel.add(Jb);
    panel.add(law);
    panel.add(btn);
    panel.setBackground(Color.cyan);
    frame.setLayout(null);
    btn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            try{
            int numCourses = Integer.parseInt(law.getText());
            if (numCourses <= 0) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number of courses.");
                return; 
                
            }
           
            panel.removeAll();
            panel.setLayout(new GridLayout(numCourses *2+ 1, 1, 10, 10));
             ArrayList<JTextField> gradeFields = new ArrayList<>();
             ArrayList<JTextField> unitFields = new ArrayList<>();
            for (int i = 0; i < numCourses; i++) {
                JLabel markslabel = new JLabel("Enter marks for course " + (i + 1) + ":");
                JTextField gradeField = new JTextField();

                JLabel unitsLabel = new JLabel("Enter units for course " + (i + 1) + ":");
                JTextField unitField = new JTextField();

                unitFields.add(unitField);

                panel.add(unitsLabel);
                panel.add(unitField);
                panel.add(markslabel);
                panel.add(gradeField);
                gradeFields.add(gradeField);
            }

            JButton calculateBtn = new JButton("Calculate CGPA");
            panel.add(calculateBtn);
            calculateBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    double totalPoints = 0;
                    double totalUnits = 0;
                    
                    try{
                    for (int i = 0; i < gradeFields.size(); i++) {
                        double marks = Double.parseDouble(gradeFields.get(i).getText());
                        double units = Double.parseDouble(unitFields.get(i).getText());
                        if (marks < 0 || marks > 100) {
                                        JOptionPane.showMessageDialog(null, "Marks must be between 0 and 100");
                                        return;
                                    }
                                    if (units <= 0) {
        JOptionPane.showMessageDialog(null, "Units must be greater than 0");
        return;
    }

            
double points;
                                    if (marks >= 80) points = 5.0;
                                    else if (marks >= 75) points = 4.5;
                                    else if (marks >= 70) points = 4.0;
                                    else if (marks >= 65) points = 3.5;
                                    else if (marks >= 60) points = 3.0;
                                    else if (marks >= 55) points = 2.0;
                                    else if (marks >= 50) points = 1.0;
                                    else points = 0.0;

                                    totalPoints += points * units;
                                    totalUnits += units;
                                }
                                double cgpa = totalPoints / totalUnits;
                                JOptionPane.showMessageDialog(null, "Your CGPA is: " + String.format("%.2f", cgpa));

                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(null, "Please enter valid numeric marks!");
                            }
                        }
                    });
                    panel.revalidate();
                    panel.repaint();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number!");
                }
            }
        });
    }
       
    public static void main(String[] args) {
        new CGPA();                 
    }
}

            
    
    

            
            
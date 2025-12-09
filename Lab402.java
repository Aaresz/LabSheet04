import javax.swing.*;

public class Lab402 {
    public static void main(String[] args) {
        String id = JOptionPane.showInputDialog("Enter student-id:");

        while (id.length() != 10) {
            id = JOptionPane.showInputDialog("Enter student-id:");
        }
        if (id.substring(2,5).contains("131")){
            JOptionPane.showMessageDialog(null,
                    "Student ID: " + id + "\nMajor: Information Technology (IT)");
        }
        else if (id.substring(2,5).contains("132")) {
            JOptionPane.showMessageDialog(null,
                    "Student ID: " + id + "\nMajor: Multimedia Technology (MT)");
        }
        else if (id.substring(2,5).contains("133")) {
            JOptionPane.showMessageDialog(null,
                    "Student ID: " + id + "\nMajor: Digital Business Information Technology (BI)");
        }
        else if (id.substring(2,5).contains("134")) {
            JOptionPane.showMessageDialog(null,
                    "Student ID: " + id + "\nMajor: Digital Technology in Mass Communication (DC)");
        }
        else if (id.substring(2,5).contains("135")) {
            JOptionPane.showMessageDialog(null,
                    "Student ID: " + id + "\nMajor: Data Science and Data Analytics (DS)");
        }
        else {
            JOptionPane.showMessageDialog(null,
                    "Cannot found major");
        }
    }
}

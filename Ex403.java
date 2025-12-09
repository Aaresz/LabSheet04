import javax.swing.*;

public class Ex403 {
    public static void main(String[] args) {
        String email = JOptionPane.showInputDialog("Enter your email:");

        while (email.toLowerCase().endsWith("@gmail.com") == false) { // while (!email.endWith("@gmail.com")) { }
            email = JOptionPane.showInputDialog("Please Enter your email, again:");
        }

        JOptionPane.showMessageDialog(null,"Your email is " + email);
    }
}


package atmsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ATMLogin extends JFrame implements ActionListener {

    JTextField cardField;
    JPasswordField pinField;
    JButton signInButton, clearButton, signUpButton;

    ATMLogin() {
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        JLabel title = new JLabel("WELCOME TO ATM");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(180, 30, 400, 40);
        add(title);

        JLabel cardLabel = new JLabel("Card No:");
        cardLabel.setFont(new Font("Arial", Font.BOLD, 18));
        cardLabel.setBounds(120, 100, 100, 30);
        add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(230, 100, 200, 30);
        add(cardField);

        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setFont(new Font("Arial", Font.BOLD, 18));
        pinLabel.setBounds(120, 150, 100, 30);
        add(pinLabel);

        pinField = new JPasswordField();
        pinField.setBounds(230, 150, 200, 30);
        add(pinField);

        signInButton = new JButton("SIGN IN");
        signInButton.setBounds(120, 200, 120, 30);
        signInButton.setBackground(Color.BLACK);
        signInButton.setForeground(Color.WHITE);
        signInButton.addActionListener(this);
        add(signInButton);

        clearButton = new JButton("CLEAR");
        clearButton.setBounds(260, 200, 120, 30);
        clearButton.setBackground(Color.BLACK);
        clearButton.setForeground(Color.WHITE);
        clearButton.addActionListener(this);
        add(clearButton);

        signUpButton = new JButton("SIGN UP");
        signUpButton.setBounds(180, 250, 160, 30);
        signUpButton.setBackground(Color.BLACK);
        signUpButton.setForeground(Color.WHITE);
        signUpButton.addActionListener(this);
        add(signUpButton);

        getContentPane().setBackground(Color.WHITE);
        setSize(600, 400);
        setLocationRelativeTo(null); // Center the frame
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clearButton) {
            cardField.setText("");
            pinField.setText("");
        } else if (ae.getSource() == signInButton) {
            String card = cardField.getText();
            String pin = String.valueOf(pinField.getPassword());

            boolean loginSuccess = false;
            String username = "";

            try {
                BufferedReader reader = new BufferedReader(new FileReader("users.txt"));
                String line;

                while ((line = reader.readLine()) != null) {
                    String[] data = line.split(",");

                    if (data.length >= 2) {
                        String storedCard = data[0];
                        String storedPin = data[1];

                        if (card.equals(storedCard) && pin.equals(storedPin)) {
                            loginSuccess = true;
                            username = data[2]; // user’s name
                            break;
                        }
                    }
                }

                reader.close();

            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error reading user data.");
                return;
            }

            if (loginSuccess) {
                JOptionPane.showMessageDialog(this, "Welcome, " + username + "!");
                this.setVisible(false);
                new MainMenu(card); // We'll create this next
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Card No or PIN.");
            }

        } else if (ae.getSource() == signUpButton) {
            this.setVisible(false);
            new SignUpForm();
        }
    }

    public static void main(String[] args) {
        new ATMLogin();
    }
}



package atmsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class SignUpForm extends JFrame implements ActionListener {

    JTextField nameField, cardField, mobileField;
    JPasswordField pinField;
    JButton createButton, backButton;

    SignUpForm() {
        setTitle("ATM - Sign Up");
        setLayout(null);

        JLabel title = new JLabel("Create New Account");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(180, 30, 300, 30);
        add(title);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(100, 80, 100, 30);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(200, 80, 200, 30);
        add(nameField);

        JLabel cardLabel = new JLabel("Card No:");
        cardLabel.setBounds(100, 130, 100, 30);
        add(cardLabel);
        cardField = new JTextField();
        cardField.setBounds(200, 130, 200, 30);
        add(cardField);

        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setBounds(100, 180, 100, 30);
        add(pinLabel);
        pinField = new JPasswordField();
        pinField.setBounds(200, 180, 200, 30);
        add(pinField);

        JLabel mobileLabel = new JLabel("Mobile:");
        mobileLabel.setBounds(100, 230, 100, 30);
        add(mobileLabel);
        mobileField = new JTextField();
        mobileField.setBounds(200, 230, 200, 30);
        add(mobileField);

        createButton = new JButton("Create Account");
        createButton.setBounds(130, 280, 150, 30);
        createButton.setBackground(Color.BLACK);
        createButton.setForeground(Color.WHITE);
        createButton.addActionListener(this);
        add(createButton);

        backButton = new JButton("Back");
        backButton.setBounds(290, 280, 100, 30);
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);
        add(backButton);

        getContentPane().setBackground(Color.WHITE);
        setSize(550, 400);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backButton) {
            this.setVisible(false);
            new ATMLogin();
        } else if (ae.getSource() == createButton) {
            String name = nameField.getText();
            String card = cardField.getText();
            String pin = String.valueOf(pinField.getPassword());
            String mobile = mobileField.getText();

            if (name.isEmpty() || card.isEmpty() || pin.isEmpty() || mobile.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true));
                writer.write(card + "," + pin + "," + name + "," + mobile);
                writer.newLine();
                writer.close();

                JOptionPane.showMessageDialog(this, "Account created successfully!");
                this.setVisible(false);
                new ATMLogin();

            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving account.");
            }
        }
    }
}



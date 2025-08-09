package atmsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class ChangePinScreen extends JFrame implements ActionListener {

    String cardNumber;
    JPasswordField currentPinField, newPinField, confirmPinField;
    JButton changeBtn, cancelBtn;

    ChangePinScreen(String cardNumber) {
        this.cardNumber = cardNumber;

        setTitle("Change PIN");
        setLayout(null);

        JLabel currentPinLabel = new JLabel("Current PIN:");
        currentPinLabel.setBounds(100, 50, 120, 25);
        add(currentPinLabel);

        currentPinField = new JPasswordField();
        currentPinField.setBounds(220, 50, 150, 25);
        add(currentPinField);

        JLabel newPinLabel = new JLabel("New PIN:");
        newPinLabel.setBounds(100, 90, 120, 25);
        add(newPinLabel);

        newPinField = new JPasswordField();
        newPinField.setBounds(220, 90, 150, 25);
        add(newPinField);

        JLabel confirmPinLabel = new JLabel("Confirm New PIN:");
        confirmPinLabel.setBounds(100, 130, 120, 25);
        add(confirmPinLabel);

        confirmPinField = new JPasswordField();
        confirmPinField.setBounds(220, 130, 150, 25);
        add(confirmPinField);

        changeBtn = new JButton("Change");
        changeBtn.setBounds(100, 180, 120, 30);
        changeBtn.addActionListener(this);
        add(changeBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(250, 180, 120, 30);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        setSize(500, 300);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == cancelBtn) {
            this.setVisible(false);
            return;
        }

        String currentPin = new String(currentPinField.getPassword());
        String newPin = new String(newPinField.getPassword());
        String confirmPin = new String(confirmPinField.getPassword());

        if (currentPin.isEmpty() || newPin.isEmpty() || confirmPin.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }

        if (!newPin.equals(confirmPin)) {
            JOptionPane.showMessageDialog(this, "New PIN and Confirm PIN do not match.");
            return;
        }

        try {
            File inputFile = new File("users.txt");
            File tempFile = new File("users_temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean pinChanged = false;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                if (data[0].equals(cardNumber)) {
                    if (!data[5].equals(currentPin)) {
                        JOptionPane.showMessageDialog(this, "Current PIN is incorrect.");
                        reader.close();
                        writer.close();
                        tempFile.delete();
                        return;
                    }

                    data[5] = newPin; // Change PIN
                    pinChanged = true;
                }

                writer.write(String.join(",", data));
                writer.newLine();
            }

            reader.close();
            writer.close();

            if (pinChanged) {
                inputFile.delete();
                tempFile.renameTo(inputFile);
                JOptionPane.showMessageDialog(this, "PIN changed successfully!");
                this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Card not found.");
                tempFile.delete();
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error changing PIN.");
        }
    }
}


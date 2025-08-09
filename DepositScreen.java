package atmsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.ArrayList;

public class DepositScreen extends JFrame implements ActionListener {
    String cardNumber;
    JTextField amountField;
    JButton depositBtn, cancelBtn;

    DepositScreen(String cardNumber) {
        this.cardNumber = cardNumber.trim();

        setTitle("Deposit Money");
        setLayout(null);

        JLabel label = new JLabel("Enter Amount to Deposit:");
        label.setBounds(80, 50, 200, 25);
        add(label);

        amountField = new JTextField();
        amountField.setBounds(250, 50, 150, 25);
        add(amountField);

        depositBtn = new JButton("Deposit");
        depositBtn.setBounds(100, 100, 120, 30);
        depositBtn.addActionListener(this);
        add(depositBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(250, 100, 120, 30);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        ensureAccountExists();

        setSize(500, 200);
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

        String amountText = amountField.getText();
        int amount;

        try {
            amount = Integer.parseInt(amountText);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
            return;
        }

        try {
            File inputFile = new File("balance.txt");
            File tempFile = new File("balance_temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].trim().equals(cardNumber)) {
                    int balance = Integer.parseInt(data[1]);
                    balance += amount;
                    writer.write(data[0].trim() + "," + balance);
                    writer.newLine();
                    logTransaction("Deposit", amount);
                    JOptionPane.showMessageDialog(this, "₹" + amount + " deposited successfully.");
                    found = true;
                } else {
                    writer.write(line);
                    writer.newLine();
                }
            }

            reader.close();
            writer.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (!found) {
                JOptionPane.showMessageDialog(this, "Account not found.");
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error processing deposit.");
        }
    }

    private void logTransaction(String type, int amount) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("transactions.txt", true))) {
            String date = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new java.util.Date());
            writer.write(cardNumber + "," + type + "," + amount + "," + date);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving transaction.");
        }
    }

    private void ensureAccountExists() {
        try {
            File file = new File("balance.txt");
            if (!file.exists()) file.createNewFile();

            boolean exists = false;
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].trim().equals(cardNumber)) {
                    exists = true;
                    break;
                }
            }
            reader.close();

            if (!exists) {
                BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
                writer.write(cardNumber + ",0");
                writer.newLine();
                writer.close();
            }
        } catch (IOException e) {
            System.out.println("Error ensuring balance entry.");
        }
    }
}
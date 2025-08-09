package atmsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;


public class WithdrawScreen extends JFrame implements ActionListener {
    String cardNumber;
    JTextField amountField;
    JButton withdrawBtn, cancelBtn;

    WithdrawScreen(String cardNumber) {
        this.cardNumber = cardNumber.trim();

        setTitle("Withdraw Money");
        setLayout(null);

        JLabel label = new JLabel("Enter Amount to Withdraw:");
        label.setBounds(80, 50, 200, 25);
        add(label);

        amountField = new JTextField();
        amountField.setBounds(250, 50, 150, 25);
        add(amountField);

        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(100, 100, 120, 30);
        withdrawBtn.addActionListener(this);
        add(withdrawBtn);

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
                    if (balance >= amount) {
                        balance -= amount;
                        writer.write(data[0].trim() + "," + balance);
                        writer.newLine();
                        logTransaction("Withdraw", amount);
                        JOptionPane.showMessageDialog(this, "₹" + amount + " withdrawn successfully.");
                    } else {
                        JOptionPane.showMessageDialog(this, "Insufficient balance.");
                        writer.write(line);
                        writer.newLine();
                    }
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
            JOptionPane.showMessageDialog(this, "Error processing transaction.");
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
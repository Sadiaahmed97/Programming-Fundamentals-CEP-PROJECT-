
package atmsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.ArrayList;

public class TransferFundsScreen extends JFrame implements ActionListener {
    String cardNumber;
    JTextField targetCardField, amountField;
    JButton transferBtn, cancelBtn;

    TransferFundsScreen(String cardNumber) {
        this.cardNumber = cardNumber.trim();

        setTitle("Transfer Funds");
        setLayout(null);

        JLabel toLabel = new JLabel("Recipient Card Number:");
        toLabel.setBounds(50, 40, 200, 25);
        add(toLabel);

        targetCardField = new JTextField();
        targetCardField.setBounds(230, 40, 150, 25);
        add(targetCardField);

        JLabel amountLabel = new JLabel("Amount to Transfer:");
        amountLabel.setBounds(50, 80, 200, 25);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(230, 80, 150, 25);
        add(amountField);

        transferBtn = new JButton("Transfer");
        transferBtn.setBounds(80, 130, 120, 30);
        transferBtn.addActionListener(this);
        add(transferBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(230, 130, 120, 30);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        ensureAccountExists(cardNumber);

        setSize(450, 250);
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

        String targetCard = targetCardField.getText().trim();
        String amountText = amountField.getText();
        int amount;

        try {
            amount = Integer.parseInt(amountText);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid amount.");
            return;
        }

        try {
            File inputFile = new File("balance.txt");
            File tempFile = new File("balance_temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean senderFound = false, receiverFound = false;
            int senderBalance = 0, receiverBalance = 0;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String currentCard = data[0].trim();

                if (currentCard.equals(cardNumber)) {
                    senderFound = true;
                    senderBalance = Integer.parseInt(data[1]);
                } else if (currentCard.equals(targetCard)) {
                    receiverFound = true;
                    receiverBalance = Integer.parseInt(data[1]);
                }
            }
            reader.close();

            if (!senderFound || !receiverFound) {
                JOptionPane.showMessageDialog(this, "Invalid card number(s).");
                return;
            }

            if (senderBalance < amount) {
                JOptionPane.showMessageDialog(this, "Insufficient balance.");
                return;
            }

            // Update balances
            reader = new BufferedReader(new FileReader(inputFile));
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String currentCard = data[0].trim();

                if (currentCard.equals(cardNumber)) {
                    writer.write(currentCard + "," + (senderBalance - amount));
                } else if (currentCard.equals(targetCard)) {
                    writer.write(currentCard + "," + (receiverBalance + amount));
                } else {
                    writer.write(line);
                }
                writer.newLine();
            }

            reader.close();
            writer.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            logTransaction("Transfer to " + targetCard, amount);
            JOptionPane.showMessageDialog(this, "₹" + amount + " transferred successfully.");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error processing transfer.");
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

    private void ensureAccountExists(String cardNum) {
        try {
            File file = new File("balance.txt");
            if (!file.exists()) file.createNewFile();

            boolean exists = false;
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.split(",")[0].trim().equals(cardNum)) {
                    exists = true;
                    break;
                }
            }
            reader.close();

            if (!exists) {
                BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
                writer.write(cardNum + ",0");
                writer.newLine();
                writer.close();
            }
        } catch (IOException e) {
            System.out.println("Error ensuring balance entry.");
        }
    }
}
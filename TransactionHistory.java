package atmsystem;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

public class TransactionHistory extends JFrame {

    String cardNumber;
    JTextArea textArea;

    TransactionHistory(String cardNumber) {
        this.cardNumber = cardNumber;

        setTitle("Transaction History");
        setSize(500, 400);
        setLayout(new BorderLayout());

        JLabel label = new JLabel("Your Transaction History", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        add(label, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);
        add(scroll, BorderLayout.CENTER);

        loadTransactions();

        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void loadTransactions() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("transactions.txt"));
            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(cardNumber)) {
                    textArea.append("Type: " + parts[1] + " | Amount: ₹" + parts[2] + " | Date: " + parts[3] + "\n");
                    found = true;
                }
            }
            reader.close();

            if (!found) {
                textArea.setText("No transactions found.");
            }

        } catch (IOException e) {
            textArea.setText("Error reading transaction file.");
        }
    }
}



package atmsystem;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class BalanceScreen extends JFrame {
    String cardNumber;

    BalanceScreen(String cardNumber) {
        this.cardNumber = cardNumber.trim();

        setTitle("Balance Inquiry");
        setLayout(null);

        JLabel balanceLabel = new JLabel("Fetching balance...");
        balanceLabel.setBounds(100, 80, 300, 30);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(balanceLabel);

        ensureAccountExists();

        int balance = getBalance();
        if (balance >= 0) {
            balanceLabel.setText("Your current balance: ₹" + balance);
        } else {
            balanceLabel.setText("Account not found.");
        }

        setSize(400, 200);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private int getBalance() {
        try (BufferedReader reader = new BufferedReader(new FileReader("balance.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].trim().equals(cardNumber)) {
                    return Integer.parseInt(data[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading balance.");
        }
        return -1;
    }

    private void ensureAccountExists() {
        try {
            File file = new File("balance.txt");
            if (!file.exists()) file.createNewFile();

            boolean exists = false;
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.split(",")[0].trim().equals(cardNumber)) {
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


package atmsystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class MainMenu extends JFrame implements ActionListener {

    String cardNumber;
    JButton withdrawBtn, depositBtn, pinChangeBtn, transferBtn, balanceBtn, transactionBtn, logoutBtn;

    MainMenu(String cardNumber) {
        this.cardNumber = cardNumber;

        setTitle("ATM - Main Menu");
        setLayout(null);

        JLabel heading = new JLabel("Welcome to Your Account");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(150, 30, 300, 30);
        add(heading);

        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(180, 80, 200, 30);
        withdrawBtn.addActionListener(this);
        add(withdrawBtn);

        depositBtn = new JButton("Deposit");
        depositBtn.setBounds(180, 120, 200, 30);
        depositBtn.addActionListener(this);
        add(depositBtn);

        pinChangeBtn = new JButton("Change PIN");
        pinChangeBtn.setBounds(180, 160, 200, 30);
        pinChangeBtn.addActionListener(this);
        add(pinChangeBtn);

        transferBtn = new JButton("Transfer Funds");
        transferBtn.setBounds(180, 200, 200, 30);
        transferBtn.addActionListener(this);
        add(transferBtn);

        balanceBtn = new JButton("Check Balance");
        balanceBtn.setBounds(180, 240, 200, 30);
        balanceBtn.addActionListener(this);
        add(balanceBtn);

        transactionBtn = new JButton("View Transactions");
        transactionBtn.setBounds(180, 280, 200, 30);
        transactionBtn.addActionListener(this);
        add(transactionBtn);

        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(180, 320, 200, 30);
        logoutBtn.setBackground(Color.RED);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.addActionListener(this);
        add(logoutBtn);

        getContentPane().setBackground(Color.WHITE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == logoutBtn) {
            this.setVisible(false);
            new ATMLogin();
        } else if (ae.getSource() == withdrawBtn) {
            new WithdrawScreen(cardNumber);
        } else if (ae.getSource() == depositBtn) {
            new DepositScreen(cardNumber);
        } else if (ae.getSource() == pinChangeBtn) {
            new ChangePinScreen(cardNumber);
            
        } else if (ae.getSource() == transferBtn) {
    new TransferFundsScreen(cardNumber);
}

        
        else if (ae.getSource() == balanceBtn) {
            String balance = "0";

            try {
                BufferedReader reader = new BufferedReader(new FileReader("balance.txt"));
                String line;

                while ((line = reader.readLine()) != null) {
                    String[] data = line.split(",");
                    if (data[0].equals(cardNumber)) {
                        balance = data[1];
                        break;
                    }
                }

                reader.close();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error reading balance file.");
                return;
            }

            JOptionPane.showMessageDialog(this, "Your current balance is: ₹" + balance);
            
        } else if (ae.getSource() == transactionBtn) {
    new TransactionHistory(cardNumber);
}

    }
}

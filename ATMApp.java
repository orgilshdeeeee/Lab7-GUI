import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ATMApp extends JFrame implements ActionListener {

    // Данс мэдээлэл
    String cardNumber = "1234-5678";
    String pin = "1234";
    double balance = 1500000;

    // Нэвтрэх дэлгэцийн компонентууд
    JTextField cardField;
    JPasswordField pinField;
    JButton loginBtn;
    JLabel statusLabel;

    // Үндсэн цэсний компонентууд
    JButton balanceBtn;
    JButton withdrawBtn;
    JButton exitBtn;

    // Мөнгө авах компонентууд
    JTextField amountField;
    JButton confirmBtn;
    JButton backBtn;

    // Дэлгэцүүд
    JPanel loginPanel;
    JPanel menuPanel;
    JPanel withdrawPanel;
    JPanel mainContainer;

    public ATMApp() {
        setTitle("ATM");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        mainContainer = new JPanel(new CardLayout());

        loginPanel    = makeLoginPanel();
        menuPanel     = makeMenuPanel();
        withdrawPanel = makeWithdrawPanel();

        mainContainer.add(loginPanel,    "login");
        mainContainer.add(menuPanel,     "menu");
        mainContainer.add(withdrawPanel, "withdraw");

        add(mainContainer);
        showPanel("login");
    }

    JPanel makeLoginPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        cardField   = new JTextField();
        pinField    = new JPasswordField();
        loginBtn    = new JButton("Нэвтрэх");
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setForeground(Color.RED);

        loginBtn.addActionListener(this);

        panel.add(new JLabel("Картын дугаар:"));
        panel.add(cardField);
        panel.add(new JLabel("PIN код:"));
        panel.add(pinField);
        panel.add(new JLabel(""));
        panel.add(loginBtn);
        panel.add(new JLabel(""));
        panel.add(statusLabel);

        return panel;
    }

    JPanel makeMenuPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));

        balanceBtn  = new JButton("Үлдэгдэл шалгах");
        withdrawBtn = new JButton("Мөнгө авах");
        exitBtn     = new JButton("Гарах");

        balanceBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        panel.add(new JLabel("Сайн байна уу!", SwingConstants.CENTER));
        panel.add(balanceBtn);
        panel.add(withdrawBtn);
        panel.add(exitBtn);

        return panel;
    }

    JPanel makeWithdrawPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        amountField = new JTextField();
        confirmBtn  = new JButton("Авах");
        backBtn     = new JButton("Буцах");

        confirmBtn.addActionListener(this);
        backBtn.addActionListener(this);

        panel.add(new JLabel("Үлдэгдэл:"));
        panel.add(new JLabel("" + (int) balance + "₮"));
        panel.add(new JLabel("Авах дүн:"));
        panel.add(amountField);
        panel.add(confirmBtn);
        panel.add(backBtn);

        return panel;
    }

    void showPanel(String name) {
        CardLayout cl = (CardLayout) mainContainer.getLayout();
        cl.show(mainContainer, name);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginBtn) {
            String c = cardField.getText();
            String p = new String(pinField.getPassword());
            if (c.equals(cardNumber) && p.equals(pin)) {
                showPanel("menu");
            } else {
                statusLabel.setText("Буруу карт эсвэл PIN!");
            }
        }

        else if (e.getSource() == balanceBtn) {
            JOptionPane.showMessageDialog(this, "Үлдэгдэл: " + (int) balance + "₮");
        }

        else if (e.getSource() == withdrawBtn) {
            withdrawPanel = makeWithdrawPanel();
            mainContainer.add(withdrawPanel, "withdraw");
            showPanel("withdraw");
        }

        else if (e.getSource() == confirmBtn) {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount > balance) {
                    JOptionPane.showMessageDialog(this, "Үлдэгдэл хүрэлцэхгүй!");
                } else {
                    balance -= amount;
                    JOptionPane.showMessageDialog(this, "Амжилттай! Үлдэгдэл: " + (int) balance + "₮");
                    showPanel("menu");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Тоо оруулна уу!");
            }
        }

        else if (e.getSource() == backBtn) {
            showPanel("menu");
        }

        else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new ATMApp().setVisible(true);
    }
}

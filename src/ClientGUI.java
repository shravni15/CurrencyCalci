import javax.swing.*;
import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientGUI extends JFrame {

    private CurrencyConverterInterface converter;

    public ClientGUI() {

        // Connect to RMI Server
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            converter = (CurrencyConverterInterface) registry.lookup("converter");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Cannot connect to server: " + e.getMessage(),
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }

        // Window Setup
        setTitle("💱 Currency Converter (RPC)");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Colors
        Color bgColor = new Color(245, 245, 250);
        Color cardColor = new Color(255, 255, 255);
        Color buttonColor = new Color(33, 150, 243);   // Blue
        Color buttonHover = new Color(25, 118, 210);
        Color textColor = new Color(50, 50, 50);

        // Main Background
        getContentPane().setBackground(bgColor);

        // Card Panel
        JPanel card = new JPanel();
        card.setBackground(cardColor);
        card.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(420, 300));
        card.setOpaque(true);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title Label
        JLabel title = new JLabel("Currency Converter");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(40, 40, 40));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(title, gbc);

        // Amount Label & Field
        gbc.gridwidth = 1;
        gbc.gridy = 1;

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        amountLabel.setForeground(textColor);
        card.add(amountLabel, gbc);

        JTextField amountField = new JTextField();
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        card.add(amountField, gbc);

        // Currency dropdowns
        String[] currencies = {"USD", "EUR", "INR", "JPY", "GBP"};

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel fromLabel = new JLabel("From:");
        fromLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        fromLabel.setForeground(textColor);
        card.add(fromLabel, gbc);

        JComboBox<String> fromBox = new JComboBox<>(currencies);
        fromBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        card.add(fromBox, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel toLabel = new JLabel("To:");
        toLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        toLabel.setForeground(textColor);
        card.add(toLabel, gbc);

        JComboBox<String> toBox = new JComboBox<>(currencies);
        toBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        card.add(toBox, gbc);

        // Convert Button
        JButton convertBtn = new JButton("Convert");
        convertBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        convertBtn.setForeground(Color.WHITE);
        convertBtn.setBackground(buttonColor);
        convertBtn.setFocusPainted(false);
        convertBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Hover Effect
        convertBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                convertBtn.setBackground(buttonHover);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                convertBtn.setBackground(buttonColor);
            }
        });

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        card.add(convertBtn, gbc);

        // Result Text
        JLabel resultLabel = new JLabel("Result: ");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        resultLabel.setForeground(new Color(60, 60, 60));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 5;
        card.add(resultLabel, gbc);

        // Add card to window
        add(card, BorderLayout.CENTER);

        // Convert Action
        convertBtn.addActionListener(e -> {
            try {
                String amountText = amountField.getText().trim();
                if (!amountText.matches("^[0-9]+(\\.[0-9]+)?$")) {
                    JOptionPane.showMessageDialog(this,
                            "Enter a valid positive number.",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double amount = Double.parseDouble(amountText);
                String from = (String) fromBox.getSelectedItem();
                String to = (String) toBox.getSelectedItem();

                double output = converter.convert(amount, from, to);
                resultLabel.setText("Result: " + output + " " + to);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage(),
                        "Conversion Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClientGUI().setVisible(true));
    }
}

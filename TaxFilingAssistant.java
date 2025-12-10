import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class TaxFilingAssistant extends JFrame implements ActionListener {

    private CardLayout card;
    private JPanel mainPanel;
    private JTextField nameField, incomeField, deductionField;
    private JLabel resultLabel, proofLabel;
    private File uploadedFile = null;
    private double lastCalculatedTax = 0.0;

    public TaxFilingAssistant() {

        setTitle("Tax Filing Assistant");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        card = new CardLayout();
        mainPanel = new JPanel(card);

        mainPanel.add(createHomePage(), "Home");
        mainPanel.add(createCalculatorPage(), "Calculator");
        mainPanel.add(createAboutPage(), "About");
        mainPanel.add(createContactPage(), "Contact");

        add(mainPanel);
        setVisible(true);
    }

    // ---------- HOME PAGE ----------
    private JPanel createHomePage() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(58, 123, 213));

        JLabel title = new JLabel("💼 Tax Filing Assistant", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Your simple and smart tax calculation partner", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitle.setForeground(Color.WHITE);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);

        JButton calcBtn = new JButton("Start Tax Calculator");
        JButton aboutBtn = new JButton("About");
        JButton contactBtn = new JButton("Contact Us");

        designButton(calcBtn);
        designButton(aboutBtn);
        designButton(contactBtn);

        calcBtn.addActionListener(e -> card.show(mainPanel, "Calculator"));
        aboutBtn.addActionListener(e -> card.show(mainPanel, "About"));
        contactBtn.addActionListener(e -> card.show(mainPanel, "Contact"));

        buttonPanel.add(calcBtn);
        buttonPanel.add(aboutBtn);
        buttonPanel.add(contactBtn);

        panel.add(title, BorderLayout.NORTH);
        panel.add(subtitle, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ---------- CALCULATOR PAGE ----------
    private JPanel createCalculatorPage() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(67, 206, 162));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        JLabel heading = new JLabel("Tax Calculator");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);

        JLabel nameLabel = new JLabel("Enter Your Name:");
        JLabel incomeLabel = new JLabel("Enter Annual Income (₹):");
        JLabel deductionLabel = new JLabel("Enter Deductions (₹):");
        JLabel uploadLabel = new JLabel("Upload Income Proof:");

        nameLabel.setForeground(Color.WHITE);
        incomeLabel.setForeground(Color.WHITE);
        deductionLabel.setForeground(Color.WHITE);
        uploadLabel.setForeground(Color.WHITE);

        nameField = new JTextField(15);
        incomeField = new JTextField(15);
        deductionField = new JTextField(15);
        proofLabel = new JLabel("No file selected");
        proofLabel.setForeground(Color.WHITE);

        JButton uploadBtn = new JButton("Upload Proof");
        JButton calcBtn = new JButton("Calculate Tax");
        JButton downloadBtn = new JButton("Download Report");
        JButton backBtn = new JButton("Back to Home");

        resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        resultLabel.setForeground(Color.WHITE);

        designButton(uploadBtn);
        designButton(calcBtn);
        designButton(downloadBtn);
        designButton(backBtn);

        uploadBtn.addActionListener(e -> uploadProof());
        calcBtn.addActionListener(this);
        downloadBtn.addActionListener(e -> downloadReport());
        backBtn.addActionListener(e -> card.show(mainPanel, "Home"));

        c.insets = new Insets(10, 10, 10, 10);
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        panel.add(heading, c);

        c.gridwidth = 1; c.gridy++;
        panel.add(nameLabel, c); c.gridx = 1; panel.add(nameField, c);

        c.gridx = 0; c.gridy++;
        panel.add(incomeLabel, c); c.gridx = 1; panel.add(incomeField, c);

        c.gridx = 0; c.gridy++;
        panel.add(deductionLabel, c); c.gridx = 1; panel.add(deductionField, c);

        c.gridx = 0; c.gridy++;
        panel.add(uploadLabel, c); c.gridx = 1; panel.add(uploadBtn, c);

        c.gridx = 0; c.gridy++;
        panel.add(proofLabel, c);

        c.gridx = 0; c.gridy++;
        panel.add(calcBtn, c); c.gridx = 1; panel.add(downloadBtn, c);

        c.gridx = 0; c.gridy++;
        panel.add(backBtn, c);

        c.gridx = 0; c.gridy++;
        c.gridwidth = 2;
        panel.add(resultLabel, c);

        return panel;
    }

    // ---------- UPLOAD PROOF ----------
    private void uploadProof() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            uploadedFile = fileChooser.getSelectedFile();
            proofLabel.setText("Selected: " + uploadedFile.getName());
        } else {
            proofLabel.setText("No file selected");
        }
    }

    // ---------- ABOUT PAGE ----------
    private JPanel createAboutPage() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(131, 94, 247));

        JLabel title = new JLabel("About Tax Filing Assistant", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JTextArea info = new JTextArea(
            "\nThis project helps users calculate their annual income tax easily.\n" +
            "It considers your income, deductions, and applies Indian tax slabs.\n" +
            "Built using Java Swing with a professional interface.\n\n" +
            "Features:\n- Easy tax calculation\n- Income proof upload\n- Downloadable tax report\n"
        );

        info.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        info.setEditable(false);
        info.setBackground(new Color(131, 94, 247));
        info.setForeground(Color.WHITE);

        JButton backBtn = new JButton("Back to Home");
        designButton(backBtn);
        backBtn.addActionListener(e -> card.show(mainPanel, "Home"));

        panel.add(title, BorderLayout.NORTH);
        panel.add(info, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        return panel;
    }

    // ---------- CONTACT PAGE ----------
    private JPanel createContactPage() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 111, 97));

        JLabel title = new JLabel("Contact Us", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JTextArea info = new JTextArea(
            "\n📧 Email: support@taxassistant.com\n" +
            "📞 Phone: +91 98765 43210\n" +
            "🏢 Address: Tech Park, Bengaluru, India"
        );

        info.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        info.setEditable(false);
        info.setBackground(new Color(255, 111, 97));
        info.setForeground(Color.WHITE);

        JButton backBtn = new JButton("Back to Home");
        designButton(backBtn);
        backBtn.addActionListener(e -> card.show(mainPanel, "Home"));

        panel.add(title, BorderLayout.NORTH);
        panel.add(info, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        return panel;
    }

    // ---------- TAX CALCULATION ----------
    public void actionPerformed(ActionEvent e) {
        try {
            double income = Double.parseDouble(incomeField.getText());
            double deduction = Double.parseDouble(deductionField.getText());
            double taxableIncome = income - deduction;
            double tax;

            if (taxableIncome <= 250000) tax = 0;
            else if (taxableIncome <= 500000) tax = (taxableIncome - 250000) * 0.05;
            else if (taxableIncome <= 1000000) tax = 12500 + (taxableIncome - 500000) * 0.2;
            else tax = 112500 + (taxableIncome - 1000000) * 0.3;

            lastCalculatedTax = tax;
            resultLabel.setText("Your Calculated Tax: ₹" + String.format("%.2f", tax));

        } catch (Exception ex) {
            resultLabel.setText("⚠ Please enter valid numbers!");
        }
    }

    // ---------- DOWNLOAD REPORT ----------
    private void downloadReport() {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            File file = new File("Tax_Report_" + name.replaceAll("\\s+", "_") + ".txt");
            PrintWriter writer = new PrintWriter(file);

            writer.println("====== TAX FILING ASSISTANT REPORT ======");
            writer.println("Name: " + name);
            writer.println("Income: ₹" + incomeField.getText());
            writer.println("Deductions: ₹" + deductionField.getText());
            writer.println("Uploaded Proof: " + (uploadedFile != null ? uploadedFile.getName() : "None"));
            writer.println("-----------------------------------------");
            writer.println("Calculated Tax: ₹" + String.format("%.2f", lastCalculatedTax));
            writer.println("=========================================");

            writer.close();

            JOptionPane.showMessageDialog(this, "Report saved as " + file.getName());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving report!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void designButton(JButton btn) {
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    // ---------- MAIN METHOD ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TaxFilingAssistant::new);
    }
}

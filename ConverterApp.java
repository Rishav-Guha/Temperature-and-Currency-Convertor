import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;

public class ConverterApp extends JFrame {

    private final JComboBox<String> conversionTypeBox;
    private final JComboBox<String> fromUnitBox;
    private final JComboBox<String> toUnitBox;
    private final JTextField inputField;
    private final JLabel resultLabel;

    private final Map<String, Double> currencyRates = new LinkedHashMap<>();
    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.####");

    public ConverterApp() {
        setTitle("Currency & Unit Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 360);
        setLocationRelativeTo(null);

        initializeCurrencyRates();

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.setBackground(new Color(246, 248, 251));
        setContentPane(root);

        JLabel heading = new JLabel("Data Transformation Converter");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(new Color(25, 45, 80));
        root.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        root.add(form, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        conversionTypeBox = new JComboBox<>(new String[] { "Currency", "Temperature" });
        fromUnitBox = new JComboBox<>();
        toUnitBox = new JComboBox<>();
        inputField = new JTextField();
        JButton calculateButton = new JButton("Quick Calculate");
        resultLabel = new JLabel("Enter a value and click Quick Calculate.");
        resultLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        int y = 0;

        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Conversion Type:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(conversionTypeBox, gbc);

        y++;
        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("From Unit:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(fromUnitBox, gbc);

        y++;
        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("To Unit:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(toUnitBox, gbc);

        y++;
        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = y;
        form.add(new JLabel("Input Value:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(inputField, gbc);

        y++;
        gbc.gridx = 1;
        gbc.gridy = y;
        gbc.weightx = 0;
        calculateButton.setBackground(new Color(40, 95, 180));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFocusPainted(false);
        form.add(calculateButton, gbc);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(8, 0, 0, 0));
        footer.add(resultLabel, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        conversionTypeBox.addActionListener(e -> refreshUnits());
        calculateButton.addActionListener(e -> performConversion());

        refreshUnits();
    }

    private void initializeCurrencyRates() {
        // Rates are relative to USD for simple demo conversion logic.
        currencyRates.put("USD", 1.0);
        currencyRates.put("INR", 83.20);
        currencyRates.put("EUR", 0.92);
        currencyRates.put("GBP", 0.78);
        currencyRates.put("JPY", 155.40);
    }

    private void refreshUnits() {
        String selectedType = (String) conversionTypeBox.getSelectedItem();

        fromUnitBox.removeAllItems();
        toUnitBox.removeAllItems();

        if ("Currency".equals(selectedType)) {
            for (String unit : currencyRates.keySet()) {
                fromUnitBox.addItem(unit);
                toUnitBox.addItem(unit);
            }
            fromUnitBox.setSelectedItem("USD");
            toUnitBox.setSelectedItem("INR");
        } else {
            String[] tempUnits = { "Celsius", "Fahrenheit", "Kelvin" };
            for (String unit : tempUnits) {
                fromUnitBox.addItem(unit);
                toUnitBox.addItem(unit);
            }
            fromUnitBox.setSelectedItem("Celsius");
            toUnitBox.setSelectedItem("Fahrenheit");
        }

        resultLabel.setText("Enter a value and click Quick Calculate.");
    }

    private void performConversion() {
        String inputText = inputField.getText().trim();

        if (inputText.isEmpty()) {
            showError("Please enter a numeric value.");
            return;
        }

        double inputValue;
        try {
            inputValue = Double.parseDouble(inputText);
        } catch (NumberFormatException ex) {
            showError("Invalid input. Please enter numbers only.");
            return;
        }

        String type = (String) conversionTypeBox.getSelectedItem();
        String from = (String) fromUnitBox.getSelectedItem();
        String to = (String) toUnitBox.getSelectedItem();

        if (from == null || to == null || type == null) {
            showError("Please select all conversion options.");
            return;
        }

        double result;
        if ("Currency".equals(type)) {
            result = convertCurrency(inputValue, from, to);
        } else {
            result = convertTemperature(inputValue, from, to);
        }

        resultLabel.setText(decimalFormat.format(inputValue) + " " + from + " = "
                + decimalFormat.format(result) + " " + to);
    }

    private double convertCurrency(double amount, String from, String to) {
        double fromRate = currencyRates.get(from);
        double toRate = currencyRates.get(to);

        double inUsd = amount / fromRate;
        return inUsd * toRate;
    }

    private double convertTemperature(double value, String from, String to) {
        if (from.equals(to)) {
            return value;
        }

        double celsius;
        if ("Celsius".equals(from)) {
            celsius = value;
        } else if ("Fahrenheit".equals(from)) {
            celsius = (value - 32) * 5 / 9;
        } else {
            celsius = value - 273.15;
        }

        if ("Celsius".equals(to)) {
            return celsius;
        } else if ("Fahrenheit".equals(to)) {
            return (celsius * 9 / 5) + 32;
        } else {
            return celsius + 273.15;
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConverterApp().setVisible(true));
    }
}

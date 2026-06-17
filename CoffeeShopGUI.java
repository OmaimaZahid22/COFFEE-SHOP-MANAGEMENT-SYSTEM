/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * 
 */import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CoffeeShopGUI extends JFrame implements ActionListener {

    JTextField nameField, qtyField;
    JComboBox<String> coffeeBox, sizeBox;
    JCheckBox creamBox, shotBox;
    JTextArea receiptArea;
    JButton billButton;

    public CoffeeShopGUI() {

        setTitle("☕ Coffee House");
        setSize(700, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(245, 222, 179));
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("☕ COFFEE HOUSE ☕", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(new Color(101, 67, 33));
        heading.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        add(heading, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 222, 179));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel nameLabel = new JLabel("Customer Name");
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(300, 35));
        panel.add(nameField);

        panel.add(Box.createVerticalStrut(15));

        JLabel coffeeLabel = new JLabel("Coffee Type");
        panel.add(coffeeLabel);

        coffeeBox = new JComboBox<>(new String[]{
            "Latte", "Cappuccino", "Espresso", "Mocha"
        });
        coffeeBox.setMaximumSize(new Dimension(300, 35));
        panel.add(coffeeBox);

        panel.add(Box.createVerticalStrut(15));

        JLabel sizeLabel = new JLabel("Size");
        panel.add(sizeLabel);

        sizeBox = new JComboBox<>(new String[]{
            "Small", "Medium", "Large"
        });
        sizeBox.setMaximumSize(new Dimension(300, 35));
        panel.add(sizeBox);

        panel.add(Box.createVerticalStrut(15));

        JLabel extrasLabel = new JLabel("Extras");
        panel.add(extrasLabel);

        creamBox = new JCheckBox("Whipped Cream (+50)");
        creamBox.setBackground(new Color(245, 222, 179));

        shotBox = new JCheckBox("Extra Shot (+100)");
        shotBox.setBackground(new Color(245, 222, 179));

        panel.add(creamBox);
        panel.add(shotBox);

        panel.add(Box.createVerticalStrut(15));

        JLabel qtyLabel = new JLabel("Quantity");
        panel.add(qtyLabel);

        qtyField = new JTextField();
        qtyField.setMaximumSize(new Dimension(300, 35));
        panel.add(qtyField);

        panel.add(Box.createVerticalStrut(25));

        billButton = new JButton("Generate Receipt");
        billButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        billButton.setBackground(new Color(139, 69, 19));
        billButton.setForeground(Color.WHITE);
        billButton.setFont(new Font("Arial", Font.BOLD, 15));
        billButton.addActionListener(this);

        panel.add(billButton);

        add(panel, BorderLayout.CENTER);

        receiptArea = new JTextArea(12, 40);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        receiptArea.setBackground(new Color(255, 248, 220));
        receiptArea.setMargin(new Insets(17,17,17,17));

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            String customerName = nameField.getText();
            String coffeeName = coffeeBox.getSelectedItem().toString();
            String size = sizeBox.getSelectedItem().toString();

            int quantity = Integer.parseInt(qtyField.getText());

            double price = 0;

            switch (coffeeName) {
                case "Latte":
                    price = 500;
                    break;
                case "Cappuccino":
                    price = 600;
                    break;
                case "Espresso":
                    price = 450;
                    break;
                case "Mocha":
                    price = 550;
                    break;
            }

            if (size.equals("Medium"))
                price += 100;
            else if (size.equals("Large"))
                price += 200;

            if (creamBox.isSelected())
                price += 50;

            if (shotBox.isSelected())
                price += 100;

            Coffee coffee = new Coffee(coffeeName, price);
            Customer customer = new Customer(customerName);
            Order order = new Order(coffee, quantity);

            double total = order.calculateTotal();

            receiptArea.setText(
                    
    "====================================\n" +
    "         ☕ COFFEE HOUSE ☕\n" +
    "====================================\n\n" +

    "Customer Name : " + customer.getCustomerName() + "\n\n" +

    "Coffee Type   : " + coffee.getName() + "\n\n" +
    "Size          : " + size + "\n\n" +
    "Quantity      : " + quantity + "\n\n" +

    "------------------------------------\n\n" +
    "Total Bill    : Rs. " + total + "\n\n" +
    "------------------------------------\n\n" +

    "❤️ Thank You For Visiting ❤️"
);
        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid quantity!");
        }
    }

    public static void main(String[] args) {
        new CoffeeShopGUI();
    }
}



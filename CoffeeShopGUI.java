/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.coffeeshopgui;

/**
 *
 * @author omaim
 */import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CoffeeShopGUI extends JFrame implements ActionListener {

    JLabel title, qtyLabel, result;
    JComboBox<String> coffeeBox;
    JTextField qtyField;
    JButton billButton;

    public CoffeeShopGUI() {

        setTitle("Coffee Shop Management System");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title = new JLabel("Coffee Shop");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        String coffees[] = {
                "Latte - Rs.500",
                "Cappuccino - Rs.600",
                "Espresso - Rs.450"
        };

        coffeeBox = new JComboBox<>(coffees);

        qtyLabel = new JLabel("Enter Quantity:");
        qtyField = new JTextField(10);

        billButton = new JButton("Generate Bill");
        billButton.addActionListener(this);

        result = new JLabel("");

        add(title);
        add(coffeeBox);
        add(qtyLabel);
        add(qtyField);
        add(billButton);
        add(result);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int quantity = Integer.parseInt(qtyField.getText());

        int price = 0;

        if (coffeeBox.getSelectedIndex() == 0)
            price = 500;
        else if (coffeeBox.getSelectedIndex() == 1)
            price = 600;
        else
            price = 450;

        int total = price * quantity;

        result.setText("Total Bill = Rs. " + total);
    }

    public static void main(String[] args) {
     new CoffeeShopGUI();
    }
}


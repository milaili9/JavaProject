import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Date;

import dao.OrderDAO;
import dao.UserDAO;

public class CustomerPage extends JFrame implements ActionListener {

    private int customerId; 
    
    JLabel titleLabel, productLabel, quantityLabel, dateLabel, addressLabel;
    JComboBox<String> productBox;
    JTextField quantityField, addressField;
    JSpinner dateSpinner;
    JButton submitButton, cancelButton, editButton;
    
    // Modified constructor to accept customer ID
    public CustomerPage(int customerId) {
        this.customerId = customerId;
        initializeUI();
    }
    public CustomerPage() {}
    
    private void initializeUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        titleLabel = new JLabel("Place Order: ");
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        
        JPanel productPanel = new JPanel();
        productLabel = new JLabel("Select Product:");
        productBox = new JComboBox<>(new String[]{"wood", "metal", "plastic"});
        productPanel.add(productLabel);
        productPanel.add(productBox);
        
        JPanel quantityPanel = new JPanel();
        quantityLabel = new JLabel("Quantity (kg):");
        quantityField = new JTextField(10);
        quantityPanel.add(quantityLabel);
        quantityPanel.add(quantityField);
        
        JPanel datePanel = new JPanel();
        dateLabel = new JLabel("Delivery Date:");
        dateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "dd-MM-yyyy");
        dateSpinner.setEditor(dateEditor);
        datePanel.add(dateLabel);
        datePanel.add(dateSpinner);
        
        JPanel addressPanel = new JPanel();
        addressLabel = new JLabel("Address:");
        addressField = new JTextField(15);
        addressPanel.add(addressLabel);
        addressPanel.add(addressField);
        
        JPanel buttons = new JPanel();
        submitButton = new JButton("Submit");
        cancelButton = new JButton("Cancel");
        submitButton.addActionListener(this);
        cancelButton.addActionListener(this);
        buttons.add(submitButton);
        buttons.add(cancelButton);
        
        editButton = new JButton("Edit Profile");
        editButton.addActionListener(this);

        JPanel editPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        editPanel.add(editButton);
        

        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(productPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(quantityPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(datePanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(addressPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(buttons);
        panel.add(Box.createVerticalStrut(10));
        panel.add(editPanel);

        add(panel);

        setTitle("Place Order");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            int productId = productBox.getSelectedIndex() + 1;
            
            String weightText = quantityField.getText();
            String address = addressField.getText();
            Date deliveryDate = (Date) dateSpinner.getValue();

            if (weightText.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            int weight;
            try {
                weight = Integer.parseInt(weightText);
                if (weight <= 0) {
                    JOptionPane.showMessageDialog(this, "Weight must be positive");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid weight");
                return;
            }

            // Use the customerId when creating order
            boolean success = OrderDAO.createOrder(
                    customerId,    
                    productId,
                    weight,
                    address,
                    deliveryDate
            );

            if (success) {
                JOptionPane.showMessageDialog(this, "Order placed successfully");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Order failed");
            }
        }

        if (e.getSource() == cancelButton) {
            dispose();
        }
        if (e.getSource() == editButton) {
            new ProfilePage(this.customerId);
            dispose();
        }
    }
}
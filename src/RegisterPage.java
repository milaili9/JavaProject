import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import dao.UserDAO;

public class RegisterPage extends JFrame implements ActionListener {

    JLabel titleLabel, emailLabel, passwordLabel, phoneLabel, roleLabel, truckRegLabel, truckCapLabel;
    JTextField emailField, phoneField, truckRegField, truckCapField;
    JPasswordField passwordField;
    JRadioButton customerButton, schedulerButton, driverButton;
    ButtonGroup roleGroup;
    JButton registerButton, cancelButton;
    

    public RegisterPage() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        
        titleLabel = new JLabel("Register", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        
        JPanel emailPanel = new JPanel();
        emailLabel = new JLabel("Email:");
        emailField = new JTextField(15);
        emailPanel.add(emailLabel);
        emailPanel.add(emailField);

        
        JPanel passwordPanel = new JPanel();
        passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(15);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(passwordField);

        
        JPanel phonePanel = new JPanel();
        phoneLabel = new JLabel("Phone Number: ");
        phoneField = new JTextField(15);
        phonePanel.add(phoneLabel);
        phonePanel.add(phoneField);

       
        JPanel rolePanel = new JPanel();
        roleLabel = new JLabel("Role:");
        customerButton = new JRadioButton("Customer");
        schedulerButton = new JRadioButton("Scheduler");
        driverButton = new JRadioButton("Driver");
        roleGroup = new ButtonGroup();
        roleGroup.add(customerButton);
        roleGroup.add(schedulerButton);
        roleGroup.add(driverButton);
        rolePanel.add(roleLabel);
        rolePanel.add(customerButton);
        rolePanel.add(schedulerButton);
        rolePanel.add(driverButton);

        
        JPanel truckRegPanel = new JPanel();
        truckRegLabel = new JLabel("Truck Reg No:");
        truckRegField = new JTextField(10);
        truckRegPanel.add(truckRegLabel);
        truckRegPanel.add(truckRegField);

        
        JPanel truckCapPanel = new JPanel();
        truckCapLabel = new JLabel("Truck Capacity (kg):");
        truckCapField = new JTextField(10);
        truckCapPanel.add(truckCapLabel);
        truckCapPanel.add(truckCapField);

      
        JPanel buttonsPanel = new JPanel();
        registerButton = new JButton("Register");
        cancelButton = new JButton("Cancel");
        registerButton.addActionListener(this);
        cancelButton.addActionListener(this);
        buttonsPanel.add(registerButton);
        buttonsPanel.add(cancelButton);

        
        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(emailPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(passwordPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(phonePanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rolePanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(truckRegPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(truckCapPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(buttonsPanel);

    
        add(panel);

        setTitle("RegisterPage");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new RegisterPage();
        
    }
        
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String phone = phoneField.getText();
            String role = customerButton.isSelected() ? "Customer" :
                          schedulerButton.isSelected() ? "Scheduler" :
                          driverButton.isSelected() ? "Driver" : null;
            String truckReg = truckRegField.getText();
            int truckCap = 0;
            if (!truckCapField.getText().isEmpty()) {
                try {
                    truckCap = Integer.parseInt(truckCapField.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid truck capacity");
                    return;
                }
            }

            if (email.isEmpty() || password.isEmpty() || phone.isEmpty() || role == null ||
                (role.equals("Driver") && (truckReg.isEmpty() || truckCap == 0))) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            boolean success = UserDAO.register(email, password, phone, role, truckReg, truckCap);
            if (success) {
                JOptionPane.showMessageDialog(this, "Registration successful");
                new WelcomePage();
                dispose();
            } 
            else {
                JOptionPane.showMessageDialog(this, success);
            }

        } 
        else if (e.getSource() == cancelButton) {
            new WelcomePage();
            dispose();
        }
    }
}

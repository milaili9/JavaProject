import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import dao.UserDAO;

public class LoginPage extends JFrame implements ActionListener {

    JLabel titleLabel, emailLabel, passwordLabel;
    JTextField emailField;
    JPasswordField passwordField;
    JButton loginButton, backButton;

    public LoginPage() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        titleLabel = new JLabel("Login", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        
        JPanel emailPanel = new JPanel();
        emailLabel = new JLabel("Email:");
        emailField = new JTextField(10);
        emailPanel.add(emailLabel);
        emailPanel.add(emailField);

        
        JPanel passwordPanel = new JPanel();
        passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(10);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(passwordField);

        
        JPanel buttons = new JPanel();
        loginButton = new JButton("Login");
        backButton = new JButton("Back");
        loginButton.addActionListener(this);
        backButton.addActionListener(this);
        buttons.add(loginButton);
        buttons.add(backButton);
        

        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(emailPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(passwordPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(buttons);

        add(panel);

        setTitle("LoginPage");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        
    }   
    
    
    public static void main(String[] args) {
        new LoginPage();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            if (UserDAO.login(email, password)) {
                String role = UserDAO.getRole(email);

                switch (role) {
                    case "Customer":
                    	int customerId = UserDAO.getUserIdByEmail(email);
                        new CustomerPage(customerId);
                        break;
                    case "Scheduler":
                    	int schedulerId = UserDAO.getUserIdByEmail(email);
                        new DeliveryList(schedulerId);
                        break;
                    case "Driver":
                    	int driverID = UserDAO.getUserIdByEmail(email);
                        new AssignedRoutes(driverID);
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, "Unknown role");
                        return;
                }
                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Login failed: invalid credentials");
            }

        } else if (e.getSource() == backButton) {
            new WelcomePage();
            dispose();
        }
    }

}


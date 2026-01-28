import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import dao.UserDAO;

public class ProfilePage extends JFrame implements ActionListener {

	JLabel titleLabel, emailLabel, passwordLabel, phoneLabel, roleLabel, truckRegLabel, truckCapLabel;
	JTextField emailField, phoneField, truckRegField, truckCapField;
	JPasswordField passwordField;
	JButton saveButton, cancelButton;
	int userId;
	
	public ProfilePage(int userId) {
		this.userId = userId;

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        titleLabel = new JLabel("My Profile", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        
        JPanel emailPanel = new JPanel();
        emailLabel = new JLabel("Email:");
        emailField = new JTextField(10);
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
        
        JPanel buttons = new JPanel();
        saveButton = new JButton("Save Changes");
        cancelButton = new JButton("Back");
        saveButton.addActionListener(this);
        cancelButton.addActionListener(this);
        buttons.add(saveButton);
        buttons.add(cancelButton);
        
        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(emailPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(passwordPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(phonePanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(truckRegPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(truckCapPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(buttons);


        add(panel);

        setTitle("ProfilePage");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        
    }   
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == saveButton) {

		    int userId = this.userId;
			String email = emailField.getText();
		    String password = new String(passwordField.getPassword());
		    String phone = phoneField.getText();
		    String truckReg = truckRegField.getText();
		    String truckCap = truckCapField.getText();

		    boolean updated = UserDAO.updateProfile(
		            userId,
		            email,
		            password,
		            phone,
		            truckReg,
		            truckCap
		    );

		    if (updated) {
		        JOptionPane.showMessageDialog(this, "Profile updated successfully");
		    } else {
		        JOptionPane.showMessageDialog(this, "Update failed");
		    }
		}

		
		if (e.getSource() == cancelButton) {
	    	new WelcomePage();
	    	dispose();
	    	}	
	    			
	}
}





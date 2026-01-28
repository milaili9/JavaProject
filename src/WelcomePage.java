import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class WelcomePage extends JFrame implements ActionListener {

    JLabel titleLabel, nameBox, sloganLabel;
    JButton loginButton, registerButton;
    

    public WelcomePage() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        titleLabel = new JLabel("Welcome to:", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        nameBox = new JLabel("ESIG DELIVER", JLabel.CENTER);
        nameBox.setBorder(new LineBorder(Color.BLACK, 1));
        nameBox.setAlignmentX(CENTER_ALIGNMENT);

        sloganLabel = new JLabel("Your favourite goods delivery app in France !", JLabel.CENTER);
        sloganLabel.setAlignmentX(CENTER_ALIGNMENT);

        JPanel buttons = new JPanel();
        loginButton = new JButton("Login");
        registerButton = new JButton("Register");
        loginButton.addActionListener(this);
        registerButton.addActionListener(this);
        buttons.add(loginButton);
        buttons.add(registerButton);

        panel.add(Box.createVerticalStrut(60));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nameBox);
        panel.add(Box.createVerticalStrut(10));
        panel.add(sloganLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(buttons);

        add(panel);

        setTitle("WelcomePage");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }


    public static void main(String[] args) {
        new WelcomePage();
    }
    

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            new LoginPage();
            dispose();
        }
        if (e.getSource() == registerButton) {
            new RegisterPage();
            dispose();
        }
    }
}


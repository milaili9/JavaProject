import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import dao.OrderDAO;

public class DeliveryList extends JFrame implements ActionListener {

    JLabel titleLabel, dateLabel, addressLabel;
    JButton deliveriesButton, assignmentsButton, viewButton, backButton, editButton;
    JSpinner dateSpinner;
    JTable table;
    int schedId;

    public DeliveryList(int schedId) {

    	this.schedId = schedId;
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel menuPanel = new JPanel();
        deliveriesButton = new JButton("Deliveries");
        deliveriesButton.setEnabled(false);

        assignmentsButton = new JButton("Assignments");
        assignmentsButton.addActionListener(this);

        menuPanel.add(deliveriesButton);
        menuPanel.add(assignmentsButton);

        titleLabel = new JLabel("Delivery List", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        JPanel datePanel = new JPanel();
        dateLabel = new JLabel("Delivery Date:");
        dateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor =
                new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy");
        dateSpinner.setEditor(dateEditor);

        viewButton = new JButton("View");
        viewButton.addActionListener(this);

        datePanel.add(dateLabel);
        datePanel.add(dateSpinner);
        datePanel.add(viewButton);

        String[] columns = {"Customer", "Products", "Weight","Address"};
        Object[][] data = {};

        table = new JTable(new DefaultTableModel(data, columns));
        JScrollPane tableScroll = new JScrollPane(table);

        backButton = new JButton("Back");
        backButton.setAlignmentX(CENTER_ALIGNMENT);
        backButton.addActionListener(this);
        
        editButton = new JButton("Edit Profile");
        JPanel editPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        editPanel.add(editButton);
        editButton.addActionListener(this);
        

        panel.add(Box.createVerticalStrut(10));
        panel.add(menuPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(datePanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(tableScroll);
        panel.add(Box.createVerticalStrut(10));
        panel.add(backButton);
        panel.add(editPanel);

        add(panel);

        setTitle("DeliveryList");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == assignmentsButton) {
            new RouteAssignment(this.schedId);
            dispose();
        }

        if (e.getSource() == backButton) {
            new WelcomePage();
            dispose();
        }
        if (e.getSource() == viewButton) {

            java.util.Date selected = (java.util.Date) dateSpinner.getValue();
            java.sql.Date sqlDate = new java.sql.Date(selected.getTime());

            String[] columns = {"Customer", "Products", "Weight","Address"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);

            for (Object[] row : OrderDAO.getOrdersByDate(sqlDate)) {
                model.addRow(row);
            }

            table.setModel(model);
        }
        
        if (e.getSource() == editButton) {
            new ProfilePage(this.schedId);
            dispose();
        }

    }
}
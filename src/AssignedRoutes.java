import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.LineBorder;
import dao.OrderDAO;
import dao.UserDAO;

public class AssignedRoutes extends JFrame implements ActionListener {

    JLabel titleLabel;
    JPanel ordersPanel, southPanel;
    int driverId; // currently logged-in driver
    JButton editButton, viewCompletedMissionsButton;;

    public AssignedRoutes(int driverId) {
        this.driverId = driverId;

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        titleLabel = new JLabel("Assigned Routes", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        ordersPanel = new JPanel();
        ordersPanel.setLayout(new BoxLayout(ordersPanel, BoxLayout.Y_AXIS));
        
        editButton = new JButton("Edit Profile");
        JPanel editPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        editPanel.add(editButton);
        editPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, editPanel.getPreferredSize().height));
        editButton.addActionListener(this);
        
        viewCompletedMissionsButton = new JButton("Completed Missions");
        viewCompletedMissionsButton.addActionListener(this);
        southPanel = new JPanel();
        southPanel.add(viewCompletedMissionsButton);
              
        
        panel.add(Box.createVerticalStrut(10));
        panel.add(editPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(ordersPanel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(southPanel);
      
        add(panel);

        setTitle("AssignedRoutes");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        loadOrders(); // populate orders for this driver

        setVisible(true);
    }

    private void loadOrders() {
        ordersPanel.removeAll(); // clear previous orders

        List<Object[]> orders = OrderDAO.getOrdersByDriver(driverId);

        for (Object[] order : orders) {
            JPanel orderPanel = new JPanel();
            orderPanel.setLayout(new BoxLayout(orderPanel, BoxLayout.Y_AXIS));
            orderPanel.setBorder(new LineBorder(Color.BLACK));
            orderPanel.setMaximumSize(new Dimension(500, 120));

            orderPanel.add(new JLabel("Customer ID: " + order[0]));
            orderPanel.add(new JLabel("Product: " + order[1]));
            orderPanel.add(new JLabel("Weight: " + order[2]));
            orderPanel.add(new JLabel("Address: " + order[3]));
            orderPanel.add(new JLabel((String) order[4])); // driverText

            JButton completeButton = new JButton("Mark as Completed");
            int orderId = (int) order[5];
            completeButton.addActionListener(e -> {
                if (OrderDAO.completeOrder(orderId)) {
                    JOptionPane.showMessageDialog(this, "Order " + orderId + " completed");
                    loadOrders(); // refresh panel
                }
            });

            orderPanel.add(Box.createVerticalStrut(5));
            orderPanel.add(completeButton);
            ordersPanel.add(Box.createVerticalStrut(10));
            ordersPanel.add(orderPanel);
           
                      
        }
       
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	if (e.getSource() == editButton) {
            new ProfilePage(this.driverId);
            dispose();
        }
    	if (e.getSource() == viewCompletedMissionsButton) {
    		new CompletedRoutes(this.driverId);
    		dispose();
    	}
}
    
}

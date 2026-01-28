import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.LineBorder;
import dao.OrderDAO;

public class CompletedRoutes extends JFrame implements ActionListener {

    JLabel titleLabel;
    JPanel ordersPanel, southPanel;
    JButton backButton;
    int driverId;

    public CompletedRoutes(int driverId) {
        this.driverId = driverId;

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        titleLabel = new JLabel("Completed Routes", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Orders panel to list completed orders
        ordersPanel = new JPanel();
        ordersPanel.setLayout(new BoxLayout(ordersPanel, BoxLayout.Y_AXIS));

        // Back button in bottom panel
        backButton = new JButton("Back");
        backButton.addActionListener(this);
        southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.add(backButton);
        southPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, southPanel.getPreferredSize().height));

        // Add components to main panel
        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(ordersPanel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(southPanel);

        add(panel);

        setTitle("CompletedRoutes");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        loadOrders(); // populate completed orders

        setVisible(true);
    }

    private void loadOrders() {
        ordersPanel.removeAll(); // clear previous entries

        // Get completed orders for this driver
        List<Object[]> orders = OrderDAO.getCompletedOrdersByDriver(driverId);

        for (Object[] order : orders) {
            JPanel orderPanel = new JPanel();
            orderPanel.setLayout(new BoxLayout(orderPanel, BoxLayout.Y_AXIS));
            orderPanel.setBorder(new LineBorder(Color.BLACK));
            orderPanel.setMaximumSize(new Dimension(500, 80));

            orderPanel.add(new JLabel("Customer ID: " + order[0]));
            orderPanel.add(new JLabel("Address: " + order[1]));
            orderPanel.add(new JLabel("Order ID: " + order[2]));

            ordersPanel.add(Box.createVerticalStrut(10));
            ordersPanel.add(orderPanel);
        }

        ordersPanel.revalidate();
        ordersPanel.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            new AssignedRoutes(this.driverId);
            dispose();
        }
    }
}
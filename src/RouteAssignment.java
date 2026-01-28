import java.awt.*;
import java.awt.event.*;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import dao.UserDAO;
import dao.OrderDAO;

public class RouteAssignment extends JFrame implements ActionListener {

    JLabel titleLabel, driverLabel, warehouseLabel;
    JButton deliveriesButton, assignmentsButton, closeButton, assignButton;
    JComboBox<String> driverBox, warehouseBox;
    JTable table;
    int schedId;

    public RouteAssignment(int schedId) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        this.schedId = schedId;

        
        JPanel menuPanel = new JPanel();
        deliveriesButton = new JButton("Deliveries");
        assignmentsButton = new JButton("Assignments");
        assignmentsButton.setEnabled(false);

        deliveriesButton.addActionListener(this);
        assignmentsButton.addActionListener(this);

        menuPanel.add(deliveriesButton);
        menuPanel.add(assignmentsButton);

        titleLabel = new JLabel("Route Assignment", JLabel.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        JPanel driverPanel = new JPanel();
        driverLabel = new JLabel("Select Driver:");
        driverBox = new JComboBox<>();
        List<Object[]> drivers = UserDAO.getDrivers();
        for (Object[] row : drivers) {
            driverBox.addItem(row[0].toString());
        }

        assignButton = new JButton("Assign Driver");
        assignButton.addActionListener(this);

        driverPanel.add(driverLabel);
        driverPanel.add(driverBox);
        driverPanel.add(assignButton); 

        JPanel warehousePanel = new JPanel();
        warehouseLabel = new JLabel("Select Warehouse:");
        warehouseBox = new JComboBox<>(new String[]{"Warehouse 1", "Warehouse 2"});
        warehousePanel.add(warehouseLabel);
        warehousePanel.add(warehouseBox);
        

        String[] columns = {"Select", "Customer", "Products", "Weight", "Address","Driver ID","OrderID"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) return Boolean.class;
                return super.getColumnClass(columnIndex);
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0;
            }
        };

        for (Object[] row : OrderDAO.getOrders()) {
            Object[] newRow = new Object[row.length + 1];
            newRow[0] = false;
            System.arraycopy(row, 0, newRow, 1, row.length);
            model.addRow(newRow);
        }

        table = new JTable(model);
        table.removeColumn(table.getColumn("OrderID"));
        JScrollPane tableScroll = new JScrollPane(table);

        closeButton = new JButton("Close");
        closeButton.setAlignmentX(CENTER_ALIGNMENT);
        closeButton.addActionListener(this);
        

        panel.add(Box.createVerticalStrut(10));
        panel.add(menuPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(driverPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(warehousePanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(tableScroll);
        panel.add(Box.createVerticalStrut(20));
        panel.add(closeButton);

        add(panel);

        setTitle("RouteAssignment");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == deliveriesButton) {
            new DeliveryList(this.schedId);
            dispose();
        }

        if (e.getSource() == closeButton) {
        	new WelcomePage();
            dispose();
        }
        
        if (e.getSource() == assignButton) {
        	String driverSelected = driverBox.getSelectedItem().toString();
            int driverId = Integer.parseInt(driverSelected.replace("Driver ","")); 

            DefaultTableModel model = (DefaultTableModel) table.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                Boolean selected = (Boolean) model.getValueAt(i, 0); 
                if (selected != null && selected) {
                    int orderId = (int) model.getValueAt(i, model.getColumnCount() - 1); 
                    OrderDAO.assignDriver(orderId, driverId); 
                    model.setValueAt("Driver " + driverId, i, 5); 
                }
            }
            JOptionPane.showMessageDialog(this, "Driver assigned to selected orders.");
        }
    }
}

package ui;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.FoodOrder;
import service.OrderService;

public class FoodOrderGUI extends JFrame {
    private OrderService service = new OrderService();
    private JTextField txtId, txtCustomer, txtQty;
    private JComboBox<String> cmbFood;
    private JLabel lblTotal, lblPreparing, lblReady;
    private DefaultTableModel tableModel;
    private JTable table;
    private Map<String, Double> menuPrices = new HashMap<>();

    public FoodOrderGUI() {
        setTitle("Food Order & Kitchen Queue System - Lamiya Akter (252-35-249)");
        setSize(1050, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 247, 250));

        menuPrices.put("Chicken Burger", 220.0);
        menuPrices.put("Beef Shawarma", 250.0);
        menuPrices.put("Chicken Momo", 180.0);
        menuPrices.put("Fried Rice", 200.0);
        menuPrices.put("Cold Coffee", 140.0);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(14, 20, 14, 20));
        JLabel title = new JLabel("Food Order & Kitchen Queue Manager");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        JLabel sub = new JLabel("JAVA OOP / LAB FINAL | LAMIYA AKTER (252-35-249)");
        sub.setFont(new Font("Segoe UI", Font.BOLD, 11));
        sub.setForeground(Color.GRAY);
        header.add(title, BorderLayout.WEST);
        header.add(sub, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Left Panel (Form)
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setPreferredSize(new Dimension(290, 0));
        leftPanel.setBorder(new EmptyBorder(15, 18, 15, 18));

        JLabel formTitle = new JLabel("Order Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        leftPanel.add(formTitle);
        leftPanel.add(Box.createVerticalStrut(12));

        txtId = addInput(leftPanel, "Order ID (e.g., ORD-105):");
        txtCustomer = addInput(leftPanel, "Customer Name:");

        leftPanel.add(new JLabel("Food Item:"));
        cmbFood = new JComboBox<>(menuPrices.keySet().toArray(new String[0]));
        cmbFood.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        leftPanel.add(cmbFood);
        leftPanel.add(Box.createVerticalStrut(10));

        txtQty = addInput(leftPanel, "Quantity:");

        JPanel btnGrid = new JPanel(new GridLayout(4, 2, 8, 8));
        btnGrid.setBackground(Color.WHITE);
        btnGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 155));

        JButton btnAdd = makeBtn("Add Order", new Color(30, 30, 30), Color.WHITE);
        JButton btnUpdate = makeBtn("Update", new Color(235, 238, 242), Color.BLACK);
        JButton btnSearch = makeBtn("Search", new Color(235, 238, 242), Color.BLACK);
        JButton btnDelete = makeBtn("Delete", new Color(255, 230, 230), new Color(180, 30, 30));
        JButton btnReady = makeBtn("Mark Ready", new Color(220, 245, 225), new Color(20, 110, 45));
        JButton btnDelivered = makeBtn("Delivered", new Color(225, 235, 255), new Color(30, 70, 160));
        JButton btnClear = makeBtn("Clear Fields", Color.WHITE, Color.DARK_GRAY);

        btnGrid.add(btnAdd);
        btnGrid.add(btnUpdate);
        btnGrid.add(btnSearch);
        btnGrid.add(btnDelete);
        btnGrid.add(btnReady);
        btnGrid.add(btnDelivered);
        btnGrid.add(btnClear);

        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(btnGrid);
        add(leftPanel, BorderLayout.WEST);

        // Right Panel (Summary Cards + Table)
        JPanel rightPanel = new JPanel(new BorderLayout(10, 12));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(new EmptyBorder(15, 18, 15, 18));

        JPanel cards = new JPanel(new GridLayout(1, 3, 12, 0));
        cards.setBackground(Color.WHITE);
        lblTotal = createCard(cards, "Total Orders", new Color(232, 236, 252));
        lblPreparing = createCard(cards, "Preparing", new Color(253, 236, 222));
        lblReady = createCard(cards, "Ready to Serve", new Color(225, 244, 228));
        rightPanel.add(cards, BorderLayout.NORTH);

        String[] cols = {"Order ID", "Customer", "Food Item", "Qty", "Total (BDT)", "Status"};
        tableModel = new DefaultTableModel(cols, 0);
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        rightPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel footer = new JLabel("  Kitchen Rule: Orders marked 'Ready' can be handed over to customers immediately.");
        footer.setOpaque(true);
        footer.setBackground(new Color(232, 245, 233));
        footer.setPreferredSize(new Dimension(0, 34));
        rightPanel.add(footer, BorderLayout.SOUTH);

        add(rightPanel, BorderLayout.CENTER);

        // Button Actions
        btnAdd.addActionListener(e -> addOrder());
        btnUpdate.addActionListener(e -> updateOrder());
        btnSearch.addActionListener(e -> searchOrder());
        btnDelete.addActionListener(e -> deleteOrder());
        btnReady.addActionListener(e -> changeStatus("Ready"));
        btnDelivered.addActionListener(e -> changeStatus("Delivered"));
        btnClear.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtCustomer.setText(tableModel.getValueAt(row, 1).toString());
                cmbFood.setSelectedItem(tableModel.getValueAt(row, 2).toString());
                txtQty.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        refreshTable();
    }

    private JTextField addInput(JPanel p, String label) {
        JLabel l = new JLabel(label);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(l);
        JTextField tf = new JTextField();
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        p.add(tf);
        p.add(Box.createVerticalStrut(10));
        return tf;
    }

    private JButton makeBtn(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return b;
    }

    private JLabel createCard(JPanel parent, String title, Color bg) {
        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(bg);
        card.setBorder(new EmptyBorder(10, 14, 10, 14));
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JLabel val = new JLabel("0");
        val.setFont(new Font("Segoe UI", Font.BOLD, 24));
        card.add(t);
        card.add(val);
        parent.add(card);
        return val;
    }

    private void addOrder() {
        try {
            String id = txtId.getText().trim();
            String cust = txtCustomer.getText().trim();
            String food = cmbFood.getSelectedItem().toString();
            int qty = Integer.parseInt(txtQty.getText().trim());
            if (id.isEmpty() || cust.isEmpty() || qty <= 0) {
                JOptionPane.showMessageDialog(this, "Enter valid Order ID, Customer Name, and Quantity!");
                return;
            }
            double price = menuPrices.get(food);
            if (!service.addOrder(new FoodOrder(id, cust, food, qty, price, "Preparing"))) {
                JOptionPane.showMessageDialog(this, "Order ID already exists!");
                return;
            }
            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a valid number!");
        }
    }

    private void updateOrder() {
        try {
            String id = txtId.getText().trim();
            String cust = txtCustomer.getText().trim();
            String food = cmbFood.getSelectedItem().toString();
            int qty = Integer.parseInt(txtQty.getText().trim());
            if (service.updateOrder(id, cust, food, qty, menuPrices.get(food))) {
                refreshTable();
                JOptionPane.showMessageDialog(this, "Order updated!");
            } else {
                JOptionPane.showMessageDialog(this, "Order ID not found!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Select an order or enter valid numbers!");
        }
    }

    private void searchOrder() {
        FoodOrder o = service.findById(txtId.getText());
        if (o != null) {
            txtCustomer.setText(o.getCustomerName());
            cmbFood.setSelectedItem(o.getFoodItem());
            txtQty.setText(String.valueOf(o.getQuantity()));
            JOptionPane.showMessageDialog(this, "Found: " + o.getCustomerName() + " - " + o.getFoodItem() + " (" + o.getStatus() + ")");
        } else {
            JOptionPane.showMessageDialog(this, "Order not found!");
        }
    }

    private void deleteOrder() {
        if (service.deleteOrder(txtId.getText())) {
            refreshTable();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Enter valid Order ID to delete!");
        }
    }

    private void changeStatus(String status) {
        if (service.updateStatus(txtId.getText(), status)) {
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Select an order first!");
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtCustomer.setText("");
        txtQty.setText("");
        cmbFood.setSelectedIndex(0);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (FoodOrder o : service.getAllOrders()) {
            tableModel.addRow(new Object[]{
                o.getOrderId(), o.getCustomerName(), o.getFoodItem(),
                o.getQuantity(), o.calculateTotal(), o.getStatus()
            });
        }
        lblTotal.setText(String.valueOf(service.getAllOrders().size()));
        lblPreparing.setText(String.valueOf(service.countByStatus("Preparing")));
        lblReady.setText(String.valueOf(service.countByStatus("Ready")));
    }
}
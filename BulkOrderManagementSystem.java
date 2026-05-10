
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

class BulkOrder {
    int orderId;
    String customerName;
    String productName;
    int quantity;

    BulkOrder(int orderId, String customerName, String productName, int quantity) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.productName = productName;
        this.quantity = quantity;
    }

    public String getDetails() {
        return "Order ID: " + orderId +
                "\nCustomer Name: " + customerName +
                "\nProduct Name: " + productName +
                "\nQuantity: " + quantity +
                "\n\nOrder placed successfully!";
    }
}

public class BulkOrderManagementSystem extends JFrame implements ActionListener {

    JLabel title, l1, l2, l3, l4;
    JTextField t1, t2, t3, t4;
    JButton b1;
    JTextArea area;
    JPanel panel;

    BulkOrderManagementSystem() {

        setTitle("Bulk Order Management System");
        setSize(650, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(null);

        // Main Panel
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(40, 30, 550, 500);
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(new Color(210, 210, 210), 2, true));
        add(panel);

        // Title
        title = new JLabel("Bulk Order Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(52, 73, 94));
        title.setBounds(120, 20, 350, 40);
        panel.add(title);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 16);
        Font textFont = new Font("Segoe UI", Font.PLAIN, 15);

        // Labels and Textfields
        l1 = new JLabel("Order ID");
        l1.setFont(labelFont);
        l1.setBounds(60, 90, 150, 30);
        panel.add(l1);

        t1 = new JTextField();
        t1.setFont(textFont);
        t1.setBounds(220, 90, 220, 35);
        panel.add(t1);

        l2 = new JLabel("Customer Name");
        l2.setFont(labelFont);
        l2.setBounds(60, 150, 150, 30);
        panel.add(l2);

        t2 = new JTextField();
        t2.setFont(textFont);
        t2.setBounds(220, 150, 220, 35);
        panel.add(t2);

        l3 = new JLabel("Product Name");
        l3.setFont(labelFont);
        l3.setBounds(60, 210, 150, 30);
        panel.add(l3);

        t3 = new JTextField();
        t3.setFont(textFont);
        t3.setBounds(220, 210, 220, 35);
        panel.add(t3);

        l4 = new JLabel("Quantity");
        l4.setFont(labelFont);
        l4.setBounds(60, 270, 150, 30);
        panel.add(l4);

        t4 = new JTextField();
        t4.setFont(textFont);
        t4.setBounds(220, 270, 220, 35);
        panel.add(t4);

        // Button
        b1 = new JButton("Place Order");
        b1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        b1.setBackground(new Color(52, 152, 219));
        b1.setForeground(Color.WHITE);
        b1.setFocusPainted(false);
        b1.setBorder(new EmptyBorder(10, 20, 10, 20));
        b1.setBounds(180, 340, 180, 45);
        panel.add(b1);

        // Output Area
        area = new JTextArea();
        area.setFont(new Font("Consolas", Font.PLAIN, 15));
        area.setEditable(false);
        area.setBackground(new Color(248, 249, 250));
        area.setBorder(new LineBorder(new Color(220, 220, 220)));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(60, 410, 380, 60);
        panel.add(scroll);

        b1.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int id = Integer.parseInt(t1.getText());
            String cname = t2.getText();
            String pname = t3.getText();
            int qty = Integer.parseInt(t4.getText());

            BulkOrder order = new BulkOrder(id, cname, pname, qty);

            area.setText(order.getDetails());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid details!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new BulkOrderManagementSystem();
    }
}

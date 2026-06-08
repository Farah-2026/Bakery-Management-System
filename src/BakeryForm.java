import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BakeryForm extends JFrame {
    // GUI Components
    private JComboBox<BakeryItem> itemComboBox;
    private JTextField quantityField;
    private JButton addButton;
    private JTable orderTable;
    private JLabel totalBillLabel;
    private JTextArea receiptArea;
    private JButton generateReceiptButton;

    // Logic Variables
    private DefaultTableModel tableModel;
    private double totalBill = 0.0;
    private ArrayList<String> cartItems = new ArrayList<>();

    public BakeryForm() {
        // Window Configuration
        setTitle("Bakery Management System");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ---- TOP PANEL (Inputs) ----
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));

        topPanel.add(new JLabel("Select Item:"));
        itemComboBox = new JComboBox<>();
        loadBakeryItems();
        topPanel.add(itemComboBox);

        topPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField(5);
        topPanel.add(quantityField);

        addButton = new JButton("Add to Cart");
        topPanel.add(addButton);

        // ---- CENTER PANEL (Table) ----
        String[] columns = {"Item Name", "Price per Unit", "Quantity", "Total Price"};
        tableModel = new DefaultTableModel(columns, 0);
        orderTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(orderTable);

        // ---- RIGHT PANEL (Receipt & Bill) ----
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Receipt"));

        receiptArea = new JTextArea(15, 25);
        receiptArea.setEditable(false);
        JScrollPane receiptScrollPane = new JScrollPane(receiptArea);
        rightPanel.add(receiptScrollPane, BorderLayout.CENTER);

        JPanel billAndReceiptPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        totalBillLabel = new JLabel("Total Bill: Rs. 0.0", SwingConstants.CENTER);
        totalBillLabel.setFont(new Font("Arial", Font.BOLD, 14));
        generateReceiptButton = new JButton("Generate Receipt");

        billAndReceiptPanel.add(totalBillLabel);
        billAndReceiptPanel.add(generateReceiptButton);
        rightPanel.add(billAndReceiptPanel, BorderLayout.SOUTH);

        // Window mein saare panels add karna
        add(topPanel, BorderLayout.NORTH);
        add(tableScrollPane, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        // ---- EVENT HANDLING (Listeners) ----
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addItemToCart();
            }
        });

        generateReceiptButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                printReceipt();
            }
        });
    }

    private void loadBakeryItems() {
        itemComboBox.addItem(new BakeryItem("Chocolate Cake", 1200));
        itemComboBox.addItem(new BakeryItem("Fudge Pastry", 150));
        itemComboBox.addItem(new BakeryItem("Butter Cookies (1KG)", 600));
        itemComboBox.addItem(new BakeryItem("Chicken Patties", 80));
    }

    private void addItemToCart() {
        try {
            BakeryItem selectedItem = (BakeryItem) itemComboBox.getSelectedItem();
            String quantityText = quantityField.getText().trim();

            if (quantityText.isEmpty()) {
                throw new InvalidQuantityException("Please enter a quantity!");
            }

            int quantity = Integer.parseInt(quantityText);

            if (quantity <= 0) {
                throw new InvalidQuantityException("Quantity must be greater than 0!");
            }

            double itemTotal = selectedItem.getPrice() * quantity;
            totalBill += itemTotal;

            Object[] rowData = {selectedItem.getName(), "Rs. " + selectedItem.getPrice(), quantity, "Rs. " + itemTotal};
            tableModel.addRow(rowData);

            cartItems.add(selectedItem.getName() + " x" + quantity + " = Rs. " + itemTotal);
            totalBillLabel.setText("Total Bill: Rs. " + totalBill);
            quantityField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for quantity!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidQuantityException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void printReceipt() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty! Add some items first.", "Receipt Error", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder receipt = new StringBuilder();
        receipt.append("====== BAKERY MANAGEMENT SYSTEM ======\n\n");
        for (String item : cartItems) {
            receipt.append(item).append("\n");
        }
        receipt.append("\n--------------------------------------\n");
        receipt.append("Grand Total: Rs. ").append(totalBill).append("\n");
        receipt.append("======================================\n");
        receipt.append("Thank you for shopping with us!");

        receiptArea.setText(receipt.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new BakeryForm().setVisible(true);
            }
        });
    }
}

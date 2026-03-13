package midterm;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JCheckBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.Color;

public class labact extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JCheckBox chkEspresso, chkAmericano, chkCroissant;
	private JCheckBox chkStudent, chkSenior;
	private JTextField txtEspresso, txtAmericano, txtCroissant, txtCash;
	private JTextArea receiptArea;

	int receiptNumber = 1;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					labact frame = new labact();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public labact() {
		setTitle("Cafe Ordering System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 500);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(217, 153, 55));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitle = new JLabel("Cafe Ordering System");
		lblTitle.setForeground(new Color(255, 255, 255));
		lblTitle.setBounds(356, 10, 320, 40);
		lblTitle.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 23));
		contentPane.add(lblTitle);

		JLabel lblQty = new JLabel("Quantity:");
		lblQty.setForeground(new Color(255, 255, 255));
		lblQty.setFont(new Font("Georgia", Font.BOLD, 11));
		lblQty.setBounds(200, 39, 80, 20);
		contentPane.add(lblQty);

		// Espresso
		chkEspresso = new JCheckBox("Espresso - 100");
		chkEspresso.setBackground(new Color(255, 255, 255));
		chkEspresso.setForeground(new Color(45, 12, 5));
		chkEspresso.setFont(new Font("Georgia", Font.BOLD, 10));
		chkEspresso.setBounds(30, 60, 150, 25);
		contentPane.add(chkEspresso);

		txtEspresso = new JTextField();
		txtEspresso.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtEspresso.setBounds(200, 60, 80, 25);
		contentPane.add(txtEspresso);
		txtEspresso.setColumns(10);

		// Americano
		chkAmericano = new JCheckBox("Americano - 120");
		chkAmericano.setForeground(new Color(45, 12, 5));
		chkAmericano.setBackground(new Color(255, 255, 255));
		chkAmericano.setFont(new Font("Georgia", Font.BOLD, 10));
		chkAmericano.setBounds(30, 100, 150, 25);
		contentPane.add(chkAmericano);

		txtAmericano = new JTextField();
		txtAmericano.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtAmericano.setBounds(200, 100, 80, 25);
		contentPane.add(txtAmericano);
		txtAmericano.setColumns(10);

		// Croissant
		chkCroissant = new JCheckBox("Croissant - 90");
		chkCroissant.setBackground(new Color(255, 255, 255));
		chkCroissant.setForeground(new Color(45, 12, 5));
		chkCroissant.setFont(new Font("Georgia", Font.BOLD, 10));
		chkCroissant.setBounds(30, 140, 150, 25);
		contentPane.add(chkCroissant);

		txtCroissant = new JTextField();
		txtCroissant.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCroissant.setBounds(200, 140, 80, 25);
		contentPane.add(txtCroissant);
		txtCroissant.setColumns(10);

		// Discounts
		JLabel lblDiscount = new JLabel("Discount:");
		lblDiscount.setForeground(new Color(255, 255, 255));
		lblDiscount.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 11));
		lblDiscount.setBounds(30, 190, 100, 25);
		contentPane.add(lblDiscount);

		chkStudent = new JCheckBox("Student 10%");
		chkStudent.setBackground(new Color(255, 255, 255));
		chkStudent.setForeground(new Color(45, 12, 5));
		chkStudent.setFont(new Font("Georgia", Font.BOLD, 10));
		chkStudent.setBounds(30, 220, 120, 25);
		contentPane.add(chkStudent);

		chkSenior = new JCheckBox("Senior 20%");
		chkSenior.setForeground(new Color(45, 12, 5));
		chkSenior.setBackground(new Color(255, 255, 255));
		chkSenior.setFont(new Font("Georgia", Font.BOLD, 10));
		chkSenior.setBounds(160, 220, 120, 25);
		contentPane.add(chkSenior);

		// Cash
		JLabel lblCash = new JLabel("Cash:");
		lblCash.setForeground(new Color(255, 255, 255));
		lblCash.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 11));
		lblCash.setBounds(117, 260, 100, 25);
		contentPane.add(lblCash);

		txtCash = new JTextField();
		txtCash.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCash.setBounds(160, 260, 120, 25);
		contentPane.add(txtCash);
		txtCash.setColumns(10);

		// Buttons
		JButton btnCompute = new JButton("Compute");
		btnCompute.setBackground(new Color(255, 255, 255));
		btnCompute.setForeground(new Color(0, 0, 0));
		btnCompute.setFont(new Font("Georgia", Font.BOLD, 10));
		btnCompute.setBounds(50, 310, 100, 30);
		contentPane.add(btnCompute);

		JButton btnClear = new JButton("Clear");
		btnClear.setForeground(new Color(45, 12, 5));
		btnClear.setBackground(new Color(255, 255, 255));
		btnClear.setFont(new Font("Georgia", Font.BOLD, 10));
		btnClear.setBounds(160, 310, 100, 30);
		contentPane.add(btnClear);

		JButton btnPlaceOrder = new JButton("Place Order");
		btnPlaceOrder.setForeground(new Color(45, 12, 5));
		btnPlaceOrder.setBackground(new Color(255, 255, 255));
		btnPlaceOrder.setFont(new Font("Georgia", Font.BOLD, 10));
		btnPlaceOrder.setBounds(97, 360, 120, 30);
		contentPane.add(btnPlaceOrder);

		// Receipt Area
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(330, 60, 320, 330);
		contentPane.add(scrollPane);

		receiptArea = new JTextArea();
		receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		scrollPane.setViewportView(receiptArea);
		
		JLabel lblProducts = new JLabel("Products:");
		lblProducts.setForeground(Color.WHITE);
		lblProducts.setFont(new Font("Georgia", Font.BOLD, 11));
		lblProducts.setBounds(30, 39, 80, 20);
		contentPane.add(lblProducts);

		// Compute Button
		btnCompute.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				computeOrder(false);
			}
		});

		// Place Order Button
		btnPlaceOrder.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				computeOrder(true);
			}
		});

		// Clear Button
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearOrder();
			}
		});
	}

	public void computeOrder(boolean placed) {
		double subtotal = 0;
		double discount = 0;
		double total = 0;
		double cash = 0;
		double change = 0;

		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter format = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
		String dateTime = now.format(format);

		String receipt = "==============================\n";
		receipt += "        CAFE RECEIPT\n";
		receipt += "==============================\n";
		receipt += "Receipt No: " + receiptNumber + "\n";
		receipt += "Date/Time : " + dateTime + "\n";
		receipt += "------------------------------\n";

		try {
			boolean hasItem = false;

			if (chkEspresso.isSelected()) {
				int qty = Integer.parseInt(txtEspresso.getText());
				double itemTotal = qty * 100;
				subtotal += itemTotal;
				receipt += "Espresso x " + qty + "   = " + itemTotal + "\n";
				hasItem = true;
			}

			if (chkAmericano.isSelected()) {
				int qty = Integer.parseInt(txtAmericano.getText());
				double itemTotal = qty * 120;
				subtotal += itemTotal;
				receipt += "Americano x " + qty + "  = " + itemTotal + "\n";
				hasItem = true;
			}

			if (chkCroissant.isSelected()) {
				int qty = Integer.parseInt(txtCroissant.getText());
				double itemTotal = qty * 90;
				subtotal += itemTotal;
				receipt += "Croissant x " + qty + "  = " + itemTotal + "\n";
				hasItem = true;
			}

			if (!hasItem) {
				receiptArea.setText("Please select at least one item.");
				return;
			}

			if (chkStudent.isSelected() && chkSenior.isSelected()) {
				receiptArea.setText("Please select only one discount.");
				return;
			}

			if (chkStudent.isSelected()) {
				discount = subtotal * 0.10;
			} else if (chkSenior.isSelected()) {
				discount = subtotal * 0.20;
			}

			total = subtotal - discount;

			if (txtCash.getText().equals("")) {
				receipt += "------------------------------\n";
				receipt += "Subtotal  : " + subtotal + "\n";
				receipt += "Discount  : " + discount + "\n";
				receipt += "Total     : " + total + "\n";
				receipt += "------------------------------\n";
				receipt += "Enter cash to compute change.";
				receiptArea.setText(receipt);
				return;
			}

			cash = Double.parseDouble(txtCash.getText());

			if (cash < total) {
				receiptArea.setText("Not enough cash.");
				return;
			}

			change = cash - total;

			receipt += "------------------------------\n";
			receipt += "Subtotal  : " + subtotal + "\n";
			receipt += "Discount  : " + discount + "\n";
			receipt += "Total     : " + total + "\n";
			receipt += "Cash      : " + cash + "\n";
			receipt += "Change    : " + change + "\n";
			receipt += "------------------------------\n";

			if (placed) {
				receipt += "Order Placed Successfully!\n";
				receiptNumber++;
			} else {
				receipt += "Order Computed Only\n";
			}

			receiptArea.setText(receipt);

		} catch (NumberFormatException ex) {
			receiptArea.setText("Please enter valid numbers only.");
		}
	}

	public void clearOrder() {
		chkEspresso.setSelected(false);
		chkAmericano.setSelected(false);
		chkCroissant.setSelected(false);
		chkStudent.setSelected(false);
		chkSenior.setSelected(false);

		txtEspresso.setText("");
		txtAmericano.setText("");
		txtCroissant.setText("");
		txtCash.setText("");

		receiptArea.setText("");
	}
}
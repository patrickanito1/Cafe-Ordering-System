package midterm;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class labact extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JCheckBox chkEspresso, chkAmericano, chkCappuccino, chkCaramelMacchiato, chkMocha;
	private JCheckBox chkHotChocolate, chkMatchaLatte, chkStrawberryMilk, chkFreshLemonade;
	private JCheckBox chkCroissant, chkChocolateCroissant, chkBlueberryMuffin, chkBananaBread, chkCinnamonRoll;
	private JCheckBox chkCheesecake, chkChocolateCake, chkBrownies, chkDonut, chkIceCream;
	private JCheckBox chkExtraShotEspresso, chkExtraSyrup, chkWhippedCream, chkExtraIce, chkLargeSize;
	private JCheckBox chkStudent, chkSenior;

	private JTextField txtEspresso, txtAmericano, txtCappuccino, txtCaramelMacchiato, txtMocha;
	private JTextField txtHotChocolate, txtMatchaLatte, txtStrawberryMilk, txtFreshLemonade;
	private JTextField txtCroissant, txtChocolateCroissant, txtBlueberryMuffin, txtBananaBread, txtCinnamonRoll;
	private JTextField txtCheesecake, txtChocolateCake, txtBrownies, txtDonut, txtIceCream;
	private JTextField txtExtraShotEspresso, txtExtraSyrup, txtWhippedCream, txtExtraIce, txtLargeSize;
	private JTextField txtCash;

	private JTextArea receiptArea;

	private int receiptNumber = 1;

	double priceEspresso = 100;
	double priceAmericano = 120;
	double priceCappuccino = 150;
	double priceCaramelMacchiato = 170;
	double priceMocha = 160;

	double priceHotChocolate = 130;
	double priceMatchaLatte = 140;
	double priceStrawberryMilk = 135;
	double priceFreshLemonade = 125;

	double priceCroissant = 90;
	double priceChocolateCroissant = 110;
	double priceBlueberryMuffin = 95;
	double priceBananaBread = 85;
	double priceCinnamonRoll = 100;

	double priceCheesecake = 120;
	double priceChocolateCake = 125;
	double priceBrownies = 80;
	double priceDonut = 70;
	double priceIceCream = 95;

	double priceExtraShotEspresso = 30;
	double priceExtraSyrup = 20;
	double priceWhippedCream = 25;
	double priceExtraIce = 10;
	double priceLargeSize = 40;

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
		setBounds(100, 100, 1000, 720);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(217, 153, 55));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitle = new JLabel("Cafe Ordering System");
		lblTitle.setForeground(new Color(255, 255, 255));
		lblTitle.setBounds(350, 10, 320, 40);
		lblTitle.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 23));
		contentPane.add(lblTitle);

		JLabel lblQtyLeft = new JLabel("Qty:");
		lblQtyLeft.setForeground(Color.WHITE);
		lblQtyLeft.setFont(new Font("Georgia", Font.BOLD, 11));
		lblQtyLeft.setBounds(275, 45, 50, 20);
		contentPane.add(lblQtyLeft);

		JLabel lblQtyRight = new JLabel("Qty:");
		lblQtyRight.setForeground(Color.WHITE);
		lblQtyRight.setFont(new Font("Georgia", Font.BOLD, 11));
		lblQtyRight.setBounds(670, 45, 50, 20);
		contentPane.add(lblQtyRight);

		JLabel lblCoffee = new JLabel("Coffee:");
		lblCoffee.setForeground(Color.WHITE);
		lblCoffee.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 12));
		lblCoffee.setBounds(30, 50, 100, 20);
		contentPane.add(lblCoffee);

		chkEspresso = new JCheckBox("Espresso - 100");
		chkEspresso.setBackground(Color.WHITE);
		chkEspresso.setForeground(new Color(45, 12, 5));
		chkEspresso.setFont(new Font("Georgia", Font.BOLD, 10));
		chkEspresso.setBounds(30, 75, 180, 25);
		contentPane.add(chkEspresso);

		txtEspresso = new JTextField();
		txtEspresso.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtEspresso.setBounds(250, 75, 80, 25);
		contentPane.add(txtEspresso);

		chkAmericano = new JCheckBox("Americano - 120");
		chkAmericano.setBackground(Color.WHITE);
		chkAmericano.setForeground(new Color(45, 12, 5));
		chkAmericano.setFont(new Font("Georgia", Font.BOLD, 10));
		chkAmericano.setBounds(30, 105, 180, 25);
		contentPane.add(chkAmericano);

		txtAmericano = new JTextField();
		txtAmericano.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtAmericano.setBounds(250, 105, 80, 25);
		contentPane.add(txtAmericano);

		chkCappuccino = new JCheckBox("Cappuccino - 150");
		chkCappuccino.setBackground(Color.WHITE);
		chkCappuccino.setForeground(new Color(45, 12, 5));
		chkCappuccino.setFont(new Font("Georgia", Font.BOLD, 10));
		chkCappuccino.setBounds(30, 135, 180, 25);
		contentPane.add(chkCappuccino);

		txtCappuccino = new JTextField();
		txtCappuccino.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCappuccino.setBounds(250, 135, 80, 25);
		contentPane.add(txtCappuccino);

		chkCaramelMacchiato = new JCheckBox("Caramel Macchiato - 170");
		chkCaramelMacchiato.setBackground(Color.WHITE);
		chkCaramelMacchiato.setForeground(new Color(45, 12, 5));
		chkCaramelMacchiato.setFont(new Font("Georgia", Font.BOLD, 10));
		chkCaramelMacchiato.setBounds(30, 165, 180, 25);
		contentPane.add(chkCaramelMacchiato);

		txtCaramelMacchiato = new JTextField();
		txtCaramelMacchiato.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCaramelMacchiato.setBounds(250, 165, 80, 25);
		contentPane.add(txtCaramelMacchiato);

		chkMocha = new JCheckBox("Mocha - 160");
		chkMocha.setBackground(Color.WHITE);
		chkMocha.setForeground(new Color(45, 12, 5));
		chkMocha.setFont(new Font("Georgia", Font.BOLD, 10));
		chkMocha.setBounds(30, 195, 180, 25);
		contentPane.add(chkMocha);

		txtMocha = new JTextField();
		txtMocha.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtMocha.setBounds(250, 195, 80, 25);
		contentPane.add(txtMocha);

		JLabel lblNonCoffee = new JLabel("Non-Coffee Drinks:");
		lblNonCoffee.setForeground(Color.WHITE);
		lblNonCoffee.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 12));
		lblNonCoffee.setBounds(30, 235, 150, 20);
		contentPane.add(lblNonCoffee);

		chkHotChocolate = new JCheckBox("Hot Chocolate - 130");
		chkHotChocolate.setBackground(Color.WHITE);
		chkHotChocolate.setForeground(new Color(45, 12, 5));
		chkHotChocolate.setFont(new Font("Georgia", Font.BOLD, 10));
		chkHotChocolate.setBounds(30, 260, 180, 25);
		contentPane.add(chkHotChocolate);

		txtHotChocolate = new JTextField();
		txtHotChocolate.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtHotChocolate.setBounds(250, 260, 80, 25);
		contentPane.add(txtHotChocolate);

		chkMatchaLatte = new JCheckBox("Matcha Latte - 140");
		chkMatchaLatte.setBackground(Color.WHITE);
		chkMatchaLatte.setForeground(new Color(45, 12, 5));
		chkMatchaLatte.setFont(new Font("Georgia", Font.BOLD, 10));
		chkMatchaLatte.setBounds(30, 290, 180, 25);
		contentPane.add(chkMatchaLatte);

		txtMatchaLatte = new JTextField();
		txtMatchaLatte.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtMatchaLatte.setBounds(250, 290, 80, 25);
		contentPane.add(txtMatchaLatte);

		chkStrawberryMilk = new JCheckBox("Strawberry Milk - 135");
		chkStrawberryMilk.setBackground(Color.WHITE);
		chkStrawberryMilk.setForeground(new Color(45, 12, 5));
		chkStrawberryMilk.setFont(new Font("Georgia", Font.BOLD, 10));
		chkStrawberryMilk.setBounds(30, 320, 180, 25);
		contentPane.add(chkStrawberryMilk);

		txtStrawberryMilk = new JTextField();
		txtStrawberryMilk.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtStrawberryMilk.setBounds(250, 320, 80, 25);
		contentPane.add(txtStrawberryMilk);

		chkFreshLemonade = new JCheckBox("Fresh Lemonade - 125");
		chkFreshLemonade.setBackground(Color.WHITE);
		chkFreshLemonade.setForeground(new Color(45, 12, 5));
		chkFreshLemonade.setFont(new Font("Georgia", Font.BOLD, 10));
		chkFreshLemonade.setBounds(30, 350, 180, 25);
		contentPane.add(chkFreshLemonade);

		txtFreshLemonade = new JTextField();
		txtFreshLemonade.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtFreshLemonade.setBounds(250, 350, 80, 25);
		contentPane.add(txtFreshLemonade);

		JLabel lblPastries = new JLabel("Pastries:");
		lblPastries.setForeground(Color.WHITE);
		lblPastries.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 12));
		lblPastries.setBounds(30, 390, 100, 20);
		contentPane.add(lblPastries);

		chkCroissant = new JCheckBox("Croissant - 90");
		chkCroissant.setBackground(Color.WHITE);
		chkCroissant.setForeground(new Color(45, 12, 5));
		chkCroissant.setFont(new Font("Georgia", Font.BOLD, 10));
		chkCroissant.setBounds(30, 415, 180, 25);
		contentPane.add(chkCroissant);

		txtCroissant = new JTextField();
		txtCroissant.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCroissant.setBounds(250, 415, 80, 25);
		contentPane.add(txtCroissant);

		chkChocolateCroissant = new JCheckBox("Chocolate Croissant - 110");
		chkChocolateCroissant.setBackground(Color.WHITE);
		chkChocolateCroissant.setForeground(new Color(45, 12, 5));
		chkChocolateCroissant.setFont(new Font("Georgia", Font.BOLD, 10));
		chkChocolateCroissant.setBounds(30, 445, 180, 25);
		contentPane.add(chkChocolateCroissant);

		txtChocolateCroissant = new JTextField();
		txtChocolateCroissant.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtChocolateCroissant.setBounds(250, 445, 80, 25);
		contentPane.add(txtChocolateCroissant);

		chkBlueberryMuffin = new JCheckBox("Blueberry Muffin - 95");
		chkBlueberryMuffin.setBackground(Color.WHITE);
		chkBlueberryMuffin.setForeground(new Color(45, 12, 5));
		chkBlueberryMuffin.setFont(new Font("Georgia", Font.BOLD, 10));
		chkBlueberryMuffin.setBounds(30, 475, 180, 25);
		contentPane.add(chkBlueberryMuffin);

		txtBlueberryMuffin = new JTextField();
		txtBlueberryMuffin.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtBlueberryMuffin.setBounds(250, 475, 80, 25);
		contentPane.add(txtBlueberryMuffin);

		chkBananaBread = new JCheckBox("Banana Bread - 85");
		chkBananaBread.setBackground(Color.WHITE);
		chkBananaBread.setForeground(new Color(45, 12, 5));
		chkBananaBread.setFont(new Font("Georgia", Font.BOLD, 10));
		chkBananaBread.setBounds(390, 75, 180, 25);
		contentPane.add(chkBananaBread);

		txtBananaBread = new JTextField();
		txtBananaBread.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtBananaBread.setBounds(640, 75, 80, 25);
		contentPane.add(txtBananaBread);

		chkCinnamonRoll = new JCheckBox("Cinnamon Roll - 100");
		chkCinnamonRoll.setBackground(Color.WHITE);
		chkCinnamonRoll.setForeground(new Color(45, 12, 5));
		chkCinnamonRoll.setFont(new Font("Georgia", Font.BOLD, 10));
		chkCinnamonRoll.setBounds(390, 105, 180, 25);
		contentPane.add(chkCinnamonRoll);

		txtCinnamonRoll = new JTextField();
		txtCinnamonRoll.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCinnamonRoll.setBounds(640, 105, 80, 25);
		contentPane.add(txtCinnamonRoll);

		JLabel lblDesserts = new JLabel("Desserts:");
		lblDesserts.setForeground(Color.WHITE);
		lblDesserts.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 12));
		lblDesserts.setBounds(390, 145, 100, 20);
		contentPane.add(lblDesserts);

		chkCheesecake = new JCheckBox("Cheesecake - 120");
		chkCheesecake.setBackground(Color.WHITE);
		chkCheesecake.setForeground(new Color(45, 12, 5));
		chkCheesecake.setFont(new Font("Georgia", Font.BOLD, 10));
		chkCheesecake.setBounds(390, 170, 180, 25);
		contentPane.add(chkCheesecake);

		txtCheesecake = new JTextField();
		txtCheesecake.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCheesecake.setBounds(640, 170, 80, 25);
		contentPane.add(txtCheesecake);

		chkChocolateCake = new JCheckBox("Chocolate Cake - 125");
		chkChocolateCake.setBackground(Color.WHITE);
		chkChocolateCake.setForeground(new Color(45, 12, 5));
		chkChocolateCake.setFont(new Font("Georgia", Font.BOLD, 10));
		chkChocolateCake.setBounds(390, 200, 180, 25);
		contentPane.add(chkChocolateCake);

		txtChocolateCake = new JTextField();
		txtChocolateCake.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtChocolateCake.setBounds(640, 200, 80, 25);
		contentPane.add(txtChocolateCake);

		chkBrownies = new JCheckBox("Brownies - 80");
		chkBrownies.setBackground(Color.WHITE);
		chkBrownies.setForeground(new Color(45, 12, 5));
		chkBrownies.setFont(new Font("Georgia", Font.BOLD, 10));
		chkBrownies.setBounds(390, 230, 180, 25);
		contentPane.add(chkBrownies);

		txtBrownies = new JTextField();
		txtBrownies.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtBrownies.setBounds(640, 230, 80, 25);
		contentPane.add(txtBrownies);

		chkDonut = new JCheckBox("Donut - 70");
		chkDonut.setBackground(Color.WHITE);
		chkDonut.setForeground(new Color(45, 12, 5));
		chkDonut.setFont(new Font("Georgia", Font.BOLD, 10));
		chkDonut.setBounds(390, 260, 180, 25);
		contentPane.add(chkDonut);

		txtDonut = new JTextField();
		txtDonut.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtDonut.setBounds(640, 260, 80, 25);
		contentPane.add(txtDonut);

		chkIceCream = new JCheckBox("Ice Cream - 95");
		chkIceCream.setBackground(Color.WHITE);
		chkIceCream.setForeground(new Color(45, 12, 5));
		chkIceCream.setFont(new Font("Georgia", Font.BOLD, 10));
		chkIceCream.setBounds(390, 290, 180, 25);
		contentPane.add(chkIceCream);

		txtIceCream = new JTextField();
		txtIceCream.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtIceCream.setBounds(640, 290, 80, 25);
		contentPane.add(txtIceCream);

		JLabel lblAddons = new JLabel("Optional Add-ons:");
		lblAddons.setForeground(Color.WHITE);
		lblAddons.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 12));
		lblAddons.setBounds(390, 330, 150, 20);
		contentPane.add(lblAddons);

		chkExtraShotEspresso = new JCheckBox("Extra Shot Espresso - 30");
		chkExtraShotEspresso.setBackground(Color.WHITE);
		chkExtraShotEspresso.setForeground(new Color(45, 12, 5));
		chkExtraShotEspresso.setFont(new Font("Georgia", Font.BOLD, 10));
		chkExtraShotEspresso.setBounds(390, 355, 180, 25);
		contentPane.add(chkExtraShotEspresso);

		txtExtraShotEspresso = new JTextField();
		txtExtraShotEspresso.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtExtraShotEspresso.setBounds(640, 355, 80, 25);
		contentPane.add(txtExtraShotEspresso);

		chkExtraSyrup = new JCheckBox("Extra Syrup - 20");
		chkExtraSyrup.setBackground(Color.WHITE);
		chkExtraSyrup.setForeground(new Color(45, 12, 5));
		chkExtraSyrup.setFont(new Font("Georgia", Font.BOLD, 10));
		chkExtraSyrup.setBounds(390, 385, 180, 25);
		contentPane.add(chkExtraSyrup);

		txtExtraSyrup = new JTextField();
		txtExtraSyrup.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtExtraSyrup.setBounds(640, 385, 80, 25);
		contentPane.add(txtExtraSyrup);

		chkWhippedCream = new JCheckBox("Whipped Cream - 25");
		chkWhippedCream.setBackground(Color.WHITE);
		chkWhippedCream.setForeground(new Color(45, 12, 5));
		chkWhippedCream.setFont(new Font("Georgia", Font.BOLD, 10));
		chkWhippedCream.setBounds(390, 415, 180, 25);
		contentPane.add(chkWhippedCream);

		txtWhippedCream = new JTextField();
		txtWhippedCream.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtWhippedCream.setBounds(640, 415, 80, 25);
		contentPane.add(txtWhippedCream);

		chkExtraIce = new JCheckBox("Extra Ice - 10");
		chkExtraIce.setBackground(Color.WHITE);
		chkExtraIce.setForeground(new Color(45, 12, 5));
		chkExtraIce.setFont(new Font("Georgia", Font.BOLD, 10));
		chkExtraIce.setBounds(390, 445, 180, 25);
		contentPane.add(chkExtraIce);

		txtExtraIce = new JTextField();
		txtExtraIce.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtExtraIce.setBounds(640, 445, 80, 25);
		contentPane.add(txtExtraIce);

		chkLargeSize = new JCheckBox("Upgrade to Large Size - 40");
		chkLargeSize.setBackground(Color.WHITE);
		chkLargeSize.setForeground(new Color(45, 12, 5));
		chkLargeSize.setFont(new Font("Georgia", Font.BOLD, 10));
		chkLargeSize.setBounds(390, 475, 180, 25);
		contentPane.add(chkLargeSize);

		txtLargeSize = new JTextField();
		txtLargeSize.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtLargeSize.setBounds(640, 475, 80, 25);
		contentPane.add(txtLargeSize);

		JLabel lblDiscount = new JLabel("Discount:");
		lblDiscount.setForeground(Color.WHITE);
		lblDiscount.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 11));
		lblDiscount.setBounds(30, 535, 100, 25);
		contentPane.add(lblDiscount);

		chkStudent = new JCheckBox("Student 10%");
		chkStudent.setBackground(Color.WHITE);
		chkStudent.setForeground(new Color(45, 12, 5));
		chkStudent.setFont(new Font("Georgia", Font.BOLD, 10));
		chkStudent.setBounds(110, 535, 120, 25);
		contentPane.add(chkStudent);

		chkSenior = new JCheckBox("Senior 20%");
		chkSenior.setBackground(Color.WHITE);
		chkSenior.setForeground(new Color(45, 12, 5));
		chkSenior.setFont(new Font("Georgia", Font.BOLD, 10));
		chkSenior.setBounds(240, 535, 120, 25);
		contentPane.add(chkSenior);

		JLabel lblCash = new JLabel("Cash:");
		lblCash.setForeground(Color.WHITE);
		lblCash.setFont(new Font("Georgia", Font.BOLD | Font.ITALIC, 11));
		lblCash.setBounds(30, 570, 100, 25);
		contentPane.add(lblCash);

		txtCash = new JTextField();
		txtCash.setFont(new Font("Georgia", Font.PLAIN, 10));
		txtCash.setBounds(110, 570, 120, 25);
		contentPane.add(txtCash);

		JButton btnCompute = new JButton("Compute Total");
		btnCompute.setBackground(Color.WHITE);
		btnCompute.setFont(new Font("Georgia", Font.BOLD, 10));
		btnCompute.setBounds(30, 620, 134, 30);
		contentPane.add(btnCompute);

		JButton btnClear = new JButton("Clear Order");
		btnClear.setBackground(Color.WHITE);
		btnClear.setFont(new Font("Georgia", Font.BOLD, 10));
		btnClear.setBounds(191, 620, 134, 30);
		contentPane.add(btnClear);

		JButton btnPlaceOrder = new JButton("Place Order");
		btnPlaceOrder.setBackground(Color.WHITE);
		btnPlaceOrder.setFont(new Font("Georgia", Font.BOLD, 10));
		btnPlaceOrder.setBounds(350, 620, 134, 30);
		contentPane.add(btnPlaceOrder);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(750, 60, 210, 590);
		contentPane.add(scrollPane);

		receiptArea = new JTextArea();
		receiptArea.setEditable(false);
		receiptArea.setWrapStyleWord(true);
		receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		scrollPane.setViewportView(receiptArea);

		btnCompute.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				computeOrder(false);
			}
		});

		btnPlaceOrder.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				computeOrder(true);
			}
		});

		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearOrder();
			}
		});
	}

	public void computeOrder(boolean placed) {
		double subtotal = 0;
		double discountAmount = 0;
		double finalTotal = 0;
		double cash = 0;
		double change = 0;

		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter format = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
		String dateTime = now.format(format);

		String receipt = "===== CAFE RECEIPT =====\n";
		receipt += "Receipt No: " + receiptNumber + "\n";
		receipt += "Date/Time : " + dateTime + "\n";
		receipt += "-----------------------------\n";

		boolean hasItem = false;

		try {
			if (chkEspresso.isSelected()) {
				if (txtEspresso.getText().equals("")) {
					receiptArea.setText("Quantity is required for Espresso.");
					return;
				}
				int qty = Integer.parseInt(txtEspresso.getText());
				double itemSubtotal = qty * priceEspresso;
				subtotal += itemSubtotal;
				receipt += "Espresso x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkAmericano.isSelected()) {
				if (txtAmericano.getText().equals("")) {
					receiptArea.setText("Quantity is required for Americano.");
					return;
				}
				int qty = Integer.parseInt(txtAmericano.getText());
				double itemSubtotal = qty * priceAmericano;
				subtotal += itemSubtotal;
				receipt += "Americano x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkCappuccino.isSelected()) {
				if (txtCappuccino.getText().equals("")) {
					receiptArea.setText("Quantity is required for Cappuccino.");
					return;
				}
				int qty = Integer.parseInt(txtCappuccino.getText());
				double itemSubtotal = qty * priceCappuccino;
				subtotal += itemSubtotal;
				receipt += "Cappuccino x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkCaramelMacchiato.isSelected()) {
				if (txtCaramelMacchiato.getText().equals("")) {
					receiptArea.setText("Quantity is required for Caramel Macchiato.");
					return;
				}
				int qty = Integer.parseInt(txtCaramelMacchiato.getText());
				double itemSubtotal = qty * priceCaramelMacchiato;
				subtotal += itemSubtotal;
				receipt += "Caramel Macchiato x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkMocha.isSelected()) {
				if (txtMocha.getText().equals("")) {
					receiptArea.setText("Quantity is required for Mocha.");
					return;
				}
				int qty = Integer.parseInt(txtMocha.getText());
				double itemSubtotal = qty * priceMocha;
				subtotal += itemSubtotal;
				receipt += "Mocha x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkHotChocolate.isSelected()) {
				if (txtHotChocolate.getText().equals("")) {
					receiptArea.setText("Quantity is required for Hot Chocolate.");
					return;
				}
				int qty = Integer.parseInt(txtHotChocolate.getText());
				double itemSubtotal = qty * priceHotChocolate;
				subtotal += itemSubtotal;
				receipt += "Hot Chocolate x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkMatchaLatte.isSelected()) {
				if (txtMatchaLatte.getText().equals("")) {
					receiptArea.setText("Quantity is required for Matcha Latte.");
					return;
				}
				int qty = Integer.parseInt(txtMatchaLatte.getText());
				double itemSubtotal = qty * priceMatchaLatte;
				subtotal += itemSubtotal;
				receipt += "Matcha Latte x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkStrawberryMilk.isSelected()) {
				if (txtStrawberryMilk.getText().equals("")) {
					receiptArea.setText("Quantity is required for Strawberry Milk.");
					return;
				}
				int qty = Integer.parseInt(txtStrawberryMilk.getText());
				double itemSubtotal = qty * priceStrawberryMilk;
				subtotal += itemSubtotal;
				receipt += "Strawberry Milk x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkFreshLemonade.isSelected()) {
				if (txtFreshLemonade.getText().equals("")) {
					receiptArea.setText("Quantity is required for Fresh Lemonade.");
					return;
				}
				int qty = Integer.parseInt(txtFreshLemonade.getText());
				double itemSubtotal = qty * priceFreshLemonade;
				subtotal += itemSubtotal;
				receipt += "Fresh Lemonade x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkCroissant.isSelected()) {
				if (txtCroissant.getText().equals("")) {
					receiptArea.setText("Quantity is required for Croissant.");
					return;
				}
				int qty = Integer.parseInt(txtCroissant.getText());
				double itemSubtotal = qty * priceCroissant;
				subtotal += itemSubtotal;
				receipt += "Croissant x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkChocolateCroissant.isSelected()) {
				if (txtChocolateCroissant.getText().equals("")) {
					receiptArea.setText("Quantity is required for Chocolate Croissant.");
					return;
				}
				int qty = Integer.parseInt(txtChocolateCroissant.getText());
				double itemSubtotal = qty * priceChocolateCroissant;
				subtotal += itemSubtotal;
				receipt += "Chocolate Croissant x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkBlueberryMuffin.isSelected()) {
				if (txtBlueberryMuffin.getText().equals("")) {
					receiptArea.setText("Quantity is required for Blueberry Muffin.");
					return;
				}
				int qty = Integer.parseInt(txtBlueberryMuffin.getText());
				double itemSubtotal = qty * priceBlueberryMuffin;
				subtotal += itemSubtotal;
				receipt += "Blueberry Muffin x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkBananaBread.isSelected()) {
				if (txtBananaBread.getText().equals("")) {
					receiptArea.setText("Quantity is required for Banana Bread.");
					return;
				}
				int qty = Integer.parseInt(txtBananaBread.getText());
				double itemSubtotal = qty * priceBananaBread;
				subtotal += itemSubtotal;
				receipt += "Banana Bread x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkCinnamonRoll.isSelected()) {
				if (txtCinnamonRoll.getText().equals("")) {
					receiptArea.setText("Quantity is required for Cinnamon Roll.");
					return;
				}
				int qty = Integer.parseInt(txtCinnamonRoll.getText());
				double itemSubtotal = qty * priceCinnamonRoll;
				subtotal += itemSubtotal;
				receipt += "Cinnamon Roll x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkCheesecake.isSelected()) {
				if (txtCheesecake.getText().equals("")) {
					receiptArea.setText("Quantity is required for Cheesecake.");
					return;
				}
				int qty = Integer.parseInt(txtCheesecake.getText());
				double itemSubtotal = qty * priceCheesecake;
				subtotal += itemSubtotal;
				receipt += "Cheesecake x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkChocolateCake.isSelected()) {
				if (txtChocolateCake.getText().equals("")) {
					receiptArea.setText("Quantity is required for Chocolate Cake.");
					return;
				}
				int qty = Integer.parseInt(txtChocolateCake.getText());
				double itemSubtotal = qty * priceChocolateCake;
				subtotal += itemSubtotal;
				receipt += "Chocolate Cake x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkBrownies.isSelected()) {
				if (txtBrownies.getText().equals("")) {
					receiptArea.setText("Quantity is required for Brownies.");
					return;
				}
				int qty = Integer.parseInt(txtBrownies.getText());
				double itemSubtotal = qty * priceBrownies;
				subtotal += itemSubtotal;
				receipt += "Brownies x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkDonut.isSelected()) {
				if (txtDonut.getText().equals("")) {
					receiptArea.setText("Quantity is required for Donut.");
					return;
				}
				int qty = Integer.parseInt(txtDonut.getText());
				double itemSubtotal = qty * priceDonut;
				subtotal += itemSubtotal;
				receipt += "Donut x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkIceCream.isSelected()) {
				if (txtIceCream.getText().equals("")) {
					receiptArea.setText("Quantity is required for Ice Cream.");
					return;
				}
				int qty = Integer.parseInt(txtIceCream.getText());
				double itemSubtotal = qty * priceIceCream;
				subtotal += itemSubtotal;
				receipt += "Ice Cream x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkExtraShotEspresso.isSelected()) {
				if (txtExtraShotEspresso.getText().equals("")) {
					receiptArea.setText("Quantity is required for Extra Shot Espresso.");
					return;
				}
				int qty = Integer.parseInt(txtExtraShotEspresso.getText());
				double itemSubtotal = qty * priceExtraShotEspresso;
				subtotal += itemSubtotal;
				receipt += "Extra Shot Espresso x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkExtraSyrup.isSelected()) {
				if (txtExtraSyrup.getText().equals("")) {
					receiptArea.setText("Quantity is required for Extra Syrup.");
					return;
				}
				int qty = Integer.parseInt(txtExtraSyrup.getText());
				double itemSubtotal = qty * priceExtraSyrup;
				subtotal += itemSubtotal;
				receipt += "Extra Syrup x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkWhippedCream.isSelected()) {
				if (txtWhippedCream.getText().equals("")) {
					receiptArea.setText("Quantity is required for Whipped Cream.");
					return;
				}
				int qty = Integer.parseInt(txtWhippedCream.getText());
				double itemSubtotal = qty * priceWhippedCream;
				subtotal += itemSubtotal;
				receipt += "Whipped Cream x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkExtraIce.isSelected()) {
				if (txtExtraIce.getText().equals("")) {
					receiptArea.setText("Quantity is required for Extra Ice.");
					return;
				}
				int qty = Integer.parseInt(txtExtraIce.getText());
				double itemSubtotal = qty * priceExtraIce;
				subtotal += itemSubtotal;
				receipt += "Extra Ice x " + qty + " = " + itemSubtotal + "\n";
				hasItem = true;
			}

			if (chkLargeSize.isSelected()) {
				if (txtLargeSize.getText().equals("")) {
					receiptArea.setText("Quantity is required for Upgrade to Large Size.");
					return;
				}
				int qty = Integer.parseInt(txtLargeSize.getText());
				double itemSubtotal = qty * priceLargeSize;
				subtotal += itemSubtotal;
				receipt += "Upgrade to Large Size x " + qty + " = " + itemSubtotal + "\n";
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

			String discountType = "No Discount";

			if (chkStudent.isSelected()) {
				discountType = "Student Discount";
				discountAmount = subtotal * 0.10;
			} else if (chkSenior.isSelected()) {
				discountType = "Senior Citizen Discount";
				discountAmount = subtotal * 0.20;
			}

			finalTotal = subtotal - discountAmount;

			receipt += "-----------------------------\n";
			receipt += "Subtotal      : " + subtotal + "\n";
			receipt += "Discount Type : " + discountType + "\n";
			receipt += "Discount Amt  : " + discountAmount + "\n";
			receipt += "Final Total   : " + finalTotal + "\n";

			if (!txtCash.getText().equals("")) {
				cash = Double.parseDouble(txtCash.getText());

				if (cash < finalTotal) {
					receiptArea.setText("Not enough cash.");
					return;
				}

				change = cash - finalTotal;
				receipt += "Cash          : " + cash + "\n";
				receipt += "Change        : " + change + "\n";
			}

			if (placed) {
				receipt += "-----------------------------\n";
				receipt += "Order Placed Successfully!\n";
				receiptNumber++;
			}

			receiptArea.setText(receipt);

		} catch (NumberFormatException ex) {
			receiptArea.setText("Quantity must be numeric only.");
		}
	}

	public void clearOrder() {
		chkEspresso.setSelected(false);
		chkAmericano.setSelected(false);
		chkCappuccino.setSelected(false);
		chkCaramelMacchiato.setSelected(false);
		chkMocha.setSelected(false);

		chkHotChocolate.setSelected(false);
		chkMatchaLatte.setSelected(false);
		chkStrawberryMilk.setSelected(false);
		chkFreshLemonade.setSelected(false);

		chkCroissant.setSelected(false);
		chkChocolateCroissant.setSelected(false);
		chkBlueberryMuffin.setSelected(false);
		chkBananaBread.setSelected(false);
		chkCinnamonRoll.setSelected(false);

		chkCheesecake.setSelected(false);
		chkChocolateCake.setSelected(false);
		chkBrownies.setSelected(false);
		chkDonut.setSelected(false);
		chkIceCream.setSelected(false);

		chkExtraShotEspresso.setSelected(false);
		chkExtraSyrup.setSelected(false);
		chkWhippedCream.setSelected(false);
		chkExtraIce.setSelected(false);
		chkLargeSize.setSelected(false);

		chkStudent.setSelected(false);
		chkSenior.setSelected(false);

		txtEspresso.setText("");
		txtAmericano.setText("");
		txtCappuccino.setText("");
		txtCaramelMacchiato.setText("");
		txtMocha.setText("");

		txtHotChocolate.setText("");
		txtMatchaLatte.setText("");
		txtStrawberryMilk.setText("");
		txtFreshLemonade.setText("");

		txtCroissant.setText("");
		txtChocolateCroissant.setText("");
		txtBlueberryMuffin.setText("");
		txtBananaBread.setText("");
		txtCinnamonRoll.setText("");

		txtCheesecake.setText("");
		txtChocolateCake.setText("");
		txtBrownies.setText("");
		txtDonut.setText("");
		txtIceCream.setText("");

		txtExtraShotEspresso.setText("");
		txtExtraSyrup.setText("");
		txtWhippedCream.setText("");
		txtExtraIce.setText("");
		txtLargeSize.setText("");

		txtCash.setText("");
		receiptArea.setText("");
	}
}
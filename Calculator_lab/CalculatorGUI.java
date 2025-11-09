
/**
 * A JPanel component for setting up the graphical interface of the calculator
 * 
 * @author Besart Hasangjekaj
 * @version March 20th 2025
 */
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;

public class CalculatorGUI {
	private JFrame frame = new JFrame("GUI Calculator"); // set the title

	private JTextArea screenText = new JTextArea(); // this is the screen where the user types numbers from the calc
	private JTextArea screenOutput = new JTextArea(); // this is the screen to present the output / invalid values

	// These set up the buttons
	private JButton button1 = new JButton("0");
	private JButton button2 = new JButton("1");
	private JButton button3 = new JButton("2");
	private JButton button4 = new JButton("3");
	private JButton button5 = new JButton("4");
	private JButton button6 = new JButton("5");
	private JButton button7 = new JButton("6");
	private JButton button8 = new JButton("7");
	private JButton button9 = new JButton("8");
	private JButton button10 = new JButton("9");

	// creating operator numbers
	private JButton divideButton = new JButton("/");
	private JButton multiplyButton = new JButton("*");
	private JButton addButton = new JButton("+");
	private JButton substractButton = new JButton("-");
	private JButton powerOf = new JButton("^");
	private JButton root = new JButton("SQRT");
	private JButton clears = new JButton("Clear");
	private JButton parenthesis_left = new JButton("(");
	private JButton parenthesis_right = new JButton(")");
	private JButton back = new JButton("Del");

	// equals button is more special
	private JButton equals = new JButton("=");

	public CalculatorGUI() {
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // default close operation
		frame.setSize(400, 550); // calculator size
		frame.setResizable(false); // can't resize it
		frame.setLayout(null); // default layout
		Color darkGray = new Color(169, 169, 169); // custom colors
		Color lightGray = new Color(232, 232, 232); // custom colors
		frame.getContentPane().setBackground(darkGray);
		// set background

		// editing the screenText
		screenText.setSize(380, 50);
		screenText.setLocation(7, 5);

		// editing the output screen
		screenOutput.setSize(380, 50);
		screenOutput.setLocation(7, 70);
		screenOutput.setBackground(lightGray);

		// button equals;
		// it is more special than the others :P
		equals.setSize(100, 50);
		equals.setLocation(270, 450);
		equals.addActionListener(new ActionListener() {
			// this happens when the button is clicked
			@Override
			public void actionPerformed(ActionEvent e) { 
				try {
					double x = Calculator.evaluate(screenText.getText());

					if (x == (1.0 / 0.0) || x == (-1.0 / 0.0) || x == (0.0 / 0.0)) { // Makes sure the user cannot
																						// divide by 0
						System.out.println("Cannot divide by 0");
						screenOutput.setText("Cannot divide by 0");
					} else {
						screenOutput.setText(Double.toString(x));
						System.out.println(x);
					}
				} catch (Exception e1) {
					screenOutput.setText("Invalid Input");
					screenOutput.append("\n" + e1.getMessage());
					e1.printStackTrace();
				}
			}
		});

		createButtons(); // Creates the buttons on the Calculator

		createActionListeners(); // Action listeners will add numbers

		addObjectsToScreen(); // This method will add objects to the scree

		frame.setVisible(true);
	}

	private void addObjectsToScreen() {
		// This will add buttons to the screen which the user will interact with
		frame.add(screenText);
		frame.add(screenOutput);
		frame.add(clears);
		frame.add(equals);
		frame.add(button1);
		frame.add(button2);
		frame.add(button3);
		frame.add(button4);
		frame.add(button5);
		frame.add(button6);
		frame.add(button7);
		frame.add(button8);
		frame.add(button9);
		frame.add(button10);
		frame.add(divideButton);
		frame.add(multiplyButton);
		frame.add(addButton);
		frame.add(substractButton);
		frame.add(powerOf);
		frame.add(root);
		frame.add(parenthesis_left);
		frame.add(parenthesis_right);
		frame.add(back);
	}

	private void createButtons() {
		// This sets the buttons in position on the screen
		// Button 1;
		button1.setSize(100, 50);
		button1.setLocation(169, 299);

		// Button 2;
		button2.setSize(100, 50);
		button2.setLocation(169, 450);

		// Button 3;
		button3.setSize(100, 50);
		button3.setLocation(69, 450);

		// Button 4;
		button4.setSize(100, 50);
		button4.setLocation(270, 399);

		// Button 5;
		button5.setSize(100, 50);
		button5.setLocation(169, 399);

		// Button 6;
		button6.setSize(100, 50);
		button6.setLocation(69, 399);

		// Button 7;
		button7.setSize(100, 50);
		button7.setLocation(270, 349);

		// Button 8;
		button8.setSize(100, 50);
		button8.setLocation(169, 349);

		// Button 9;
		button9.setSize(100, 50);
		button9.setLocation(69, 349);

		// Button 10;
		button10.setSize(100, 50);
		button10.setLocation(270, 299);

		// Clear button
		clears.setSize(100, 50);
		clears.setLocation(69, 299);

		// Divide button
		divideButton.setSize(100, 50);
		;
		divideButton.setLocation(270, 220);

		// Multiplication button
		multiplyButton.setSize(100, 50);
		multiplyButton.setLocation(169, 220);

		// Addition button
		addButton.setSize(100, 50);
		addButton.setLocation(69, 220);

		// Substraction button
		substractButton.setSize(100, 50);
		substractButton.setLocation(270, 170);

		// Exponent button
		powerOf.setSize(100, 50);
		powerOf.setLocation(169, 170);

		// Square root button
		root.setSize(100, 50);
		root.setLocation(69, 170);

		// Open parenthesis button
		parenthesis_left.setSize(50, 50);
		parenthesis_left.setLocation(9, 170);

		// Close parenthesis button
		parenthesis_right.setSize(50, 50);
		parenthesis_right.setLocation(9, 220);

		// Delete button
		back.setSize(50, 50);
		back.setLocation(9, 300);
	}

	private void createActionListeners() {
		// creates action listeners that add text to screen
		// it is here to make the program more readable

		button10.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("9");
			}
		});

		button9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				screenText.append("8");
			}
		});

		button8.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("7");
			}
		});

		button7.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("6");
			}
		});

		button6.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("5");
			}
		});

		button5.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("4");
			}
		});

		button4.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("3");
			}
		});

		button3.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("2");
			}
		});

		button2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("1");
			}
		});

		button1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("0");
			}
		});

		divideButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("/");
			}
		});

		multiplyButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("*");
			}
		});

		addButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("+");
			}
		});

		substractButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("-");
			}
		});

		powerOf.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String currentText = screenText.getText();
				char lastChar = currentText.charAt(currentText.length() - 1);
				if (lastChar != '^') {
					screenText.append("^");
				}
			}
		});

		root.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("sqrt(");
			}
		});

		clears.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.setText("");
			}
		});

		parenthesis_left.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append("(");
			}
		});

		parenthesis_right.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				screenText.append(")");
			}
		});

		back.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (screenText.getText().length() != 0) {
					String text = screenText.getText().substring(0, screenText.getText().length() - 1);
					screenText.setText(text);
				} else {
					screenOutput.setText("There is nothing to remove");
				}
			}
		});
	}

	public static void main(String[] args) {
		new CalculatorGUI(); // The calculator is called to start the program
	}
}
/*import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Calculator extends JFrame implements ActionListener {
    JTextField textField;
    JButton[] numberButtons = new JButton[10];
    JButton addButton, subButton, mulButton, divButton, eqButton, clrButton;
    double num1, num2, result;
    char operator;

    Calculator() {
        setTitle("Swing Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create text field for displaying input/output
        textField = new JTextField();
        add(textField, BorderLayout.NORTH);

        // Create a panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        // Initialize number buttons
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            panel.add(numberButtons[i]);
        }

        // Initialize function buttons
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        eqButton = new JButton("=");
        clrButton = new JButton("C");

        // Add listeners to function buttons
        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);
        eqButton.addActionListener(this);
        clrButton.addActionListener(this);

        // Add function buttons to panel
        panel.add(addButton);
        panel.add(subButton);
        panel.add(mulButton);
        panel.add(divButton);
        panel.add(eqButton);
        panel.add(clrButton);

        // Add panel to frame
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                textField.setText(textField.getText() + i);
            }
        }

        if (e.getSource() == addButton) { num1 = Double.parseDouble(textField.getText()); operator = '+'; textField.setText(""); }
        if (e.getSource() == subButton) { num1 = Double.parseDouble(textField.getText()); operator = '-'; textField.setText(""); }
        if (e.getSource() == mulButton) { num1 = Double.parseDouble(textField.getText()); operator = '*'; textField.setText(""); }
        if (e.getSource() == divButton) { num1 = Double.parseDouble(textField.getText()); operator = '/'; textField.setText(""); }

        if (e.getSource() == eqButton) {
            num2 = Double.parseDouble(textField.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num2 != 0 ? num1 / num2 : 0; break;
            }
            textField.setText(String.valueOf(result));
        }

        if (e.getSource() == clrButton) {
            textField.setText("");
        }
    }
}

// **Move `Calci` outside `Calculator`**
public class CalciSwing {
    public static void main(String[] args) {
        new Calculator(); // Initialize calculator instance
    }
}
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class CalculatorUI extends JFrame implements ActionListener {
    JTextField num1Field, num2Field, resultField;
    JButton addButton, subButton, mulButton, divButton;

    CalculatorUI() {
        setTitle("Swing Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2));

        // Create labels & text fields
        add(new JLabel("Enter First Number:"));
        num1Field = new JTextField();
        add(num1Field);

        add(new JLabel("Enter Second Number:"));
        num2Field = new JTextField();
        add(num2Field);

        add(new JLabel("Result:"));
        resultField = new JTextField();
        resultField.setEditable(false);
        add(resultField);

        // Create buttons
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");

        // Add listeners to buttons
        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);

        // Add buttons to UI
        add(addButton);
        add(subButton);
        add(mulButton);
        add(divButton);

        setVisible(true);
    }

   @Override
public void actionPerformed(ActionEvent e) {
    try {
        // Get user input when any button is pressed
        String num1Text = num1Field.getText();
        String num2Text = num2Field.getText();

        // Convert to numbers (if input is valid)
        if (!num1Text.isEmpty() && !num2Text.isEmpty()) {
            double num1 = Double.parseDouble(num1Text);
            double num2 = Double.parseDouble(num2Text);
            double result = 0;

            // Perform operation based on button clicked
            if (e.getSource() == addButton) result = num1 + num2;
            else if (e.getSource() == subButton) result = num1 - num2;
            else if (e.getSource() == mulButton) result = num1 * num2;
            else if (e.getSource() == divButton) {
                if (num2 != 0) result = num1 / num2;
                else {
                    resultField.setText("Error: Division by 0");
                    return;
                }
            }

            // Display result in the output field
            resultField.setText(String.valueOf(result));
        } else {
            resultField.setText("Please enter both numbers!");
        }

    } catch (NumberFormatException ex) {
        resultField.setText("Invalid Input! Enter numbers only.");
    }
}

         class CalciSwing{
    public static void main(String[] args) {
        new CalculatorUI();
    }
}
}


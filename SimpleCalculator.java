import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField display;
    JLabel history;

    double num1, num2, result;
    String operator = "";
    boolean newNumber = true;

    SimpleCalculator() {

        setTitle("Simple Calculator");
        setSize(380, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(Color.WHITE);

        // Display Panel
        JPanel displayPanel = new JPanel(new BorderLayout());

        displayPanel.setBackground(Color.WHITE);

        displayPanel.setBorder(
            BorderFactory.createEmptyBorder(40, 20, 20, 20)
        );

        history = new JLabel(" ");

        history.setFont(new Font("Arial", Font.PLAIN, 20));
        history.setForeground(Color.GRAY);
        history.setHorizontalAlignment(JLabel.RIGHT);

        display = new JTextField("0");

        display.setFont(new Font("Arial", Font.BOLD, 45));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBorder(null);
        display.setBackground(Color.WHITE);
        display.setForeground(Color.BLACK);

        displayPanel.add(history, BorderLayout.NORTH);
        displayPanel.add(display, BorderLayout.CENTER);

        add(displayPanel, BorderLayout.NORTH);

        // Button Panel
        JPanel panel = new JPanel(new GridLayout(5, 4, 8, 15));

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 20, 15)
        );

        String buttons[] = {
            "C", "DEL", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="
        };

        for (String text : buttons) {

            JButton button = new JButton(text);

            button.setFont(new Font("Arial", Font.BOLD, 25));
            button.setForeground(Color.BLACK);
            button.setBackground(Color.WHITE);

            button.setFocusPainted(false);
            button.setOpaque(true);

            button.setBorder(
                BorderFactory.createLineBorder(
                    new Color(230, 230, 230), 1
                )
            );

            button.addActionListener(this);

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String value = e.getActionCommand();

        // Number Buttons
        if (value.matches("[0-9]")) {

            if (newNumber || display.getText().equals("0")) {

                display.setText(value);
                newNumber = false;

            } else {

                display.setText(display.getText() + value);
            }

            // Update Expression
            if (!operator.isEmpty()) {

                history.setText(
                    num1 + " " + operator + " " + display.getText()
                );
            }
        }

        // Decimal Button
        else if (value.equals(".")) {

            if (newNumber) {

                display.setText("0.");
                newNumber = false;

            } else if (!display.getText().contains(".")) {

                display.setText(display.getText() + ".");
            }

            if (!operator.isEmpty()) {

                history.setText(
                    num1 + " " + operator + " " + display.getText()
                );
            }
        }

        // Clear Button
        else if (value.equals("C")) {

            display.setText("0");
            history.setText(" ");

            num1 = 0;
            num2 = 0;
            result = 0;

            operator = "";
            newNumber = true;
        }

        // Delete Button
        else if (value.equals("DEL")) {

            String text = display.getText();

            if (text.length() > 1) {

                display.setText(
                    text.substring(0, text.length() - 1)
                );

            } else {

                display.setText("0");
            }

            if (!operator.isEmpty()) {

                history.setText(
                    num1 + " " + operator + " " + display.getText()
                );
            }
        }

        // Positive / Negative Button
        else if (value.equals("+/-")) {

            double number =
                Double.parseDouble(display.getText());

            display.setText(String.valueOf(-number));

            if (!operator.isEmpty()) {

                history.setText(
                    num1 + " " + operator + " " + display.getText()
                );
            }
        }

        // Percentage Button
        else if (value.equals("%")) {

            double number =
                Double.parseDouble(display.getText());

            double percentage = number / 100;

            display.setText(String.valueOf(percentage));
            newNumber = false;
        }

        // Equal Button
        else if (value.equals("=")) {

            if (operator.isEmpty()) {
                return;
            }

            num2 = Double.parseDouble(display.getText());

            history.setText(
                num1 + " " + operator + " " + num2 + " ="
            );

            switch (operator) {

                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":

                    if (num2 == 0) {

                        display.setText("Cannot divide by zero");

                        operator = "";
                        newNumber = true;

                        return;
                    }

                    result = num1 / num2;
                    break;
            }

            display.setText(String.valueOf(result));

            operator = "";
            newNumber = true;
        }

        // Arithmetic Operators
        else if ("+-*/".contains(value) && value.length() == 1) {

            num1 = Double.parseDouble(display.getText());

            operator = value;

            history.setText(num1 + " " + operator);

            newNumber = true;
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new SimpleCalculator();
        });
    }
}
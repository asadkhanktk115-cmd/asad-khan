 

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField screen;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;
    private boolean startNewNumber = true; // Tracks if the next digit starts a new entry

    Calculator() {
        setTitle("Standard Calculator");
        setSize(350, 450);
        setLayout(new BorderLayout(10, 10));

        // Display Screen
        screen = new JTextField("0");
        screen.setFont(new Font("SansSerif", Font.BOLD, 35));
        screen.setEditable(false);
        
         
        screen.setHorizontalAlignment(JTextField.RIGHT);
        screen.setBackground(new Color(240, 240, 240));
        screen.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(screen, BorderLayout.NORTH);

        // Buttons Panel
        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
            "C", "±", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "=", ""
        };

        for (String text : buttons) {
            if (text.isEmpty()) {
                panel.add(new JLabel("")); // Spacer
                continue;
            }
            JButton b = new JButton(text);
            b.setFont(new Font("SansSerif", Font.PLAIN, 20));
            b.setFocusPainted(false);
            b.addActionListener(this);
            panel.add(b);
        }

        add(panel, BorderLayout.CENTER);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
    }

    private String formatOutput(double d) {
        // Fixes the ".0" issue: if it's a whole number, show it as an integer
        if (d == (long) d)
            return String.format("%d", (long) d);
        else
            return String.valueOf(d);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        // Number or Decimal clicked
        if (Character.isDigit(s.charAt(0)) || s.equals(".")) {
            if (startNewNumber) {
                screen.setText(s.equals(".") ? "0." : s);
                startNewNumber = false;
            } else {
                if (s.equals(".") && screen.getText().contains(".")) return;
                screen.setText(screen.getText() + s);
            }
        } 
        // Clear
        else if (s.equals("C")) {
            screen.setText("0");
            num1 = num2 = result = 0;
            startNewNumber = true;
        }
        // Operations
        else if (s.equals("=")) {
            num2 = Double.parseDouble(screen.getText());
            calculate();
            screen.setText(formatOutput(result));
            startNewNumber = true;
        } 
        else { // Operators (+, -, *, /)
            num1 = Double.parseDouble(screen.getText());
            operator = s.charAt(0);
            startNewNumber = true;
        }
    }

    private void calculate() {
        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/': 
                if (num2 != 0) result = num1 / num2;
                else screen.setText("Error");
                break;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        new Calculator().setVisible(true);
    }
}
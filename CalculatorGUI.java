import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {
    JTextField input;
    double num1 = 0, num2 = 0, result = 0;
    char operator;

    public CalculatorGUI() {
        setTitle("Calculator");
        input = new JTextField();
        input.setEditable(false);
        setLayout(new BorderLayout());
        add(input, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };
        for (String b : buttons) {
            JButton btn = new JButton(b);
            btn.addActionListener(this);
            panel.add(btn);
        }
        add(panel, BorderLayout.CENTER);

        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if (cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') {
            input.setText(input.getText() + cmd);
        } else if (cmd.equals("C")) {
            input.setText("");
            num1 = num2 = result = 0;
        } else if (cmd.equals("=")) {
            num2 = Double.parseDouble(input.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 != 0) result = num1 / num2;
                    else input.setText("Err");
                    return;
            }
            input.setText("" + result);
        } else {
            num1 = Double.parseDouble(input.getText());
            operator = cmd.charAt(0);
            input.setText("");
        }
    }
    public static void main(String[] args) {
        new CalculatorGUI();
    }
}

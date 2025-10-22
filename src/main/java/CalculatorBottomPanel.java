import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.EventObject;
import javax.swing.*;
import javax.swing.border.*;

public class CalculatorBottomPanel extends JPanel {

    CalculatorBottomPanel(CalculatorTopPanel topPanel) {
        Border border = BorderFactory.createEmptyBorder(0, 0, 5, 8);

        this.setBorder(border);
        this.setLayout(new GridLayout(4, 4, 2, 2));
        this.setBackground(Color.DARK_GRAY);

        String[] buttonLabels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "R", "=", "+",
        };

        for (String buttonLabel : buttonLabels) {

            JButton button = getJButton(buttonLabel);

            button.addActionListener(e -> {
                JButton input = (JButton) e.getSource();
                String inputStr = input.getText();

                if (!inputStr.matches("[-+*/=R]")) {
                    CalculatorLogic.setDisplayText(topPanel, inputStr);
                } else if (inputStr.equals("R")) {
                    CalculatorLogic.resetCalculator(topPanel);
                } else {
                    CalculatorLogic.setOperator(topPanel, inputStr);
                }
            });

            this.add(button);
        }
    }

    private static JButton getJButton(String buttonLabel) {
        JButton button = new JButton(buttonLabel);

        if (buttonLabel.matches("[-+/*]")) {
            button.setBackground(Color.ORANGE);
            button.setForeground(Color.DARK_GRAY);
        } else if (buttonLabel.matches("[=<]")) {
            button.setBackground(Color.BLACK);
            button.setForeground(Color.LIGHT_GRAY);
        }

        button.putClientProperty("JButton.buttonType", "roundRect");
        button.setFont(new Font("Ariel", Font.PLAIN, 14));
        button.setFocusPainted(false);
        return button;
    }
}


import java.awt.*;
import javax.swing.border.*;
import javax.swing.*;


public class CalculatorTopPanel extends JPanel {
    public JLabel calculatorText;

    CalculatorTopPanel() {
        Border border = BorderFactory.createEmptyBorder(0, 0, 5, 8);
        calculatorText = new JLabel("0");
        calculatorText.setHorizontalAlignment(JLabel.RIGHT);
        calculatorText.setHorizontalTextPosition(JLabel.RIGHT);
        calculatorText.setForeground(Color.LIGHT_GRAY);
        calculatorText.setFont(new Font("Calibri", Font.PLAIN, 26));

        this.setPreferredSize(new Dimension(280, 80));
        this.setBackground(Color.DARK_GRAY);
        this.setBorder(border);
        this.setLayout(new BorderLayout());
        this.add(calculatorText);
    }
}


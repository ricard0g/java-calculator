import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.*;

public class CalculatorFrame extends JFrame {
    CalculatorFrame() {
        this.setTitle("Calculator");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(280, 400);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.setResizable(false);
        this.getContentPane().setBackground(Color.DARK_GRAY);

        CalculatorTopPanel topPanel = new CalculatorTopPanel();
        CalculatorBottomPanel bottomPanel = new CalculatorBottomPanel(topPanel);

        this.add(topPanel, BorderLayout.NORTH);
        this.add(bottomPanel, BorderLayout.CENTER);
    }
}


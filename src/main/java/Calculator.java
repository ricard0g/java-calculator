import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import javax.swing.SwingUtilities;
import javax.swing.*;

public class Calculator {
    public static void main(String[] args) {
        try {
            FlatMacDarkLaf.setup();
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            CalculatorFrame calculator = new CalculatorFrame();
            calculator.setVisible(true);
        });
    }
}

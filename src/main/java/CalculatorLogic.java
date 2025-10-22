import javax.swing.*;

public class CalculatorLogic {
    private static boolean isNewNumber = true;
    private static double result;
    private static String pendingOperator;

    public static void setDisplayText(CalculatorTopPanel topPanel, String input) {
        if (isNewNumber) {
            topPanel.calculatorText.setText(input);
            isNewNumber = false;
        } else {
            topPanel.calculatorText.setText(topPanel.calculatorText.getText() + input);
        }
    }

    public static void setOperator(CalculatorTopPanel topPanel, String operatorInput) {
        System.out.println("This is the pending operator --> " + pendingOperator);
        if (pendingOperator != null) {
            setResult(topPanel, pendingOperator);
            pendingOperator = operatorInput;
        } else {
            result = Double.parseDouble(topPanel.calculatorText.getText());
            pendingOperator = operatorInput;
            System.out.println(result);
        }
        isNewNumber = true;
    }

    public static void setResult(CalculatorTopPanel topPanel, String pendingOperator) {
        switch (pendingOperator) {
            case "-":
                result = result - Double.parseDouble(topPanel.calculatorText.getText());
                isNewNumber = true;
                setDisplayText(topPanel, String.valueOf(result));
                break;
            case "+":
                result = result + Double.parseDouble(topPanel.calculatorText.getText());
                isNewNumber = true;
                setDisplayText(topPanel, String.valueOf(result));
                break;
            case "*":
                result = result * Double.parseDouble(topPanel.calculatorText.getText());
                isNewNumber = true;
                setDisplayText(topPanel, String.valueOf(result));
                break;
            case "/":
                result = result / Double.parseDouble(topPanel.calculatorText.getText());
                isNewNumber = true;
                setDisplayText(topPanel, String.valueOf(result));
                break;
        }
    }

    public static void resetCalculator(CalculatorTopPanel topPanel) {
        pendingOperator = null;
        isNewNumber = true;
        result = 0;
        topPanel.calculatorText.setText("0");
    }
}

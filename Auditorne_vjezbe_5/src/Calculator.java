import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator {
    private JTextField ResultTextField;
    private JButton SevenButton;
    private JButton EightButton;
    private JButton NineButton;
    private JButton DivisonButton;
    private JButton SumButton;
    private JButton ThreeButton;
    private JButton SubtractionButton;
    private JButton SixButton;
    private JButton ZeroButton;
    private JButton TwoButton;
    private JButton FiveButton;
    private JButton FourButton;
    private JButton OneButton;
    private JButton ACbutton;
    private JButton CommaButton;
    private JButton EqualsButton;
    private JButton AbsButton;
    private JButton PercentButton;
    private JButton MultiplicationButton;
    private JButton ModuloButton;
    private JPanel CalculatorPanel;

    private double firstNumber=0;
    private double secondNumber=0;
    private String operator="";
    private boolean isNewOperation = true;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        frame.setContentPane(new Calculator().CalculatorPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);




    }
    private void clear(){
        ResultTextField.setText("0");
        firstNumber=0;
        secondNumber=0;
        operator="";
        isNewOperation=true;
    }

    private void calculateResult(){
        secondNumber=getDisplayedNumber();
        double result = switch(operator){
            case "+" -> firstNumber+secondNumber;
            case "-" -> firstNumber-secondNumber;
            case "*" -> firstNumber*secondNumber;
            case "/" -> secondNumber!=0 ? firstNumber/secondNumber : 0;
            case "%" -> firstNumber%secondNumber;
            default -> 0;
        };
        ResultTextField.setText(String.valueOf(result));
        firstNumber=result;
        operator="";
        isNewOperation=true;
    }

    private void setOperator(String op){
        if(!operator.isEmpty()){
            calculateResult();
        }
        firstNumber=getDisplayedNumber();
        operator=op;
        isNewOperation=true;
    }



    public Calculator(){
        ActionListener numberListener= new NumberListener();
        ZeroButton.addActionListener(numberListener);
        OneButton.addActionListener(numberListener);
        TwoButton.addActionListener(numberListener);
        ThreeButton.addActionListener(numberListener);
        FourButton.addActionListener(numberListener);
        FiveButton.addActionListener(numberListener);
        SixButton.addActionListener(numberListener);
        SevenButton.addActionListener(numberListener);
        EightButton.addActionListener(numberListener);
        NineButton.addActionListener(numberListener);

        CommaButton.addActionListener(e -> addDecimalPoint());



        SumButton.addActionListener(e -> setOperator("+"));
        SubtractionButton.addActionListener(e -> setOperator("-"));
        MultiplicationButton.addActionListener(e -> setOperator("*"));
        DivisonButton.addActionListener(e -> setOperator("/"));
        ModuloButton.addActionListener(e -> setOperator("%"));
        PercentButton.addActionListener(e -> applyPercent());
        AbsButton.addActionListener(e -> applyAbs());

        EqualsButton.addActionListener(e->calculateResult());
        ACbutton.addActionListener(e->clear());
        ResultTextField.setHorizontalAlignment(SwingConstants.RIGHT);


    }
    private class NumberListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            String value = ((JButton)e.getSource()).getText();
            if(isNewOperation){
                ResultTextField.setText(value);
                isNewOperation=false;
            }else{
                ResultTextField.setText(ResultTextField.getText()+value);
            }
        }
    }
    private double getDisplayedNumber() {
        return Double.parseDouble(
                ResultTextField.getText().replace(',', '.')
        );
    }

    private void addDecimalPoint() {
        String value = ResultTextField.getText();

        if (isNewOperation) {
            ResultTextField.setText("0,");
            isNewOperation = false;
        } else if (!value.contains(",")) {
            ResultTextField.setText(value + ",");
        }
    }

    private void applyAbs() {
        double value = getDisplayedNumber();
        ResultTextField.setText(String.valueOf(Math.abs(value)).replace('.', ','));
    }

    private void applyPercent() {
        double value = getDisplayedNumber();
        ResultTextField.setText(String.valueOf(value / 100).replace('.', ','));
    }
}

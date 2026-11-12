import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    private JPanel panel;
    private JLabel unosLabel;
    private JTextField UnosText;
    private JLabel poruka;
    private JButton klikButton;

    public GUI() {
        klikButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text=UnosText.getText();
                poruka.setText("Hello,"+text+"!");

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("GUI");
        frame.setContentPane(new GUI().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(400,150);
        frame.setVisible(true);

    }

}

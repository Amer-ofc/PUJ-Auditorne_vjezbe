import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Konverzija_valuta {
    private JPanel panel;
    private JTextField unosKM;
    private JComboBox izborVal;
    private JButton konvertDugme;
    private JLabel ispisIznosa;
    private JTextArea unesiteTrenutnuValutuTextArea;
    private JComboBox ValutuZaPretvaranje;


    public Konverzija_valuta() {
        izborVal.addItem("USD");
        izborVal.addItem("EUR");
        izborVal.addItem("GBP");
        ValutuZaPretvaranje.addItem("USD");
        ValutuZaPretvaranje.addItem("EUR");
        ValutuZaPretvaranje.addItem("GBP");
        konvertDugme.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                konvertujValutu();
            }
        });
    }


    public static void main(String[] args) {
        JFrame frame = new JFrame("Konverzija_valuta");
        frame.setContentPane(new Konverzija_valuta().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);


    }

    private void konvertujValutu(){
        String tekst = unosKM.getText().trim();

        tekst = tekst.replace(" ", "");

        if(tekst.isEmpty()){
            JOptionPane.showMessageDialog(null, "Unesite ispravan pozitivan iznos!");
        }
        try{
            double iznos = Double.parseDouble(tekst);

            if(!Double.isFinite(iznos) || iznos<0){
                JOptionPane.showMessageDialog(null, "Unesite ispravan pozitivan iznos!");
                return;

            }
            String valuta = (String) izborVal.getSelectedItem();
            String valutaPretvaranje = (String) ValutuZaPretvaranje.getSelectedItem();
            double kurs =0;
            double kursPretvaranje =0;

            switch(valuta){
                case "USD" :
                    kurs = 0.55;
                    break;
                    case "EUR" :
                        kurs = 0.51;
                        break;
                        case "GBP" :
                            kurs = 0.43;
                            break;

            }
            switch(valutaPretvaranje){
                case "USD":
                    kursPretvaranje = 0.55;
                    break;
                    case "EUR":
                        kursPretvaranje = 0.51;
                        break;
                        case "GBP":
                            kursPretvaranje = 0.43;
                            break;
            }
            double rezultat = iznos / kurs * kursPretvaranje ;
            ispisIznosa.setText(String.format("%.2f %s",rezultat,valutaPretvaranje));
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null, "Unesite ispravan numericki iznos!");
        }
    }


}

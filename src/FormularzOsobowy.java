import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularzOsobowy extends JFrame {

    private JLabel lblImie;
    private JTextField txtImie;
    private JLabel lblNazwisko;
    private JTextField txtNazwisko;
    private JButton btnWyswietl;
    private JLabel lblWynik;

    public FormularzOsobowy() {
        // Ustawienia okna
        setTitle("Formularz Osobowy (FlowLayout)");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Tworzymy panel z FlowLayout wyrównanym do prawej, odstępy 10px
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        //definiuję kontrolki
        lblImie = new JLabel("Imię: ");
        txtImie = new JTextField(10);
        lblNazwisko = new JLabel("Nazwisko: ");
        txtNazwisko = new JTextField(10);
        btnWyswietl = new JButton("Kliknij mnie");
        lblWynik = new JLabel("---");

        btnWyswietl.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String imie = txtImie.getText();
                String nazwisko = txtNazwisko.getText();
                lblWynik.setText(imie + " " + nazwisko);
            }
        });

        panel.add(lblImie);
        panel.add(txtImie);
        panel.add(lblNazwisko);
        panel.add(txtNazwisko);
        panel.add(btnWyswietl);
        panel.add(lblWynik);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FormularzOsobowy();
    }
}
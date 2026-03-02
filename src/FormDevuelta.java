import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class FormDevuelta extends JFrame{

    public FormDevuelta(){
        setSize(400,400);
        setTitle("calculo de una devuelta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominacion");

        lblDenominacion.setBounds(10,10,100,25);
        add(lblDenominacion);

        JComboBox cmbDenominacion= new JComboBox();
        cmbDenominacion.setBounds(120,10,100,25);
        add(cmbDenominacion);




    }
}

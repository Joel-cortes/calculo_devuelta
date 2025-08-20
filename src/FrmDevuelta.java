import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmDevuelta extends JFrame {

    // Arreglo con valores fijos de la moneda colombiana
    private int[] denominaciones=new int[] {100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
    private int[] existencias=new int[denominaciones.length];
    private String[] encabezados=new String[]{"Cantidad","Presentacion","Denominacion"};
    private JComboBox cmbDenominacion;
    private JTextField txtExistencia;
    private JTextField txtDevuelta;


    // metodo cosntructor
    public FrmDevuelta() {
        setTitle("Calculo de Devuelta");
        setSize(500,400);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null); //Anular diseño predeterminado

        // Se agrega el titulo Denominacion
        JLabel lblDenominacion=new JLabel("Denominacion:"); //Declarar
        lblDenominacion.setBounds(100, 10, 100, 25); //Ubicar
        getContentPane().add(lblDenominacion); //Agregar
        
        // Lista vacia
        cmbDenominacion=new JComboBox(); //Declarar
        cmbDenominacion.setBounds(200, 10, 100, 25); //Ubicar
        getContentPane().add(cmbDenominacion); //Agregar

        // Pasar las denominaciones entero a texto
        String[] strDenominaciones= new String[denominaciones.length];
        for (int i=0; i<denominaciones.length; i++){
                strDenominaciones[i]= String.valueOf(denominaciones[i]);
        }

        // Asignar el modelo de datos a la lista desplegable
        cmbDenominacion.setModel(new DefaultComboBoxModel(strDenominaciones));

        // Agregar boton
        JButton btnActualizarExistencia=new JButton("Actualizar Existencia: "); //Declarar
        btnActualizarExistencia.setBounds(10, 40, 180, 25); //Ubicar
        getContentPane().add(btnActualizarExistencia); //Agregar

        // Cuadro de texto
        txtExistencia=new JTextField();
        txtExistencia.setBounds(200, 40, 100, 25); //Ubicar
        getContentPane().add(txtExistencia); //Agregar  
        
        // Eventos para la lectura de las existencias
        cmbDenominacion.addActionListener(new ActionListener(){

            @OverrideconsultarActualExistencia()
            public void actionPerformed(ActionEvent e) {
                consultarActualExistencia();
            }
        });

        btnActualizarExistencia.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarExistencia();
            }
            
        });

        JLabel lblDevuelta=new JLabel("Valor a devolver:"); //Declarar
        lblDevuelta.setBounds(10, 70, 150, 25); //Ubicar
        getContentPane().add(lblDevuelta);

        txtDevuelta=new JTextField();
        txtDevuelta.setBounds(170, 70, 100, 25); //Ubicar
        getContentPane().add(txtDevuelta);

        JButton btnDevuelta=new JButton("Calcular devuelta: "); //Declarar
        btnDevuelta.setBounds(280, 70, 150, 25); //Ubicar
        getContentPane().add(btnDevuelta);

        JTable tblDevuelta=new JTable();
        JScrollPane spDevuelta=new JScrollPane(tblDevuelta);
        spDevuelta.setBounds(10, 100, 480, 250); //Ubicar
        getContentPane().add(spDevuelta);

        DefaultTableModel dtmDevuelva=new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(dtmDevuelta);
    }

    private void consultarActualExistencia() {
        int existencia=existencias[cmbDenominacion.getSelectedIndex()];
        txtExistencia.setText(String.valueOf(existencia));
    }

    private void actualizarExistencia(){
        existencias[cmbDenominacion.getSelectedIndex()] = Integer.parseInt(txtExistencia.getText());
    }

}

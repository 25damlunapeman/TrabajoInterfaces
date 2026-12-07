package app;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;


public class Ventana2 extends JPanel{
	private JComboBox<String> cmbSocio;
	private JComboBox<String> cmbActividad;
	private JComboBox<String> cmbdia;
	private JTextField txtPlazas;
	
	public Ventana2() {

        JPanel panel = new JPanel(new GridBagLayout());
        this.setLayout(new BorderLayout());
        add(panel,BorderLayout.NORTH);
        
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
		
		
		String[] columnas= {"Actividades", "Aforo"};
		Object[][] filas= {
				{"Yoga", "20"},
				{"Spinning", "15"},
				{"Pilates","25"},
				{"CrossFit","10"}
		};
		
        JTable tabla = new JTable(filas, columnas);
        tabla.setRowHeight(25);
        JScrollPane scrollTabla = new JScrollPane(tabla);
        add(scrollTabla, BorderLayout.CENTER);
		
        JPanel panelFormulario= new JPanel();
        
        panelFormulario.add(scrollTabla,BorderLayout.CENTER);
        panelFormulario.add(panel,BorderLayout.CENTER);
        
        add(panelFormulario,BorderLayout.CENTER);
		
        // Fila 0: etiqueta.
        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Socio:"), c);
 
        // Fila 0: casilla.
        c.gridx = 1;
        cmbSocio = new JComboBox<>();
        panel.add(cmbSocio,c);
      
        // Fila 1: etiqueta.
        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Actividades:"), c);
  
        // Fila 1: casilla.
        String[] actividades = {"","Yoga", "Spinning", "Pilates", "CrossFit"};
        cmbActividad = new JComboBox<String>(actividades);
        c.gridx = 1;
        panel.add(cmbActividad,c);
        
        // Fila 2: etiqueta.
        c.gridx = 0;
        c.gridy = 2;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Dia:"), c);
  
        // Fila 2: casilla.
        String[] dias = {"","Lunes", "Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};
        cmbdia = new JComboBox<String>(dias);
        c.gridx = 1;
        panel.add(cmbdia,c);
        
        // Fila 3: etiqueta.
        c.gridx = 0;
        c.gridy = 3;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Numero plazas a reservar:"), c);
 
        // Fila 3: campo.
        txtPlazas = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtPlazas, c);
 
        
	}
	public void añadirSocio(String nombre, String apellidos) {
        cmbSocio.addItem(nombre + " " + apellidos);
    }
	  public static void main(String[] args) {
		  Ventana2 ventana = new Ventana2(); 
		  ventana.setVisible(true);
	    }

}

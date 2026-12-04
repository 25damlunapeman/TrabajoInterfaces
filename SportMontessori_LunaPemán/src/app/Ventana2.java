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


public class Ventana2 extends JFrame{
	
	
	public Ventana2() {
		setTitle("Actividades y reservas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        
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
		
		
        // Fila 0: etiqueta.
        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Socio:"), c);
 
        // Fila 0: campo.
        c.gridx = 1;
        String[] socios = {};
       /* cmbSocioExistente = new JComboBox<String>(socios);
        panel.add(cmbSocioExistente, c);
        
        */
        
        
        
		pack();
        setLocationRelativeTo(null);
	}

	  public static void main(String[] args) {
	        new Ventana2().setVisible(true);
	    }

}

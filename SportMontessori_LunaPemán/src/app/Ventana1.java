package app;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

public class Ventana1 extends JFrame{
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtEdad;
    private JCheckBox chkBasica;
    private JCheckBox chkCompleta;
    private JCheckBox chkEstudiante;
    private JTable tablaSocios;
 
    public Ventana1() {
        setTitle("Formulario de datos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        JPanel panel = new JPanel(new GridBagLayout());
        setContentPane(panel);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
 
        // Fila 0: etiqueta.
        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Nombre:"), c);
 
        // Fila 0: campo.
        txtNombre = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtNombre, c);
 
        // Fila 1: etiqueta.
        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Apellidos:"), c);
 
        // Fila 1: campo.
        txtApellidos = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtApellidos, c);
 
        // Fila 2: etiqueta.
        c.gridx = 0;
        c.gridy = 2;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Teléfono:"), c);
 
        // Fila 2: campo.
        txtTelefono = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtTelefono, c);
        
        // Fila 3: etiqueta.
        c.gridx = 0;
        c.gridy = 3;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Edad:"), c);
 
        // Fila 3: campo.
        txtEdad = new JTextField(20);
        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtEdad, c);
        
        // Fila 4: etiqueta.
        c.gridx = 0;
        c.gridy = 4;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Tipo de cuota:"), c);
 
        // Fila 4: casilla.
        chkBasica = new JCheckBox("Básica");
        c.gridx = 1;
        panel.add(chkBasica, c);
        // Fila 4: casilla.
        chkCompleta = new JCheckBox("Completa");
        c.gridx = 2;
        panel.add(chkCompleta, c);
        // Fila 4: casilla.
        chkEstudiante = new JCheckBox("Estudiante");
        c.gridx = 3;
        panel.add(chkEstudiante, c);
        
        // Fila 5: botón.
        JButton btnGuardar = new JButton("Guardar");
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(btnGuardar, c);
 
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cuota = null;
                if (chkBasica.isSelected()) {
                    cuota = "Básica";
                } 
                else if (chkCompleta.isSelected()){
                	cuota = "Completa";
                }
                else if (chkEstudiante.isSelected()){
                	cuota = "Estudiante";
                }
                
                String mensaje = "Nombre: " + txtNombre.getText()
                        + "\nApellidos: " + txtApellidos.getText()
                        + "\nTeléfono: " + txtTelefono.getText()
                        + "\nEdad: " + txtEdad.getText()
                        + "\nTipo de cuota: " + cuota;
                JOptionPane.showMessageDialog(
                        Ventana1.this, mensaje);
            }
        });
        
        JButton btnAlta= new JButton("Alta");
        c.gridx=1;
        c.gridy=5;
        c.gridwidth=1;
        c.fill=GridBagConstraints.HORIZONTAL;
        panel .add(btnAlta,c);
        
        btnAlta.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
 
        pack();
        setLocationRelativeTo(null);
    }
 
    public static void main(String[] args) {
        new Ventana1().setVisible(true);
    }
}


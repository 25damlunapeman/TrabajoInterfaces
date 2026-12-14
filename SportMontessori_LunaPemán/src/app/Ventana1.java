package app;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class Ventana1 extends JPanel{
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtEdad;
   
    private JComboBox<String> cmbCuota;
    
    public JTable tablaVentana1;
    
    public DefaultTableModel modeloVentana1;
 
    private static Ventana2 panelActividades;
   
    public Ventana1(Ventana2 panelActividades) {  
    	this.panelActividades = panelActividades;
        
        JPanel panel = new JPanel(new GridBagLayout());
        setLayout(new BorderLayout());
        add(panel,BorderLayout.SOUTH);
        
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
        String[] cuotas = {"","Básica", "Completa", "Estudiante"};
        cmbCuota = new JComboBox<String>(cuotas);
        c.gridx = 1;
        panel.add(cmbCuota,c);
        
        // Tabla
        String[] columnas = {"Nombre", "Apellidos","Teléfono","Edad","Cuota"};
        modeloVentana1 = new DefaultTableModel(columnas, 0) {
        	
            @Override
            public boolean isCellEditable(int fila, int columna) {

                /*como siempre devuelve falso es para que no se pueda editar directamente
            	sobre la tabla  y que las modificaciones se realizan con el formulario.*/
                return false;
            }
        };
        
        JTable tablaVentana1 = new JTable(modeloVentana1);
        JScrollPane scroll = new JScrollPane(tablaVentana1);
        add(scroll,BorderLayout.CENTER);
        
        tablaVentana1.setRowHeight(25);
        
        //permitir seleccionar una sola fila.
        tablaVentana1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        
        // Fila 5: botón alta.
        JButton btnAlta = new JButton("Alta");
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(btnAlta, c);
 
        btnAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	
            	//comprobar que los campos no esten vacios
            	if (!comprobarCampos()) {
                    return;
                }

                String nombre=txtNombre.getText().toString();
                String apellidos=txtApellidos.getText().toString();
                String telefono=txtTelefono.getText().toString();
                String edad=txtEdad.getText().toString();
                String cuotas=cmbCuota.getSelectedItem().toString();
                
                if(existe(nombre,apellidos,telefono)) {
                	return;
                }
                modeloVentana1.addRow(new Object[]{nombre,apellidos,telefono,edad,cuotas});
                panelActividades.añadirSocio(nombre, apellidos);
            }
        });
        // Fila 5: botón modificar.
        JButton btnModificar = new JButton("Modificar");
        c.gridx = 1;
        c.gridy = 5;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(btnModificar, c);
        
        // Detectar cambios en la selección de filas.
        tablaVentana1.getSelectionModel().addListSelectionListener(
                new ListSelectionListener() {

			@Override
			public void valueChanged(ListSelectionEvent arg0) {
				int fila= tablaVentana1.getSelectedRow();
				
				/*si no hay ninguna fila seleccionada que avise que esta vacia 
            	y que tiene que elegir una*/
				if(fila ==-1) {
					return;
				}
            	txtNombre.setText(modeloVentana1.getValueAt(fila, 0).toString());
            	txtApellidos.setText(modeloVentana1.getValueAt(fila, 1).toString());
            	txtTelefono.setText(modeloVentana1.getValueAt(fila, 2).toString());
            	txtEdad.setText(modeloVentana1.getValueAt(fila, 3).toString());
                cmbCuota.setSelectedItem(modeloVentana1.getValueAt(fila, 4));
			}
        });
 
        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	int fila= tablaVentana1.getSelectedRow();
            	
            	/*si no hay ninguna fila seleccionada que avise que esta vacia 
            	y que tiene que elegir una*/
            	if(fila ==-1) {
            		mostrarAviso("Selecciona un socio");
            		return;
            	}
            	           	
                String nombreActualizado=txtNombre.getText();
                String apellidosActualizados=txtApellidos.getText().toString();
                String telefono=txtApellidos.getText().toString();
                String edad=txtEdad.getText().toString();
                String cuotas=cmbCuota.getSelectedItem().toString();
                
                modeloVentana1.setValueAt(nombreActualizado, fila, 0);
                modeloVentana1.setValueAt(apellidosActualizados, fila, 1);
                modeloVentana1.setValueAt(telefono, fila, 2);
                modeloVentana1.setValueAt(edad, fila, 3);
                modeloVentana1.setValueAt(cuotas, fila, 4);
                
                panelActividades.modificarSocio(nombreActualizado, apellidosActualizados);
            }
        });
     // Fila 5: botón eliminar.
        JButton btnEliminar = new JButton("Eliminar");
        c.gridx = 2;
        c.gridy = 5;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(btnEliminar, c);
 
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	int fila = tablaVentana1.getSelectedRow();

            	/*si no hay ninguna fila seleccionada que avise que esta vacia 
            	y que tiene que elegir una*/
                if (fila == -1) {
                    mostrarAviso("Selecciona el socio que quieres eliminar.");
                    return;
                }

                String nombre = modeloVentana1.getValueAt(fila, 0).toString();
                String apellidos = modeloVentana1.getValueAt(fila, 1).toString();

                int respuesta = JOptionPane.showConfirmDialog(
                        Ventana1.this,
                        "¿Quieres eliminar a " + nombre + "?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION);

                if (respuesta == JOptionPane.YES_OPTION) {
                	//elimina la fila
                    modeloVentana1.removeRow(fila);
                    //vacia el formulario al eliminar esa fila
                    tablaVentana1.clearSelection();

                    txtNombre.setText("");
                    txtApellidos.setText("");
                    txtTelefono.setText("");
                    txtEdad.setText("");
                    cmbCuota.setSelectedIndex(0);
                    // para que txtNombre reciba el foco del teclado
                    txtNombre.requestFocusInWindow();
                }
                
                panelActividades.eliminarSocio(nombre, apellidos);
            }
        });

        
        
    }
    private boolean existe(String nombre, String apellidos,String telefono) {
    	//recorre toda la tabla
    	 for (int i = 0; i < modeloVentana1.getRowCount(); i++) {

              String nombreTabla = modeloVentana1.getValueAt(i, 0).toString();
              String apellidosTabla = modeloVentana1.getValueAt(i, 1).toString();
              String telefonoTabla = modeloVentana1.getValueAt(i, 2).toString();

              if (telefono.equals(telefonoTabla)) {
                  mostrarAviso("Ya existe un socio con ese teléfono");
                  return true;
              }

              if (nombre.equalsIgnoreCase(nombreTabla) && apellidos.equalsIgnoreCase(apellidosTabla)) {
                  mostrarAviso("Ya existe un socio con ese nombre y apellidos");
                  return true;
              }
          }

          return false;
    }
    private boolean comprobarCampos() {
    	String nombre = txtNombre.getText().toString();
    	String apellidos=txtApellidos.getText().toString();
        String telefono=txtTelefono.getText().toString();
        String edad=txtEdad.getText().toString();
        String cuotas=cmbCuota.getSelectedItem().toString();
         
        if (nombre.isEmpty()) {
            mostrarAviso("Escribe el nombre del socio.");
            //sirve para que el cursor aparezca en la casilla para escribir directamente
            txtNombre.requestFocusInWindow();
            return false;
        }
        
        if (apellidos.isEmpty()) {
            mostrarAviso("Escribe el apellido del socio.");
            //sirve para que el cursor aparezca en la casilla para escribir directamente
            txtApellidos.requestFocusInWindow();
            return false;
        }
        
        if (telefono.isEmpty()) {
            mostrarAviso("Escribe el telefono del socio.");
            //sirve para que el cursor aparezca en la casilla para escribir directamente
            txtTelefono.requestFocusInWindow();
            return false;
        }
        
        if (edad.isEmpty()) {
            mostrarAviso("Escribe la edad del socio.");
            //sirve para que el cursor aparezca en la casilla para escribir directamente
            txtEdad.requestFocusInWindow();
            return false;
        }
        if (cuotas.isEmpty()) {
            mostrarAviso("Escribe el tipo de cuota del socio.");
            //sirve para que el cursor aparezca en la casilla para escribir directamente
            txtEdad.requestFocusInWindow();
            return false;
        }

        return true;
    	
    }
    private void mostrarAviso(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Revisa los datos",
                JOptionPane.WARNING_MESSAGE);
    }
    
    public static void main(String[] args) {
		Ventana1 ventana = new Ventana1(panelActividades); 
		ventana.setVisible(true);
	}

}


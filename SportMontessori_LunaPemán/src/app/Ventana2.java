package app;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;


public class Ventana2 extends JPanel{
	private JComboBox<String> cmbSocio;
	private JComboBox<String> cmbActividad;
	private JComboBox<String> cmbdia;
	private JTextField txtPlazas;
	private JComboBox<String> cmbOpciones;
	
	public JTable tablaVentana2;
    
    public DefaultTableModel modeloVentana2;
    
    private int plazasYoga = 20;
    private int plazasSpinning = 15;
    private int plazasPilates = 25;
    private int plazasCrossFit = 10;
    
    int reservasYoga=0;
    int reservasSpinning=0;
    int reservasPilates=0;
    int reservasCrossFit=0;
    
    private static Ventana3 panelGraficos;
    
	public Ventana2(Ventana3 panelGraficos) {
		this.panelGraficos = panelGraficos;
		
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
        add(scrollTabla, BorderLayout.NORTH);
		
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
        
        // Fila 4: etiqueta.
        c.gridx = 0;
        c.gridy = 4;
        c.weightx = 0.0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Opción:"), c);
  
        // Fila 4: casilla.
        String[] opcion = {"A - Lineas y puntos", "B - barras horizontales"};
        cmbOpciones = new JComboBox<String>(opcion);
        c.gridx = 1;
        panel.add(cmbOpciones,c);
        
        // Tabla
        String[] col = {"Socio", "Actividades","Día","Plazas"};
        modeloVentana2 = new DefaultTableModel(col, 0) {
        	
            @Override
            public boolean isCellEditable(int fila, int columna) {

                /*como siempre devuelve falso es para que no se pueda editar directamente
            	sobre la tabla  y que las modificaciones se realizan con el formulario.*/
                return false;
            }
        };
        
        JTable tablaVentana2 = new JTable(modeloVentana2);
        JScrollPane scroll = new JScrollPane(tablaVentana2);
        add(scroll,BorderLayout.EAST);
        
        tablaVentana2.setRowHeight(25);
        
        //permite seleccionar una sola fila.
        tablaVentana2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
 
        
        // Fila 5: botón reservar.
        JButton btnReservar = new JButton("Reservar");
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(btnReservar, c);
 
        btnReservar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String socio=cmbSocio.getSelectedItem().toString();
                String actividad=cmbActividad.getSelectedItem().toString();
                String dia=cmbdia.getSelectedItem().toString();
                String plazas=txtPlazas.getText().toString();
                String opcion=cmbOpciones.getSelectedItem().toString();
                
                int plazasReservadas= Integer.parseInt(plazas);
                
                if(actividad.equalsIgnoreCase("Yoga")) {
                	if(plazasReservadas > plazasYoga) {
                		JOptionPane.showMessageDialog(Ventana2.this, 
                				"No es posible realizar la reserva ya que no hay plazas disponibles");
                		return;
                	}
                	plazasYoga -= plazasReservadas;
                	reservasYoga++;
                }
                else if(actividad.equalsIgnoreCase("Spinning")) {
                	if(plazasReservadas > plazasSpinning) {
                		JOptionPane.showMessageDialog(Ventana2.this, 
                				"No es posible realizar la reserva ya que no hay plazas disponibles");
                		return;
                	}
                	plazasSpinning -= plazasReservadas;
                	reservasSpinning++;
                }
                else if(actividad.equalsIgnoreCase("Pilates")) {
                	if(plazasReservadas > plazasPilates) {
                		JOptionPane.showMessageDialog(Ventana2.this, 
                				"No es posible realizar la reserva ya que no hay plazas disponibles");
                		return;
                	}
                	plazasPilates -= plazasReservadas;
                	reservasPilates++;
                }
                else if(actividad.equalsIgnoreCase("CrossFit")) {
                	if(plazasReservadas > plazasCrossFit) {
                		JOptionPane.showMessageDialog(Ventana2.this, 
                				"No es posible realizar la reserva ya que no hay plazas disponibles");
                		return;
                	}
                	plazasCrossFit -= plazasReservadas;
                	reservasCrossFit++;
                }
                panelGraficos.actualizarGraficosOpcionB(reservasYoga, reservasSpinning, reservasPilates, reservasCrossFit);
                panelGraficos.actualizarGraficosOpcionA(dia);
                panelGraficos.opciones(opcion);
                
                JOptionPane.showMessageDialog(
                        Ventana2.this,
                        "Reserva realizada"
                        +"\nSocio: " + socio
                        +"\nActividad: " + actividad
                        +"\nDía: " + dia
                        +"\nPlazas: "+ plazas);
                
                modeloVentana2.addRow(new Object[]{socio, actividad, dia, plazas});
                
            
            }
        });
        
        // Fila 5: botón eliminar.
        JButton btnEliminar = new JButton("Eliminar");
        c.gridx = 1;
        c.gridy = 5;
        c.gridwidth = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(btnEliminar, c);
 
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	int fila = tablaVentana2.getSelectedRow();
            	
            	 String socio = modeloVentana2.getValueAt(fila, 0).toString();;
                 String actividad = modeloVentana2.getValueAt(fila, 1).toString();
                 String dia=modeloVentana2.getValueAt(fila, 2).toString();
                 String plazas = modeloVentana2.getValueAt(fila, 3).toString();

                 int respuesta = JOptionPane.showConfirmDialog(
                         Ventana2.this,
                         "¿Quieres eliminar la reserva de " + socio + "?",
                         "Confirmar eliminación",
                         JOptionPane.YES_NO_OPTION);       
                 
                 int plazasReservadas= Integer.parseInt(plazas);
                 
                 if(actividad.equalsIgnoreCase("Yoga")) {
                 	plazasYoga += plazasReservadas;
                 	reservasYoga--;
                 }
                 else if(actividad.equalsIgnoreCase("Spinning")) {
                 	plazasSpinning += plazasReservadas;
                 	reservasSpinning--;
                 }
                 else if(actividad.equalsIgnoreCase("Pilates")) {
                 	plazasPilates += plazasReservadas;
                 	reservasPilates--;
                 }
                 else if(actividad.equalsIgnoreCase("CrossFit")) {
                    plazasCrossFit += plazasReservadas;
                 	reservasCrossFit--;
                 }
                 panelGraficos.actualizarGraficosOpcionB(reservasYoga, reservasSpinning, reservasPilates, reservasCrossFit);
                 panelGraficos.actualizarGraficosOpcionA(dia);
                 if (respuesta == JOptionPane.YES_OPTION) {
                	 //elimina la fila
                     modeloVentana2.removeRow(fila);
                     //vacia el formulario al eliminar esa fila
                     tablaVentana2.clearSelection();
                 }
            }
       });
        
	}
	//devuelven las plazas libres de cada actividad a la ventana4
	public int getPlazasYoga() {
	    return plazasYoga;
	}

	public int getPlazasSpinning() {
	    return plazasSpinning;
	}

	public int getPlazasPilates() {
	    return plazasPilates;
	}

	public int getPlazasCrossFit() {
	    return plazasCrossFit;
	}
	
	public void añadirSocio(String nombre, String apellidos) {
		String socio= nombre + " "+ apellidos;
        cmbSocio.addItem(socio);
    }
	public void eliminarSocio(String nombre, String apellidos) {
		String socio= nombre + " "+ apellidos;
        cmbSocio.removeItem(socio);
    }
	public void modificarSocio(String nombreActualizado, String apellidosActualizados) {
		String socioActual= nombreActualizado + " "+ apellidosActualizados;
		for (int i = 0; i < cmbSocio.getItemCount(); i++) {
			cmbSocio.removeItemAt(i);
			cmbSocio.insertItemAt(socioActual, i);
		}
    }
	public static void main(String[] args) {
		Ventana2 ventana = new Ventana2(panelGraficos); 
		ventana.setVisible(true);
	}

}

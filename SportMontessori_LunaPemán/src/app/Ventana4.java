package app;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Ventana4 extends JPanel{
	private JComboBox<String> cmbActividadVerPorcentaje;
	private static Ventana2 panelActividades;
	
	public Ventana4(Ventana2 panelActividades) {
		this.panelActividades = panelActividades;
		JPanel panel = new JPanel(new GridBagLayout());
        setLayout(new BorderLayout());
        add(panel,BorderLayout.NORTH);
        
        String[] actividades= {"Yoga", "Spinning","Pilates","CrossFit"};
        
        cmbActividadVerPorcentaje= new JComboBox<String>(actividades);
        
        JButton btnVerPorcentaje= new JButton("Mostrar porcentaje");
        btnVerPorcentaje.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String actividad = cmbActividadVerPorcentaje.getSelectedItem().toString();
				int porcentaje=0;
				if(actividad.equalsIgnoreCase("Yoga")) {
					porcentaje=panelActividades.getReservasYoga() *100/20;
                }
                else if(actividad.equalsIgnoreCase("Spinning")) {
                	porcentaje=panelActividades.getReservasSpinning()() *100/20;
                }
                else if(actividad.equalsIgnoreCase("Pilates")) {
                	porcentaje=panelActividades.getReservasPilates()() *100/20;
                }
                else if(actividad.equalsIgnoreCase("CrossFit")) {
                	porcentaje=panelActividades.getReservasYoga() *100/20;
                }
				
			}
		});
		
        add(cmbActividadVerPorcentaje,BorderLayout.NORTH);
        add(btnVerPorcentaje,BorderLayout.NORTH);
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

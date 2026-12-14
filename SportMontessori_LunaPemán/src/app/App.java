package app;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class App {
	public static void main(String[] args) {
		
		JFrame ventanaPrincipal = new JFrame("Ventana Principal");
		ventanaPrincipal.setSize(1300,1000);
		ventanaPrincipal.setLayout(new BorderLayout());
		ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JMenuBar barraMenu= new JMenuBar();
		JMenu menu= new JMenu("Opciones");
		barraMenu.add(menu);
		ventanaPrincipal.setJMenuBar(barraMenu);
		JTabbedPane panel= new JTabbedPane();
		
		Ventana3 panelGraficos=new Ventana3();
		Ventana2 panelActividades=new Ventana2(panelGraficos);
		Ventana1 panelSocios = new Ventana1(panelActividades);
		Ventana4 panelOcupacion=new Ventana4(panelActividades);
	
		panel.addTab("Gestion de socios", panelSocios);
		panel.addTab("Actividades y reservas", panelActividades);
		panel.addTab("Graficos", panelGraficos);
		panel.addTab("Ocupacion", panelOcupacion);
		
		ventanaPrincipal.add(panel);
		ventanaPrincipal.setLocationRelativeTo(null);
		ventanaPrincipal.setVisible(true);
	
	}

}

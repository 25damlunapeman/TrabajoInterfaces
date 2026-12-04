package app;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class App {
	public static void main(String[] args) {
		
	JFrame ventanaPrincipal = new JFrame("Ventana Principal");
	ventanaPrincipal.setSize(900,600);
	ventanaPrincipal.setLayout(new BorderLayout());
	ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	Ventana1 ventana1 = new Ventana1();
	
	JPanel panelActividades= new JPanel();
	JPanel panelGraficas= new JPanel();
	JPanel panelOcupacion= new JPanel();
	
	JMenuBar barraMenu= new JMenuBar();
	JTabbedPane panel= new JTabbedPane();
	
	Ventana1 panelSocios = new Ventana1();

	panel.addTab("Gestion de socios", panelSocios);
	
	ventanaPrincipal.add(panel);
	ventanaPrincipal.setVisible(true);
	
	}

}

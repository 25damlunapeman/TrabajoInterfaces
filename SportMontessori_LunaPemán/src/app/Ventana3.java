package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JPanel;

public class Ventana3 extends JPanel{
	int reservasYoga=0;
	int reservasSpinning=0;
	int reservasPilates=0;
	int reservasCrossFit=0;
	
	 protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2= (Graphics2D) g;
		
		// Opcion B
		g2.setColor(Color.RED);
		
		//se multiplica el numero de reservas por 20 para que se pinte la barra mas grande
		g2.fillRect(100, 50, reservasYoga*20, 35);
		g2.fillRect(100, 100, reservasSpinning*20, 35);
		g2.fillRect(100, 150, reservasPilates*20, 35);
		g2.fillRect(100, 200, reservasCrossFit*20, 35);
		
		g2.setColor(Color.BLACK);
		
		g2.drawString("Yoga", 20, 70);
		g2.drawString("Spinning", 20, 120);
		g2.drawString("Pilates", 20, 170);
		g2.drawString("CrossFit", 20, 220);
		
		g2.drawString("Total reservas Yoga: " + reservasYoga, 500, 70);
		g2.drawString("Total reservas Spinning: " + reservasSpinning, 500, 120);
		g2.drawString("Total reservas Pilates: " + reservasPilates, 500, 170);
		g2.drawString("Total reservas CrossFit: " + reservasCrossFit, 500, 220);
	}
	 public void actualizarGraficos(int yoga, int spinning, int pilates, int crossfit) {
		 reservasYoga=yoga;
		 reservasSpinning=spinning;
		 reservasPilates=pilates;
		 reservasCrossFit=crossfit;
		 repaint();
	 }
	
	public static void main(String[] args) {
		Ventana3 ventana = new Ventana3(); 
		ventana.setVisible(true);

	}

}

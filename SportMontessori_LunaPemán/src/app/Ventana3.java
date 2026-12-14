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
	private String opciones;
	
	//un arrayList para guardar los dias de la semana
	private int[] reservasPorDia = new int[7];
	
	 protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2= (Graphics2D) g;
		
		// Opcion A
		if(opciones.equalsIgnoreCase("A - Lineas y puntos")) {
			g2.setColor(Color.RED);
			
			/*350 es la altura a la que se pinta la grafica, 
			se resta el numero de reservas para que el punto se pinte cada vez mas arriba 
			y se multiplica por 20 para que se pinte mas alto y se vea mejor*/
			g2.fillOval(100, 350 - reservasPorDia[0]*20, 10, 10);
			g2.fillOval(180, 350 - reservasPorDia[1]*20, 10, 10);
			g2.fillOval(260, 350 - reservasPorDia[2]*20, 10, 10);
			g2.fillOval(340, 350 - reservasPorDia[3]*20, 10, 10);
			g2.fillOval(420, 350 - reservasPorDia[4]*20, 10, 10);
			g2.fillOval(500, 350 - reservasPorDia[5]*20, 10, 10);
			g2.fillOval(580, 350 - reservasPorDia[6]*20, 10, 10);
			
			g2.setColor(Color.BLACK);
			
			g2.drawLine(105, 355 - reservasPorDia[0]*20 , 185, 355 - reservasPorDia[1]*20);
			g2.drawLine(185, 355 - reservasPorDia[1]*20 , 265, 355 - reservasPorDia[2]*20);
			g2.drawLine(265, 355 - reservasPorDia[2]*20 , 345, 355 - reservasPorDia[3]*20);
			g2.drawLine(345, 355 - reservasPorDia[3]*20 , 425, 355 - reservasPorDia[4]*20);
			g2.drawLine(425, 355 - reservasPorDia[4]*20 , 505, 355 - reservasPorDia[5]*20);
			g2.drawLine(505, 355 - reservasPorDia[5]*20 , 585, 355 - reservasPorDia[6]*20);
			
			g2.drawString("Lunes", 100, 385);
			g2.drawString("Martes", 180, 385);
			g2.drawString("Miércoles", 260, 385);
			g2.drawString("Jueves", 340, 385);
			g2.drawString("Viernes", 420, 385);
			g2.drawString("Sábado", 500, 385);
			g2.drawString("Domingo", 580, 385);
			
		}
		
		
		// Opcion B
		if(opciones.equalsIgnoreCase("B - barras horizontales")) {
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
			
			g2.drawString("Total reservas Yoga: " + reservasYoga, 600, 70);
			g2.drawString("Total reservas Spinning: " + reservasSpinning, 600, 120);
			g2.drawString("Total reservas Pilates: " + reservasPilates, 600, 170);
			g2.drawString("Total reservas CrossFit: " + reservasCrossFit, 600, 220);
		}
	}
	 public void actualizarGraficosOpcionB(int yoga, int spinning, int pilates, int crossfit) {
		 reservasYoga=yoga;
		 reservasSpinning=spinning;
		 reservasPilates=pilates;
		 reservasCrossFit=crossfit;
		 repaint();
	 }
	 public void actualizarGraficosOpcionA(String dia) {
		 
		 if(dia.equalsIgnoreCase("Lunes")) {
			 reservasPorDia[0]++;
		 }
		 else if(dia.equalsIgnoreCase("Martes")) {
			 reservasPorDia[1]++;
		 }
		 else if(dia.equalsIgnoreCase("Miércoles")) {
			 reservasPorDia[2]++;
		 }
		 else if(dia.equalsIgnoreCase("Jueves")) {
			 reservasPorDia[3]++;
		 }
		 else if(dia.equalsIgnoreCase("Viernes")) {
			 reservasPorDia[4]++;
		 }
		 else if(dia.equalsIgnoreCase("Sábado")) {
			 reservasPorDia[5]++;
		 }
		 else if(dia.equalsIgnoreCase("Domingo")) {
			 reservasPorDia[6]++;
		 }
		 repaint();
	 }
	 
	 public void opciones(String opcion) {
		 opciones=opcion;
		 repaint();
	 }
	
	public static void main(String[] args) {
		Ventana3 ventana = new Ventana3(); 
		ventana.setVisible(true);

	}

}

package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;


public class Ventana4 extends JPanel{
	private JComboBox<String> cmbActividadVerPorcentaje;
	private static Ventana2 panelActividades;
	int porcentaje;
	int porcentajeFinal;
	private Timer timer;
	
	public Ventana4(Ventana2 panelActividades) {
		this.panelActividades = panelActividades;
		JPanel panel = new JPanel(new GridBagLayout());
        setLayout(new BorderLayout());
        add(panel,BorderLayout.NORTH);
        
        String[] actividades= {"","Yoga", "Spinning","Pilates","CrossFit"};
        
        cmbActividadVerPorcentaje= new JComboBox<String>(actividades);
        
        //se ejecuta cada 20 milisegundos
        timer = new Timer(20,new ActionListener(){
        	 @Override
        	    public void actionPerformed(ActionEvent e) {
        		 	//va aumentando el porcentaje hasta que alcanza el final
        	        if (porcentaje < porcentajeFinal) {
        	            porcentaje++;
        	            repaint();
        	        } else {
        	            timer.stop();
        	        }
        	    }
        	});

        JButton btnVerPorcentaje= new JButton("Mostrar porcentaje");
        btnVerPorcentaje.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String actividad = cmbActividadVerPorcentaje.getSelectedItem().toString();
				
				if(actividad.equalsIgnoreCase("Yoga")) {
					//el porcentaje final al que la barra tiene que llegar a pintarse
					//hay que restar las plazas totales de cada actividad a las plazas libres que quedan
					porcentajeFinal=(20-panelActividades.getPlazasYoga()) *100/20;
                }
                else if(actividad.equalsIgnoreCase("Spinning")) {
                	//el porcentaje final al que la barra tiene que llegar a pintarse
					//hay que restar las plazas totales de cada actividad a las plazas libres que quedan
                	porcentajeFinal=(15-panelActividades.getPlazasSpinning()) *100/15;
                }
                else if(actividad.equalsIgnoreCase("Pilates")) {
                	//el porcentaje final al que la barra tiene que llegar a pintarse
					//hay que restar las plazas totales de cada actividad a las plazas libres que quedan
                	porcentajeFinal=(25-panelActividades.getPlazasPilates()) *100/25;
                }
                else if(actividad.equalsIgnoreCase("CrossFit")) {
                	//el porcentaje final al que la barra tiene que llegar a pintarse
					//hay que restar las plazas totales de cada actividad a las plazas libres que quedan
                	porcentajeFinal=(10-panelActividades.getPlazasCrossFit()) *100/10;
                }
				/*vaciar porcentaje para que se actualice cada vez que se clickea al boton
				sino se seguiria sumando*/
				porcentaje=0;
				timer.start();
			}
		});
		
        add(cmbActividadVerPorcentaje,BorderLayout.NORTH);
        add(btnVerPorcentaje,BorderLayout.SOUTH);
	}
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //convierte el porcentaje en la altura que se pinta de la barra
        int alturaBarra = porcentaje * 2;

        //ocupacion baja -> verde
        if (porcentaje < 40) {
            g.setColor(Color.GREEN);
        }
        //ocupaciion media -> naranja o amarilla
        else if (porcentaje < 80) {
            g.setColor(Color.YELLOW);
        } 
        //ocupacion alta -> rojo
        else {
            g.setColor(Color.RED);
        }

        //pinta lo que se rellena de la barra
        g.fillRect(150, 250 - alturaBarra, 80, alturaBarra);

        //pinta el borde de la barra entera
        g.setColor(Color.BLACK);
        g.drawRect(150, 50, 80, 200);

        //pinta el porcentaje de la barra que cambia cada vez que se pinta
        g.drawString(porcentaje + "%", 170, 280);
    }
	
	public static void main(String[] args) {
		Ventana4 ventana = new Ventana4(panelActividades); 
		ventana.setVisible(true);
	}

}

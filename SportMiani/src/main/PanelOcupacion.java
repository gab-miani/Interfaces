package main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/*Pestaña de ocupación: porcentaje de una actividad en una barra animada. */
public class PanelOcupacion extends JPanel {
	private final ArrayList<Actividad> actividades;
	private JComboBox<String> comboActividad;
	private JLabel lblOcupadas;
	private JLabel lblMaximo;
	private JLabel lblPorcentaje;
	private JProgressBar barra;
	private Timer timer;
	private int objetivo;

	public PanelOcupacion(ArrayList<Actividad> actividades) {
		super(new BorderLayout(10, 10));
		this.actividades = actividades;

		JLabel titulo = new JLabel("CONTROL DE OCUPACION ACTIVIDAD", SwingConstants.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 20));
		add(titulo, BorderLayout.NORTH);

		JPanel centro = new JPanel(new GridLayout(5, 1, 10, 10));
		centro.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

		comboActividad = new JComboBox<>();
		for (Actividad act : actividades) {
			comboActividad.addItem(act.getNombre());
		}
		lblOcupadas = new JLabel();
		lblMaximo = new JLabel();
		lblPorcentaje = new JLabel();
		barra = new JProgressBar(0, 100);
		barra.setStringPainted(true);

		centro.add(comboActividad);
		centro.add(lblOcupadas);
		centro.add(lblMaximo);
		centro.add(lblPorcentaje);
		centro.add(barra);
		add(centro, BorderLayout.CENTER);

		JButton btnActualizar = new JButton("Actualizar ocupacion");
		btnActualizar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarDatos();
			}
		});
		add(btnActualizar, BorderLayout.SOUTH);

		//Cada 25m avanza un 1% hacia el objetivo
		timer = new Timer(25, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int valor = barra.getValue();
				if (valor < objetivo) {
					barra.setValue(valor + 1);
				} else if (valor > objetivo) {
					barra.setValue(valor - 1);
				} else {
					timer.stop();
				}
			}
		});

		comboActividad.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarDatos();
			}
		});

		actualizarDatos();
	}

	/** Lee la actividad elegida, cambia textos y color y lanza la animación. */
	public void actualizarDatos() {
		Actividad actividad = actividades.get(comboActividad.getSelectedIndex());
		objetivo = actividad.getInscritos() * 100 / actividad.getAforoMaximo();

		lblOcupadas.setText("Plazas ocupadas: " + actividad.getInscritos());
		lblMaximo.setText("Aforo máximo: " + actividad.getAforoMaximo());
		lblPorcentaje.setText("Ocupación: " + objetivo + "%");

		if (objetivo >= 90) {
			barra.setForeground(Color.RED);
		} else if (objetivo >= 70) {
			barra.setForeground(Color.ORANGE);
		} else {
			barra.setForeground(new Color(40, 160, 90));
		}
		timer.start();
	}
}

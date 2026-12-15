package main;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/*Ventana principal: crea las pestañas y el menú y conecta los paneles. */
public class VentanaPrincipal extends JFrame {
	private JTabbedPane tabbedPane;
	private PanelSocios panelSocios;
	private PanelReservas panelReservas;
	private PanelGrafico panelGrafico;
	private PanelOcupacion panelOcupacion;

	public VentanaPrincipal() {
		setTitle("Gimnasio SportMiani");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		panelSocios = new PanelSocios();
		panelGrafico = new PanelGrafico();
		panelReservas = new PanelReservas(panelGrafico);
		panelOcupacion = new PanelOcupacion(panelReservas.getActividades());

		tabbedPane = new JTabbedPane();
		tabbedPane.addTab("Socio", panelSocios);
		tabbedPane.addTab("Actividades", panelReservas);
		tabbedPane.addTab("Gráfico", panelGrafico);
		tabbedPane.addTab("Ocupación", panelOcupacion);
		add(tabbedPane);

		//Al entrar en Actividades se actualiza la lista de socios
		tabbedPane.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				if (tabbedPane.getSelectedComponent() == panelReservas) {
					panelReservas.actualizarComboSocios(panelSocios.getNombresSocios());
				}
			}
		});

		crearMenu();
		setSize(720, 620);
		setLocationRelativeTo(null);
	}

	private void crearMenu() {
		JMenu opciones = new JMenu("Opciones");
		opciones.add(crearItem("Socio", 0));
		opciones.add(crearItem("Actividades", 1));
		opciones.add(crearItem("Gráfico", 2));
		opciones.add(crearItem("Ocupación", 3));

		JMenuBar barraMenu = new JMenuBar();
		barraMenu.add(opciones);
		setJMenuBar(barraMenu);
	}

	private JMenuItem crearItem(String texto, final int indice) {
		JMenuItem item = new JMenuItem(texto);
		item.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(indice);
			}
		});
		return item;
	}
}

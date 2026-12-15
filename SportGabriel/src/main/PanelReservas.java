package main;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

/*Pestaña de actividades y reservas. */
public class PanelReservas extends JPanel {
	private final PanelGrafico panelGrafico;
	private ArrayList<Actividad> listaActividades;
	private JComboBox<String> comboSocio;
	private JComboBox<String> comboActividad;
	private JComboBox<String> comboDiaSemana;
	private JSpinner spinnerPlazas;
	private JLabel lblAforoMaximo;
	private JLabel lblAforoLibre;
	private JTable tablaReservas;
	private DefaultTableModel modeloReservas;

	public PanelReservas(PanelGrafico panelGrafico) {
		super(new BorderLayout(10, 10));
		this.panelGrafico = panelGrafico;
		cargarActividades();

		JPanel panelSuperior = new JPanel(new BorderLayout(8, 8));
		panelSuperior.add(crearPanelAforo(), BorderLayout.NORTH);
		panelSuperior.add(crearFormulario(), BorderLayout.CENTER);
		add(panelSuperior, BorderLayout.NORTH);
		add(crearTabla(), BorderLayout.CENTER);
		add(crearPanelEliminar(), BorderLayout.SOUTH);

		actualizarEtiquetasAforo();
	}

	private void cargarActividades() {
		listaActividades = new ArrayList<>();
		listaActividades.add(new Actividad("Yoga", 20, 4));
		listaActividades.add(new Actividad("Spinning", 20, 15));
		listaActividades.add(new Actividad("Pilates", 18, 6));
		listaActividades.add(new Actividad("CrossFit", 12, 12));
	}

	private JPanel crearPanelAforo() {
		comboActividad = new JComboBox<>();
		for (Actividad act : listaActividades) {
			comboActividad.addItem(act.getNombre());
		}
		comboActividad.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarEtiquetasAforo();
			}
		});
		lblAforoMaximo = new JLabel();
		lblAforoLibre = new JLabel();

		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
		panel.add(new JLabel("Actividad:"));
		panel.add(comboActividad);
		panel.add(lblAforoMaximo);
		panel.add(lblAforoLibre);
		return panel;
	}

	private JPanel crearFormulario() {
		comboSocio = new JComboBox<>();
		comboDiaSemana = new JComboBox<>(PanelGrafico.DIAS_SEMANA);
		spinnerPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
		JButton btnReservar = new JButton("Reservar");
		btnReservar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				realizarReserva();
			}
		});

		JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));
		panel.add(new JLabel("Socio:"));
		panel.add(comboSocio);
		panel.add(new JLabel("Día de la semana:"));
		panel.add(comboDiaSemana);
		panel.add(new JLabel("Número de plazas:"));
		panel.add(spinnerPlazas);
		panel.add(new JLabel());
		panel.add(btnReservar);
		return panel;
	}

	private JScrollPane crearTabla() {
		String[] columnas = {"Socio", "Actividad", "Día", "Plazas"};
		modeloReservas = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		tablaReservas = new JTable(modeloReservas);
		tablaReservas.setRowHeight(25);
		JScrollPane scroll = new JScrollPane(tablaReservas);
		scroll.setPreferredSize(new Dimension(650, 180));
		return scroll;
	}

	private JPanel crearPanelEliminar() {
		JButton btnEliminar = new JButton("Eliminar reserva");
		btnEliminar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarReservaSeleccionada();
			}
		});
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
		panel.add(btnEliminar);
		return panel;
	}

	public ArrayList<Actividad> getActividades() {
		return listaActividades;
	}

	/** Rellena el combo de socios conservando el que estaba seleccionado. */
	public void actualizarComboSocios(ArrayList<String> nombres) {
		Object seleccionPrevia = comboSocio.getSelectedItem();
		comboSocio.removeAllItems();
		for (String nombre : nombres) {
			comboSocio.addItem(nombre);
		}
		if (seleccionPrevia != null) {
			comboSocio.setSelectedItem(seleccionPrevia);
		}
	}

	private void realizarReserva() {
		if (comboSocio.getSelectedItem() == null) {
			Avisos.mostrar(this, "No hay socios registrados. Da de alta un socio primero.");
			return;
		}
		Actividad actividad = listaActividades.get(comboActividad.getSelectedIndex());
		int plazas = (Integer) spinnerPlazas.getValue();

		if (plazas > actividad.getAforoLibre()) {
			Avisos.mostrar(this, "No hay suficientes plazas libres en " + actividad.getNombre()
					+ ". Plazas disponibles: " + actividad.getAforoLibre() + ".");
			return;
		}

		String socio = comboSocio.getSelectedItem().toString();
		String dia = comboDiaSemana.getSelectedItem().toString();

		actividad.reservarPlazas(plazas);
		modeloReservas.addRow(new Object[]{socio, actividad.getNombre(), dia, plazas});
		panelGrafico.sumarReservas(dia, plazas);
		actualizarEtiquetasAforo();
		spinnerPlazas.setValue(1);
		JOptionPane.showMessageDialog(this, "Reserva realizada correctamente.", "Reserva confirmada",
				JOptionPane.INFORMATION_MESSAGE);
	}

	private void eliminarReservaSeleccionada() {
		int fila = tablaReservas.getSelectedRow();
		if (fila == -1) {
			Avisos.mostrar(this, "Selecciona la reserva que quieres eliminar.");
			return;
		}
		String nombreActividad = modeloReservas.getValueAt(fila, 1).toString();
		String dia = modeloReservas.getValueAt(fila, 2).toString();
		int plazas = (Integer) modeloReservas.getValueAt(fila, 3);

		for (Actividad act : listaActividades) {
			if (act.getNombre().equals(nombreActividad)) {
				act.liberarPlazas(plazas);
				break;
			}
		}
		panelGrafico.restarReservas(dia, plazas);
		modeloReservas.removeRow(fila);
		actualizarEtiquetasAforo();
	}

	private void actualizarEtiquetasAforo() {
		Actividad actividad = listaActividades.get(comboActividad.getSelectedIndex());
		lblAforoMaximo.setText("Aforo máximo: " + actividad.getAforoMaximo());
		lblAforoLibre.setText("Aforo libre: " + actividad.getAforoLibre());
	}
}

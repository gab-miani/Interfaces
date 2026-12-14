package main;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

/*Pestaña de gestión de socios (alta, modificación y baja). */
public class PanelSocios extends JPanel {
	private JTextField campoNombre;
	private JTextField campoApellidos;
	private JTextField campoTelfno;
	private JTextField campoEdad;
	private JCheckBox cuotaBasica;
	private JCheckBox cuotaCompleta;
	private JCheckBox cuotaEstudiante;
	private JTable tablaSocios;
	private DefaultTableModel modeloSocio;

	public PanelSocios() {
		super(new BorderLayout(10, 10));
		add(crearFormulario(), BorderLayout.NORTH);
		add(crearTabla(), BorderLayout.CENTER);
		add(crearBotones(), BorderLayout.SOUTH);
	}

	private JPanel crearFormulario() {
		JPanel panelDatos = new JPanel(new GridLayout(4, 2));

		panelDatos.add(new JLabel("Nombre:"));
		campoNombre = new JTextField();
		panelDatos.add(campoNombre);

		panelDatos.add(new JLabel("Apellidos:"));
		campoApellidos = new JTextField();
		panelDatos.add(campoApellidos);

		panelDatos.add(new JLabel("Telefono:"));
		campoTelfno = new JTextField();
		panelDatos.add(campoTelfno);

		panelDatos.add(new JLabel("Edad:"));
		campoEdad = new JTextField();
		panelDatos.add(campoEdad);
		panelDatos.setPreferredSize(new Dimension(700, 150));

		JPanel panelCuotas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelCuotas.add(new JLabel("Cuota:"));
		cuotaBasica = new JCheckBox("Básica", true);
		cuotaCompleta = new JCheckBox("Completa");
		cuotaEstudiante = new JCheckBox("Estudiante");

		ButtonGroup grupoCuotas = new ButtonGroup();
		grupoCuotas.add(cuotaBasica);
		grupoCuotas.add(cuotaCompleta);
		grupoCuotas.add(cuotaEstudiante);

		panelCuotas.add(cuotaBasica);
		panelCuotas.add(cuotaCompleta);
		panelCuotas.add(cuotaEstudiante);

		JPanel panelSuperior = new JPanel(new GridLayout(1, 1));
		panelSuperior.add(panelDatos);
		panelSuperior.add(panelCuotas);
		return panelSuperior;
	}

	private JPanel crearTabla() {
		String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"};
		modeloSocio = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		tablaSocios = new JTable(modeloSocio);
		tablaSocios.setRowHeight(25);
		tablaSocios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					cargarSocioSeleccionado();
				}
			}
		});

		JScrollPane scroll = new JScrollPane(tablaSocios);
		scroll.setPreferredSize(new Dimension(650, 200));
		JPanel panelTabla = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelTabla.add(scroll);
		return panelTabla;
	}

	private JPanel crearBotones() {
		JButton alta = new JButton("Alta");
		JButton modificar = new JButton("Modificar");
		JButton eliminar = new JButton("Eliminar");
		JButton limpiar = new JButton("Limpiar");

		alta.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				altaSocio();
			}
		});
		modificar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				modificarSocio();
			}
		});
		eliminar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarSocio();
			}
		});
		limpiar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				limpiarFormulario();
			}
		});

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
		panelBotones.add(alta);
		panelBotones.add(modificar);
		panelBotones.add(eliminar);
		panelBotones.add(limpiar);
		return panelBotones;
	}

	/** Nombre y apellidos de todos los socios, para el combo de reservas. */
	public ArrayList<String> getNombresSocios() {
		ArrayList<String> nombres = new ArrayList<>();
		for (int i = 0; i < modeloSocio.getRowCount(); i++) {
			nombres.add(modeloSocio.getValueAt(i, 0) + " " + modeloSocio.getValueAt(i, 1));
		}
		return nombres;
	}

	private String obtenerCuotaSeleccionada() {
		if (cuotaCompleta.isSelected()) {
			return "Completa";
		}
		if (cuotaEstudiante.isSelected()) {
			return "Estudiante";
		}
		return "Básica";
	}

	private void marcarCuota(String cuota) {
		if ("Completa".equals(cuota)) {
			cuotaCompleta.setSelected(true);
		} else if ("Estudiante".equals(cuota)) {
			cuotaEstudiante.setSelected(true);
		} else {
			cuotaBasica.setSelected(true);
		}
	}

	private boolean validarFormulario() {
		if (campoNombre.getText().trim().isEmpty()) {
			return error(campoNombre, "Escribe el nombre del socio");
		}
		if (campoApellidos.getText().trim().isEmpty()) {
			return error(campoApellidos, "Escribe los apellidos del socio");
		}
		if (campoTelfno.getText().trim().isEmpty()) {
			return error(campoTelfno, "Escribe el telefono del socio");
		}
		try {
			if (Long.parseLong(campoTelfno.getText().trim()) <= 0) {
				return error(campoTelfno, "Introduce un número de telefono valido (números enteros)");
			}
		} catch (NumberFormatException e) {
			return error(campoTelfno, "Introduce un número de telefono valido (números enteros)");
		}
		try {
			int edad = Integer.parseInt(campoEdad.getText().trim());
			if (edad <= 0 || edad > 100) {
				return error(campoEdad, "La edad debe estar entre 1 y 100.");
			}
		} catch (NumberFormatException e) {
			return error(campoEdad, "Introduce una edad valida (número entero)");
		}
		return true;
	}

	/** Muestra el aviso, pone el foco en el campo y devuelve false. */
	private boolean error(JTextField campo, String mensaje) {
		Avisos.mostrar(this, mensaje);
		campo.requestFocusInWindow();
		return false;
	}

	private void altaSocio() {
		if (!validarFormulario()) {
			return;
		}
		String nombre = campoNombre.getText().trim();
		if (existeNombreSocio(nombre)) {
			error(campoNombre, "Ya existe un socio con ese nombre.");
			return;
		}
		modeloSocio.addRow(new Object[]{
				nombre,
				campoApellidos.getText().trim(),
				Long.parseLong(campoTelfno.getText().trim()),
				Integer.parseInt(campoEdad.getText().trim()),
				obtenerCuotaSeleccionada()});
		limpiarFormulario();
	}

	private boolean existeNombreSocio(String nombre) {
		for (int i = 0; i < modeloSocio.getRowCount(); i++) {
			if (modeloSocio.getValueAt(i, 0).toString().equalsIgnoreCase(nombre)) {
				return true;
			}
		}
		return false;
	}

	private void cargarSocioSeleccionado() {
		int fila = tablaSocios.getSelectedRow();
		if (fila == -1) {
			return;
		}
		campoNombre.setText(modeloSocio.getValueAt(fila, 0).toString());
		campoApellidos.setText(modeloSocio.getValueAt(fila, 1).toString());
		campoTelfno.setText(modeloSocio.getValueAt(fila, 2).toString());
		campoEdad.setText(modeloSocio.getValueAt(fila, 3).toString());
		marcarCuota(modeloSocio.getValueAt(fila, 4).toString());
	}

	private void modificarSocio() {
		int fila = tablaSocios.getSelectedRow();
		if (fila == -1) {
			Avisos.mostrar(this, "Selecciona el socio que quieres modificar.");
			return;
		}
		if (!validarFormulario()) {
			return;
		}
		//Se leen todos los campos antes de tocar la tabla
		String nombre = campoNombre.getText().trim();
		String apellidos = campoApellidos.getText().trim();
		long telefono = Long.parseLong(campoTelfno.getText().trim());
		int edad = Integer.parseInt(campoEdad.getText().trim());
		String cuota = obtenerCuotaSeleccionada();

		modeloSocio.setValueAt(nombre, fila, 0);
		modeloSocio.setValueAt(apellidos, fila, 1);
		modeloSocio.setValueAt(telefono, fila, 2);
		modeloSocio.setValueAt(edad, fila, 3);
		modeloSocio.setValueAt(cuota, fila, 4);
		limpiarFormulario();
	}

	private void eliminarSocio() {
		int fila = tablaSocios.getSelectedRow();
		if (fila == -1) {
			Avisos.mostrar(this, "Selecciona el socio que quieres eliminar.");
			return;
		}
		String nombre = modeloSocio.getValueAt(fila, 0).toString();
		int respuesta = JOptionPane.showConfirmDialog(this, "¿Quieres eliminar a " + nombre + "?",
				"Confirmar eliminación", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			modeloSocio.removeRow(fila);
			limpiarFormulario();
		}
	}

	private void limpiarFormulario() {
		tablaSocios.clearSelection();
		campoNombre.setText("");
		campoApellidos.setText("");
		campoTelfno.setText("");
		campoEdad.setText("");
		cuotaBasica.setSelected(true);
		campoNombre.requestFocusInWindow();
	}
}

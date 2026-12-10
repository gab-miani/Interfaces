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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class Pantallas extends JFrame {

	private JTabbedPane tabbedPane;

	//Socios
	private JPanel panelSocio;
	private JTextField campoNombre;
	private JTextField campoApellidos;
	private JTextField campoTelfno;
	private JTextField campoEdad;
	private JCheckBox cuotaBasica;
	private JCheckBox cuotaCompleta;
	private JCheckBox cuotaEstudiante;
	private ButtonGroup grupoCuotas;
	private JCheckBox cuotaVacia;

	private JButton alta;
	private JButton modificar;
	private JButton eliminar;
	private JButton limpiar;

	private JTable tablaSocios;
	private DefaultTableModel modeloSocio;
	private JScrollPane scrollSocios;
	
	//Actividades
	private JComboBox<String> comboActividad;
	private JLabel lblAforoMaximo;
	private JLabel lblAforoLibre;
	private ArrayList<Actividades> listaActividades;

	public Pantallas() {
		setTitle("Gimnasio de Gabriel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		tabbedPane = new JTabbedPane();
		crearVentanaSocio();
		crearVentanaActividades();
		add(tabbedPane);

		setSize(720, 620);
		setLocationRelativeTo(null);
	}
	
	public static class Actividades {
		private final String nombre;
		private final int aforoMaximo;
		private int inscritos;

		public Actividades(String nombre, int aforoMaximo, int inscritos) {
			this.nombre = nombre;
			this.aforoMaximo = aforoMaximo;
			this.inscritos = inscritos;
		}

		public String getNombre() {
			return nombre;
		}

		public int getAforoMaximo() {
			return aforoMaximo;
		}

		public int getInscritos() {
			return Math.max(0, aforoMaximo - inscritos);
		}
	}

	private void crearVentanaActividades() {
		JPanel panelActividades = new JPanel(new BorderLayout(10, 10));

		listaActividades = new ArrayList<>();
		listaActividades.add(new Actividades("Yoga", 20, 4));
		listaActividades.add(new Actividades("Spinning", 15, 15));
		listaActividades.add(new Actividades("Pilates", 18, 6));
		listaActividades.add(new Actividades("CrossFit", 12, 5));

		JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		panelSuperior.add(new JLabel("Actividad:"));

		comboActividad = new JComboBox<>();
		for (Actividades act : listaActividades) {
			comboActividad.addItem(act.getNombre());
		}
		panelSuperior.add(comboActividad);

		lblAforoMaximo = new JLabel();
		lblAforoLibre = new JLabel();
		panelSuperior.add(lblAforoMaximo);
		panelSuperior.add(lblAforoLibre);

		panelActividades.add(panelSuperior, BorderLayout.NORTH);

		comboActividad.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarEtiquetasAforo();
				
			}
		});
		
		//Falta:
		/*
		 	Permitirá seleccionar un socio existente, la actividad deseada, el día de la
			semana y el número de plazas a reservar.
			
			Control de aforo: El sistema debe impedir cualquier reserva que supere las plazas disponibles para esa
			actividad y notificarlo mediante JOptionPane.
		 */
		
		
		tabbedPane.addTab("Actividades", panelActividades);
	}
	
	//métodos
	private void actualizarEtiquetasAforo() {
		int indice = comboActividad.getSelectedIndex();
		if (indice < 0 || indice >= listaActividades.size()) {
			return;
		}
		Actividades seleccionada = listaActividades.get(indice);
		lblAforoMaximo.setText("Aforo máximo: " + seleccionada.getAforoMaximo());
		lblAforoLibre.setText("Aforo libre: " + seleccionada.getInscritos());
	}

	private void crearVentanaSocio() {
		JPanel panelS = new JPanel(new BorderLayout(10, 10));

		JPanel panelSuperior = new JPanel(new GridLayout(1,1));

		panelSocio = new JPanel(new GridLayout(4, 2));

		panelSocio.add(new JLabel("Nombre:"));
		campoNombre = new JTextField();
		panelSocio.add(campoNombre);

		panelSocio.add(new JLabel("Apellidos:"));
		campoApellidos = new JTextField();
		panelSocio.add(campoApellidos);

		panelSocio.add(new JLabel("Telefono:"));
		campoTelfno = new JTextField();
		panelSocio.add(campoTelfno);

		panelSocio.add(new JLabel("Edad:"));
		campoEdad = new JTextField();
		panelSocio.add(campoEdad);

		panelSocio.setPreferredSize(new Dimension(700, 150));
		panelSuperior.add(panelSocio);
		

		JPanel panelCuotas = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelCuotas.add(new JLabel("Cuota:"));
		cuotaBasica = new JCheckBox("Básica", true);
		cuotaCompleta = new JCheckBox("Completa");
		cuotaEstudiante = new JCheckBox("Estudiante");

		grupoCuotas = new ButtonGroup();
		cuotaVacia = new JCheckBox();
		grupoCuotas.add(cuotaBasica);
		grupoCuotas.add(cuotaCompleta);
		grupoCuotas.add(cuotaEstudiante);

		panelCuotas.add(cuotaBasica);
		panelCuotas.add(cuotaCompleta);
		panelCuotas.add(cuotaEstudiante);
		panelSuperior.add(panelCuotas);

		panelS.add(panelSuperior, BorderLayout.NORTH);

		JPanel panelTabla = new JPanel(new FlowLayout(FlowLayout.CENTER));
		String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"};
		modeloSocio = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		tablaSocios = new JTable(modeloSocio);
		tablaSocios.setRowHeight(25);
		scrollSocios = new JScrollPane(tablaSocios);
		scrollSocios.setPreferredSize(new Dimension(650, 200));
		panelTabla.add(scrollSocios);
		panelS.add(panelTabla, BorderLayout.CENTER);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
		alta = new JButton("Alta");
		modificar = new JButton("Modificar");
		eliminar = new JButton("Eliminar");
		limpiar = new JButton("Limpiar");

		panelBotones.add(alta);
		panelBotones.add(modificar);
		panelBotones.add(eliminar);
		panelBotones.add(limpiar);

		panelS.add(panelBotones, BorderLayout.SOUTH);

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

		tablaSocios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					cargarSocioSeleccionado();
				}
			}
		});

		tabbedPane.addTab("Socio", panelS);
	}

	//metodos
	private String obtenerCuotaSeleccionada() {
		if (cuotaBasica.isSelected()) {
			return "Básica";
		}
		if (cuotaCompleta.isSelected()) {
			return "Completa";
		}
		if (cuotaEstudiante.isSelected()) {
			return "Estudiante";
		}
		return "";
	}

	private void marcarCuota(String cuota) {
		cuotaVacia.setSelected(true);
		if ("Básica".equals(cuota)) {
			cuotaBasica.setSelected(true);
		} else if ("Completa".equals(cuota)) {
			cuotaCompleta.setSelected(true);
		} else if ("Estudiante".equals(cuota)) {
			cuotaEstudiante.setSelected(true);
		}
	}

	private boolean validarFormulario() {
		String nombre = campoNombre.getText().trim();
		String apellidos = campoApellidos.getText().trim();
		String telefonoTexto = campoTelfno.getText().trim();
		String edadTexto = campoEdad.getText().trim();

		if (nombre.isEmpty()) {
			mostrarAviso("Escribe el nombre del socio");
			campoNombre.requestFocus();
			return false;
		}

		if (apellidos.isEmpty()) {
			mostrarAviso("Escribe los apellidos del socio");
			campoApellidos.requestFocus();
			return false;
		}

		if (telefonoTexto.isEmpty()) {
			mostrarAviso("Escribe el telefono del socio");
			campoTelfno.requestFocus();
			return false;
		}

		try {
			long telefono = Integer.parseInt(telefonoTexto);
			if (telefono <= 0) {
				mostrarAviso("Introduce un número de telefono valido (números enteros)");
				campoTelfno.requestFocus();
				return false;
			}
		} catch (NumberFormatException e) {
			mostrarAviso("Introduce un número de telefono valido (números enteros)");
			campoTelfno.requestFocus();
			return false;
		}

		try {
			int edad = Integer.parseInt(edadTexto);
			if (edad <= 0 || edad > 100) {
				mostrarAviso("La edad debe estar entre 1 y 100.");
				campoEdad.requestFocus();
				return false;
			}
		} catch (NumberFormatException ex) {
			mostrarAviso("Introduce una edad valida (número entero)");
			campoEdad.requestFocus();
			return false;
		}

		return true;
	}

	private void altaSocio() {
		if (!validarFormulario()) {
			return;
		}

		String nombre = campoNombre.getText().trim();
		if (existeNombreSocio(nombre)) {
			mostrarAviso("Ya existe un socio con ese nombre.");
			campoNombre.requestFocusInWindow();
			return;
		}
		String apellidos = campoApellidos.getText().trim();
		int telefono = Integer.parseInt(campoTelfno.getText().trim());
		int edad = Integer.parseInt(campoEdad.getText().trim());
		String cuota = obtenerCuotaSeleccionada();
		
		modeloSocio.addRow(new Object[]{nombre, apellidos, telefono, edad, cuota});
		limpiarFormulario();
	}
	
	private boolean existeNombreSocio(String nombre) {
		String nombreBuscado = nombre.trim();
		for (int i = 0; i < modeloSocio.getRowCount(); i++) {
			Object valor = modeloSocio.getValueAt(i, 0);
			if (valor != null && valor.toString().trim().equalsIgnoreCase(nombreBuscado)) {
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
			mostrarAviso("Selecciona el socio que quieres modificar.");
			return;
		}

		if (!validarFormulario()) {
			return;
		}

		String nombre = campoNombre.getText().trim();
		String apellidos = campoApellidos.getText().trim();
		int telefono = Integer.parseInt(campoTelfno.getText().trim());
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
			mostrarAviso("Selecciona el socio que quieres eliminar.");
			return;
		}

		String nombre = modeloSocio.getValueAt(fila, 0).toString();
		int respuesta = JOptionPane.showConfirmDialog( this, "¿Quieres eliminar a " + nombre + "?", "Confirmar eliminación",
						JOptionPane.YES_NO_OPTION);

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

	private void mostrarAviso(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje, "Revisa los datos", JOptionPane.WARNING_MESSAGE);
	}
	
	
	
	//PRINCIPAL
	public static void main(String[] args) {
			Pantallas ventana = new Pantallas();
			ventana.setVisible(true);
	}
}
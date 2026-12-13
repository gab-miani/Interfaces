package main;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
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
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class Pantallas extends JFrame {
	//dias de la semana para el grafico
	private static final String[] DIAS_SEMANA = {
		"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
	};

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
	private JComboBox<String> comboReserva;
	private JComboBox<String> comboActividad;
	private JComboBox<String> comboDiaSemana;
	private JSpinner spinnerPlazas;
	private JButton btnReservar;
	private JButton btnEliminarReserva;
	private JLabel lblAforoMaximo;
	private JLabel lblAforoLibre;
	private JTable tablaReservas;
	private DefaultTableModel modeloReservas;
	private ArrayList<Actividades> listaActividades;

	//Grafico
	private int[] reservasPorDia = new int[DIAS_SEMANA.length];
	private PanelGraficoLineas panelGrafico;

	public Pantallas() {
		setTitle("Gimnasio de Gabriel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		tabbedPane = new JTabbedPane();
		crearVentanaSocio();
		crearVentanaActividades();
		crearVentanaGraficos();
		add(tabbedPane);

		JMenuBar barraMenu = new JMenuBar();
		JMenu opciones = new JMenu("Opciones");
		
		JMenuItem itemSocio = new JMenuItem("Socio");
		JMenuItem itemActividad = new JMenuItem("Actividades");
		JMenuItem itemGrafico = new JMenuItem("Gráfico");
		
		//Listeners de los items del menu
		itemSocio.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(0);
			}
		});
		
		itemActividad.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(1);
			}
		});
		
		itemGrafico.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tabbedPane.setSelectedIndex(2);
				if (panelGrafico != null) { 
					panelGrafico.repaint();//Para repintarlo
				}
			}
		});
		opciones.add(itemSocio);
		opciones.add(itemActividad);
		opciones.add(itemGrafico);
		//Falta la otra ventna
		
		barraMenu.add(opciones);
		setJMenuBar(barraMenu);
		
		setSize(720, 620);
		setLocationRelativeTo(null);
	}
	

	//Grafco
	private void crearVentanaGraficos() {
		panelGrafico = new PanelGraficoLineas();
		tabbedPane.addTab("Gráfico", panelGrafico);
	}

	private int obtenerIndiceDia(String dia) {
		for (int i = 0; i < DIAS_SEMANA.length; i++) {
			if (DIAS_SEMANA[i].equalsIgnoreCase(dia)) {
				return i;
			}
		}
		return -1;
	}

	private class PanelGraficoLineas extends JPanel {

		public PanelGraficoLineas() {
			setPreferredSize(new Dimension(550, 350));
			setBackground(Color.WHITE);
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);

			Graphics2D g2 = (Graphics2D) g;

			//titulo
			g2.setColor(Color.black);
			g2.setFont(new Font("Arial", Font.BOLD, 18));
			g2.drawString("Evolución de reservas (lunes a domingo)", 40, 35);

			int izquierda = 70;
			int derecha = Math.max(izquierda + 200, getWidth() - 50);
			int superior = 75;
			int inferior = Math.max(superior + 150, getHeight() - 80);

			g2.setColor(Color.black);
			g2.setStroke(new BasicStroke(1.5f));
			g2.drawLine(izquierda, superior, izquierda, inferior);
			g2.drawLine(izquierda, inferior, derecha, inferior);

			int maxValor = 1;
			
			for (int cantidad : reservasPorDia) {
				if (cantidad > maxValor) {
					maxValor = cantidad;
				}
			}

			int numDias = DIAS_SEMANA.length;
			int anchoUtil = derecha - izquierda;
			int altoUtil = inferior - superior - 20;
			
			int pasoX = anchoUtil / Math.max(1, numDias - 1);

			int[] puntosX = new int[numDias];
			int[] puntosY = new int[numDias];

			g2.setFont(new Font("Arial", Font.PLAIN, 12));
			for (int i = 0; i < numDias; i++) {
				int x = izquierda + i * pasoX;
				
				int y = inferior - (int) Math.round(((double) reservasPorDia[i] / maxValor) * altoUtil);
				puntosX[i] = x;
				puntosY[i] = y;

				
				g2.setColor(Color.black);
				g2.drawString(DIAS_SEMANA[i], x - 22, inferior + 22);
			}

			g2.setColor(new Color(70, 130, 220));
			g2.setStroke(new BasicStroke(2.5f));
			for (int i = 0; i < numDias - 1; i++) {
				g2.drawLine(puntosX[i], puntosY[i], puntosX[i + 1], puntosY[i + 1]);
			}

			int radio = 5;
			g2.setFont(new Font("Arial", Font.BOLD, 12));
			for (int i = 0; i < numDias; i++) {
				g2.setColor(new Color(220, 70, 70));
				g2.fillOval(puntosX[i] - radio, puntosY[i] - radio, radio * 2, radio * 2);

				g2.setColor(Color.BLACK);
				g2.drawString(String.valueOf(reservasPorDia[i]), puntosX[i] - 4, puntosY[i] - 10);
			}
		}
	}

	//Ventana actividades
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
			return inscritos;
		}

		public int getAforoLibre() {
			return Math.max(0, aforoMaximo - inscritos);
		}

		public void reservarPlazas(int plazas) {
			this.inscritos += plazas;
		}

		public void liberarPlazas(int plazas) {
			this.inscritos = Math.max(0, this.inscritos - plazas);
		}
	}

	private void crearVentanaActividades() {
		JPanel panelActividades = new JPanel(new BorderLayout(10, 10));

		listaActividades = new ArrayList<>();
		listaActividades.add(new Actividades("Yoga", 20, 4));
		listaActividades.add(new Actividades("Spinning", 20, 15));
		listaActividades.add(new Actividades("Pilates", 18, 6));
		listaActividades.add(new Actividades("CrossFit", 12, 12));

		JPanel panelSuperior = new JPanel(new BorderLayout(8, 8));

		JPanel panelAforo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
		panelAforo.add(new JLabel("Actividad:"));

		//Añadir las actividades al comboBox
		comboActividad = new JComboBox<>();
		for (Actividades act : listaActividades) {
			comboActividad.addItem(act.getNombre());
		}
		panelAforo.add(comboActividad);

		lblAforoMaximo = new JLabel();
		lblAforoLibre = new JLabel();
		panelAforo.add(lblAforoMaximo);
		panelAforo.add(lblAforoLibre);

		JPanel panelReservaForm = new JPanel(new GridLayout(4, 2, 8, 8));
		panelReservaForm.add(new JLabel("Socio:"));
		comboReserva = new JComboBox<>();
		panelReservaForm.add(comboReserva);

		panelReservaForm.add(new JLabel("Día de la semana:"));
		comboDiaSemana = new JComboBox<>(DIAS_SEMANA);
		panelReservaForm.add(comboDiaSemana);

		panelReservaForm.add(new JLabel("Número de plazas:"));
		
		SpinnerNumberModel modeloSpinner = new SpinnerNumberModel(1, 1, 50, 1);
		spinnerPlazas = new JSpinner(modeloSpinner);
		
		panelReservaForm.add(spinnerPlazas);

		panelReservaForm.add(new JLabel());
		btnReservar = new JButton("Reservar");
		panelReservaForm.add(btnReservar);

		panelSuperior.add(panelAforo, BorderLayout.NORTH);
		panelSuperior.add(panelReservaForm, BorderLayout.CENTER);
		panelActividades.add(panelSuperior, BorderLayout.NORTH);

		String[] columnasReservas = {"Socio", "Actividad", "Día", "Plazas"};
		modeloReservas = new DefaultTableModel(columnasReservas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};
		tablaReservas = new JTable(modeloReservas);
		tablaReservas.setRowHeight(25);
		JScrollPane scrollReservas = new JScrollPane(tablaReservas);
		scrollReservas.setPreferredSize(new Dimension(650, 180));
		panelActividades.add(scrollReservas, BorderLayout.CENTER);

		JPanel panelBotonesReserva = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
		btnEliminarReserva = new JButton("Eliminar reserva");
		panelBotonesReserva.add(btnEliminarReserva);
		panelActividades.add(panelBotonesReserva, BorderLayout.SOUTH);

		comboActividad.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				actualizarEtiquetasAforo();
			}
		});

		btnReservar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				realizarReserva();
			}
		});

		btnEliminarReserva.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				eliminarReservaSeleccionada();
			}
		});

		actualizarEtiquetasAforo();
		actualizarComboSocios();

		tabbedPane.addTab("Actividades", panelActividades);
	}

	//métodos
	
	private void actualizarComboSocios() {
		//para que no salga un null pointer
		if (comboReserva == null || modeloSocio == null) {
			return;
		}
		//Guardamos el socio seleccionado en el momento
		Object seleccionPrevia = comboReserva.getSelectedItem();
		//Vaciamos el comoBox
		comboReserva.removeAllItems();
		//Añadimos los datos de la tabla, recorriendo las filas
		for (int i = 0; i < modeloSocio.getRowCount(); i++) {
			Object nombre = modeloSocio.getValueAt(i, 0);
			Object apellidos = modeloSocio.getValueAt(i, 1);
			//Comprobación para que la celda no este vacia
			if (nombre != null) {
				String etiqueta = apellidos != null && !apellidos.toString().trim().isEmpty()
						? nombre.toString().trim() + " " + apellidos.toString().trim()
						: nombre.toString().trim();
				comboReserva.addItem(etiqueta);
			}
		}
		//Si ya estava un socio en selección lo sigue dejando seleccionado
		if (seleccionPrevia != null) {
			comboReserva.setSelectedItem(seleccionPrevia);
		}
	}

	private void realizarReserva() {
		if (comboReserva.getItemCount() == 0 || comboReserva.getSelectedItem() == null) {
			mostrarAviso("No hay socios registrados. Da de alta un socio primero.");
			return;
		}

		int indiceActividad = comboActividad.getSelectedIndex();
		if (indiceActividad < 0 || indiceActividad >= listaActividades.size()) {
			mostrarAviso("Selecciona una actividad válida.");
			return;
		}

		Actividades actividadSeleccionada = listaActividades.get(indiceActividad);
		int plazasSolicitadas = (Integer) spinnerPlazas.getValue();
		int plazasDisponibles = actividadSeleccionada.getAforoLibre();

		if (plazasSolicitadas <= 0) {
			mostrarAviso("El número de plazas a reservar debe ser mayor que 0.");
			return;
		}

		if (plazasSolicitadas > plazasDisponibles) {
			mostrarAviso("No hay suficientes plazas libres en " + actividadSeleccionada.getNombre()
					+ ". Plazas disponibles: " + plazasDisponibles + ".");
			return;
		}

		actividadSeleccionada.reservarPlazas(plazasSolicitadas);
		actualizarEtiquetasAforo();

		String socio = comboReserva.getSelectedItem().toString();
		String dia = comboDiaSemana.getSelectedItem().toString();
		modeloReservas.addRow(new Object[]{socio, actividadSeleccionada.getNombre(), dia, plazasSolicitadas});

		int indiceDia = obtenerIndiceDia(dia);
		if (indiceDia >= 0) {
			reservasPorDia[indiceDia] += plazasSolicitadas;
		}
		if (panelGrafico != null) {
			panelGrafico.repaint();
		}

		spinnerPlazas.setValue(1);
		JOptionPane.showMessageDialog(this, "Reserva realizada correctamente.", "Reserva confirmada",
				JOptionPane.INFORMATION_MESSAGE);
	}

	private void eliminarReservaSeleccionada() {
		int fila = tablaReservas.getSelectedRow();
		if (fila == -1) {
			mostrarAviso("Selecciona la reserva que quieres eliminar.");
			return;
		}

		String nombreActividad = modeloReservas.getValueAt(fila, 1).toString();
		String dia = modeloReservas.getValueAt(fila, 2).toString();
		int plazas = Integer.parseInt(modeloReservas.getValueAt(fila, 3).toString());

		for (Actividades act : listaActividades) {
			if (act.getNombre().equals(nombreActividad)) {
				act.liberarPlazas(plazas);
				break;
			}
		}

		int indiceDia = obtenerIndiceDia(dia);
		if (indiceDia >= 0) {
			reservasPorDia[indiceDia] = Math.max(0, reservasPorDia[indiceDia] - plazas);
		}

		modeloReservas.removeRow(fila);
		actualizarEtiquetasAforo();

		if (panelGrafico != null) {
			panelGrafico.repaint();
		}
	}

	private void actualizarEtiquetasAforo() {
		int indice = comboActividad.getSelectedIndex();
		if (indice < 0 || indice >= listaActividades.size()) {
			return;
		}
		Actividades seleccionada = listaActividades.get(indice);
		lblAforoMaximo.setText("Aforo máximo: " + seleccionada.getAforoMaximo());
		lblAforoLibre.setText("Aforo libre: " + seleccionada.getAforoLibre());
	}

	
	//Ventana socios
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
			long telefono = Long.parseLong(telefonoTexto);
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
		long telefono = Long.parseLong(campoTelfno.getText().trim());
		int edad = Integer.parseInt(campoEdad.getText().trim());
		String cuota = obtenerCuotaSeleccionada();

		modeloSocio.addRow(new Object[]{nombre, apellidos, telefono, edad, cuota});
		actualizarComboSocios();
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
		long telefono = Long.parseLong(campoTelfno.getText().trim());
		int edad = Integer.parseInt(campoEdad.getText().trim());
		String cuota = obtenerCuotaSeleccionada();

		modeloSocio.setValueAt(nombre, fila, 0);
		modeloSocio.setValueAt(apellidos, fila, 1);
		modeloSocio.setValueAt(telefono, fila, 2);
		modeloSocio.setValueAt(edad, fila, 3);
		modeloSocio.setValueAt(cuota, fila, 4);

		actualizarComboSocios();
		limpiarFormulario();
	}

	private void eliminarSocio() {
		int fila = tablaSocios.getSelectedRow();
		if (fila == -1) {
			mostrarAviso("Selecciona el socio que quieres eliminar.");
			return;
		}

		String nombre = modeloSocio.getValueAt(fila, 0).toString();
		int respuesta = JOptionPane.showConfirmDialog(this, "¿Quieres eliminar a " + nombre + "?",
				"Confirmar eliminación", JOptionPane.YES_NO_OPTION);

		if (respuesta == JOptionPane.YES_OPTION) {
			modeloSocio.removeRow(fila);
			actualizarComboSocios();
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
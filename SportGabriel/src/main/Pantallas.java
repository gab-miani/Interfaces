package main;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class Pantallas extends JFrame {

	private JTabbedPane tabbedPane;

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

	public Pantallas() {
		setTitle("Gimnasio de Gabriel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		tabbedPane = new JTabbedPane();
		crearVentanaSocio();
		add(tabbedPane);

		setSize(720, 620);
		setLocationRelativeTo(null);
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
				//altaSocio();
			}
		});

		modificar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//modificarSocio();
			}
		});

		eliminar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//eliminarSocio();
			}
		});

		limpiar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//limpiarFormulario();
			}
		});

		tablaSocios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					//cargarSocioSeleccionado();
				}
			}
		});

		tabbedPane.addTab("Socio", panelS);
	}

	//metodos
	
	//PRINCIPAL
	public static void main(String[] args) {
			Pantallas ventana = new Pantallas();
			ventana.setVisible(true);
	}
}
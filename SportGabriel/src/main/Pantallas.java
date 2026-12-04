package main;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Pantallas extends JFrame{
	JTabbedPane tabbedPane;
	
	//Socios
	JPanel panelSocio;
	private JTextField campoNombre;
	private JTextField campoApellidos;
	private JTextField campoTelfno;
	private JTextField campoEdad;
	private JCheckBox cuotaBasica;
	private JCheckBox cuotaCompleta;
	private JCheckBox cuotaEstudiante;
	
	private JButton alta;
	private JButton modificar;
	private JButton eliminar;
	
	private JTable tablaSocios;
	private DefaultTableModel modelo;
	
	//
	
	public Pantallas() {
		setTitle("Gimnasio de Gabriel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		tabbedPane = new JTabbedPane();
		crearVentanaSocio();
		add(tabbedPane);
		pack();
		setLocationRelativeTo(null);
	}

	private void crearVentanaSocio() {
		panelSocio = new JPanel(new GridLayout(5, 3));
		
		JLabel nombre = new JLabel("Nombre: ");
		campoNombre = new JTextField();
		panelSocio.add(nombre);
		panelSocio.add(campoNombre);
		//Tengo que poner un campo vacio
		
		panelSocio.add(new JLabel("Apellidos: "));
		campoApellidos = new JTextField();
		panelSocio.add(campoApellidos);
		//Tengo que poner un campo vacio
		
		panelSocio.add(new JLabel("Telefono: "));
		campoTelfno = new JTextField();
		panelSocio.add(campoTelfno);
		//Tengo que poner un campo vacio
		
		panelSocio.add(new JLabel("Edad: "));
		campoEdad = new JTextField();
		panelSocio.add(campoEdad);
		//Tengo que poner un campo vacio
		
		alta = new JButton("Alta");
		modificar = new JButton("Modificar");
		eliminar = new JButton("Eliminar");
		panelSocio.add(alta);
		panelSocio.add(modificar);
		panelSocio.add(eliminar);
		
		tabbedPane.addTab("Socio", panelSocio);
		
	}
	
	public static void main(String[] args) {
		Pantallas ventana = new Pantallas();
		ventana.setVisible(true);
	}
	
}

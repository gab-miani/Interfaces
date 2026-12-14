package main;

import java.awt.Component;

import javax.swing.JOptionPane;

/** Mensajes de aviso comunes a varios paneles. */
public class Avisos {
	public static void mostrar(Component padre, String mensaje) {
		JOptionPane.showMessageDialog(padre, mensaje, "Revisa los datos", JOptionPane.WARNING_MESSAGE);
	}
}

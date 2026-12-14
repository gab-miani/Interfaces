package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

/*Gráfico de líneas y puntos con las reservas de cada día. */
public class PanelGrafico extends JPanel {
	public static final String[] DIAS_SEMANA = {
		"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
	};

	private int[] reservasPorDia = new int[DIAS_SEMANA.length];

	public PanelGrafico() {
		setPreferredSize(new Dimension(550, 350));
		setBackground(Color.WHITE);
	}

	public void sumarReservas(String dia, int plazas) {
		int i = obtenerIndiceDia(dia);
		if (i >= 0) {
			reservasPorDia[i] += plazas;
			repaint();
		}
	}

	public void restarReservas(String dia, int plazas) {
		int i = obtenerIndiceDia(dia);
		if (i >= 0) {
			reservasPorDia[i] = Math.max(0, reservasPorDia[i] - plazas);
			repaint();
		}
	}

	private int obtenerIndiceDia(String dia) {
		for (int i = 0; i < DIAS_SEMANA.length; i++) {
			if (DIAS_SEMANA[i].equalsIgnoreCase(dia)) {
				return i;
			}
		}
		return -1;
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;

		//Título
		g2.setColor(Color.BLACK);
		g2.setFont(new Font("Arial", Font.BOLD, 18));
		g2.drawString("Evolución de reservas (lunes a domingo)", 170, 30);

		//Ejes
		int izquierda = 70;
		int derecha = Math.max(izquierda + 200, getWidth() - 50);
		int superior = 75;
		int inferior = Math.max(superior + 150, getHeight() - 80);
		g2.setStroke(new BasicStroke(1.5f));
		g2.drawLine(izquierda, superior, izquierda, inferior);
		g2.drawLine(izquierda, inferior, derecha, inferior);

		//Posición de cada punto
		int maxValor = 1;
		for (int cantidad : reservasPorDia) {
			maxValor = Math.max(maxValor, cantidad);
		}
		int numDias = DIAS_SEMANA.length;
		int altoUtil = inferior - superior - 20;
		int pasoX = (derecha - izquierda) / (numDias - 1);
		int[] puntosX = new int[numDias];
		int[] puntosY = new int[numDias];

		g2.setFont(new Font("Arial", Font.PLAIN, 12));
		for (int i = 0; i < numDias; i++) {
			puntosX[i] = izquierda + i * pasoX;
			puntosY[i] = inferior - (int) Math.round((double) reservasPorDia[i] / maxValor * altoUtil);
			g2.drawString(DIAS_SEMANA[i], puntosX[i] - 22, inferior + 22);
		}

		//Líneas
		g2.setColor(new Color(70, 130, 220));
		g2.setStroke(new BasicStroke(2.5f));
		for (int i = 0; i < numDias - 1; i++) {
			g2.drawLine(puntosX[i], puntosY[i], puntosX[i + 1], puntosY[i + 1]);
		}

		//Puntos y valores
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

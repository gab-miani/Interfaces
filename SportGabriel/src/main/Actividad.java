package main;

/** Una actividad del gimnasio y su aforo. */
public class Actividad {
	private final String nombre;
	private final int aforoMaximo;
	private int inscritos;

	public Actividad(String nombre, int aforoMaximo, int inscritos) {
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
		inscritos += plazas;
	}

	public void liberarPlazas(int plazas) {
		inscritos = Math.max(0, inscritos - plazas);
	}
}

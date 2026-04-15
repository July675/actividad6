package actividad6;

public class Estudiante extends Persona{
	private int legajo;
	private int añoIngreso;
	private String carreraCursada;
	private int cantMateriaAprobadas;
	
	public Estudiante(String nombre, String apellido, String email, int teléfono, String dirección, int legajo,
			int añoIngreso, String carreraCursada, int cantMateriaAprobadas) {
		super(nombre, apellido, email, teléfono, dirección);
		this.legajo = legajo;
		this.añoIngreso = añoIngreso;
		this.carreraCursada = carreraCursada;
		this.cantMateriaAprobadas = cantMateriaAprobadas;
	}

	public int getLegajo() {
		return legajo;
	}

	public void setLegajo(int legajo) {
		this.legajo = legajo;
	}

	public int getAñoIngreso() {
		return añoIngreso;
	}

	public void setAñoIngreso(int añoIngreso) {
		this.añoIngreso = añoIngreso;
	}

	public String getCarreraCursada() {
		return carreraCursada;
	}

	public void setCarreraCursada(String carreraCursada) {
		this.carreraCursada = carreraCursada;
	}

	public int getCantMateriaAprobadas() {
		return cantMateriaAprobadas;
	}

	public void setCantMateriaAprobadas(int cantMateriaAprobadas) {
		this.cantMateriaAprobadas = cantMateriaAprobadas;
	}

	public String mostrarDatos() {
		return "Estudiante [legajo=" + legajo + ", añoIngreso=" + añoIngreso + ", carreraCursada=" + carreraCursada
				+ ", cantMateriaAprobadas=" + cantMateriaAprobadas + ", Nombre=" + getNombre() + ", pellido="
				+ getApellido() + ", Email=" + getEmail() + ", Teléfono=" + getTeléfono()
				+ ", Dirección=" + getDirección() + "]";
	}




	
}

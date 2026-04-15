package actividad6;

public class Persona {
	private String nombre;
	private String apellido;
	private String Email;
	private int Teléfono;
	private String Dirección;	

	
	public Persona(String nombre, String apellido, String email, int teléfono, String dirección) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		Email = email;
		Teléfono = teléfono;
		Dirección = dirección;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public int getTeléfono() {
		return Teléfono;
	}

	public void setTeléfono(int teléfono) {
		Teléfono = teléfono;
	}

	public String getDirección() {
		return Dirección;
	}


	public void setDirección(String dirección) {
		Dirección = dirección;
	}
}
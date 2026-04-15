package actividad6;

public class Main {
	public static void main(String[] args) {
		Estudiante estudiante1 = new Estudiante("Atalia", "Romero", "atalia@gmail", 11436387, "su casa", 12345, 2022,
				"Tecnico Computacion", 12);

		System.out.println("DATOS DEL ESTUDIANTE");
		System.out.println(estudiante1.mostrarDatos());	
	}
}

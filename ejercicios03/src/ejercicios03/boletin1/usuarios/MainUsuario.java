package ejercicios03.boletin1.usuarios;

public class MainUsuario {

	public static void main(String[] args) {

		Usuario u1 = new Usuario("manue", "manue@manue.com", "123456aA@", "ADMIN");
		u1.cambiarPassword("123456aA@", "123456bB@");
		
		System.out.println(u1);
		
		try {
			u1.setEmail("hola");
		}
		catch(IllegalArgumentException ex) {
			System.out.println("Error: " + ex.getMessage());
		}
		
		try {
			u1.setUsername("    manue   ");
		}
		catch(IllegalArgumentException ex) {
			System.out.println("Error: " + ex.getMessage());
		}
		
		try {
			u1.cambiarPassword("fsdghfjgsdjhfgg", "123456bB@");
		}
		catch(IllegalArgumentException ex) {
			System.out.println("Error: " + ex.getMessage());
		}

	}

}

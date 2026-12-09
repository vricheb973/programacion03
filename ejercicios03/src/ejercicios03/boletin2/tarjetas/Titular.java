package ejercicios03.boletin2.tarjetas;

public class Titular {

	private String dni;
	private String nombreCompleto;
	private Integer puntosFidelidad;
	private Boolean bloqueado;
	
	public Titular() {
		setPuntosFidelidad(0); //Por defecto es 0
		setBloqueado(false); //Por defecto es false
	}

	public Titular(String dni, String nombreCompleto) {
		setDni(dni);
		setNombreCompleto(nombreCompleto);
		setPuntosFidelidad(0); //Por defecto es 0
		setBloqueado(false); //Por defecto es false
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		if(!validarDni(dni)) {
			throw new IllegalArgumentException("El DNI introducido no es válido. ");
		}
		
		this.dni = dni;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		if(nombreCompleto == null || nombreCompleto.length() < 5 || !nombreCompleto.contains(" ")) {
			throw new IllegalArgumentException("El nombre completo no puede ser null, debe tener al menos 5 caracteres y contener al menos un espacio (nombre y apellido).");
		}
		
		this.nombreCompleto = nombreCompleto;
	}

	public Integer getPuntosFidelidad() {
		return puntosFidelidad;
	}

	public void setPuntosFidelidad(Integer puntosFidelidad) {
		this.puntosFidelidad = puntosFidelidad;
	}

	public Boolean getBloqueado() {
		return bloqueado;
	}

	public void setBloqueado(Boolean bloqueado) {
		this.bloqueado = bloqueado;
	}
	
	public void sumarPuntos(Integer puntos) {
		if(puntos <= 0 ) {
			throw new IllegalArgumentException("Debes de introducir una cantidad positiva de puntos. ");
		}
		if(this.bloqueado) {
			throw new IllegalArgumentException("El titular está bloqueado. ");
		}
		
		// También se podría hacer así
		// this.puntosFidelidad = this.puntosFidelidad + puntos;
		// setPuntosFidelidad(this.getPuntosFidelidad() + puntos);

		this.puntosFidelidad += puntos;
		
	}
	
	// 8
	public void canjearPuntos(Integer puntos) {
		if(puntos > this.puntosFidelidad) {
			throw new IllegalArgumentException("No tienes suficientes puntos para canjear. ");
		}
		
		this.puntosFidelidad -= puntos;
	}
	
	private boolean validarDni(String dni) {
		if(dni.length() != 9) {
			throw new IllegalArgumentException("El DNI debe tener 9 caracteres. "); 
		}
		
		boolean valido = false;
		
		Integer dniInt = Integer.valueOf(dni.substring(0, 8));
		String letra = dni.substring(8, 9);
		
		switch(dniInt % 23) {
			case 0 -> valido = letra.equalsIgnoreCase("T");
			case 1 -> valido = letra.equalsIgnoreCase("R");
			case 2 -> valido = letra.equalsIgnoreCase("W");
			case 3 -> valido = letra.equalsIgnoreCase("A");
			case 4 -> valido = letra.equalsIgnoreCase("G");
			case 5 -> valido = letra.equalsIgnoreCase("M");
			case 6 -> valido = letra.equalsIgnoreCase("Y");
			case 7 -> valido = letra.equalsIgnoreCase("F");
			case 8 -> valido = letra.equalsIgnoreCase("P");
			case 9 -> valido = letra.equalsIgnoreCase("D");
			case 10 -> valido = letra.equalsIgnoreCase("X");
			case 11 -> valido = letra.equalsIgnoreCase("B");
			case 12 -> valido = letra.equalsIgnoreCase("N");
			case 13 -> valido = letra.equalsIgnoreCase("J");
			case 14 -> valido = letra.equalsIgnoreCase("Z");
			case 15 -> valido = letra.equalsIgnoreCase("S");
			case 16 -> valido = letra.equalsIgnoreCase("U");
			case 17 -> valido = letra.equalsIgnoreCase("V");
			case 18 -> valido = letra.equalsIgnoreCase("H");
			case 19 -> valido = letra.equalsIgnoreCase("L");
			case 20 -> valido = letra.equalsIgnoreCase("C");
			case 21 -> valido = letra.equalsIgnoreCase("K");
			case 22 -> valido = letra.equalsIgnoreCase("E");
			default -> System.out.println("Error. Esto no puede pasar en la vida. ");
		}
		
		return valido;
	}
	
	@Override
	public String toString() {
		return String.format("Titular[dni=%s, nombre=%s, puntos=%d, bloqueado=%b]", this.dni, this.nombreCompleto, this.puntosFidelidad, this.bloqueado);
	}
	
}

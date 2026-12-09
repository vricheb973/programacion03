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
		// recibimos String dni (12345678A)
		
		// dni.substring(0, 8) -> Me quedo con los numeros
		// dni.substring(8, 9) -> Me quedo con la letra
		
		// dni.substring(0, 8) -> "12345678"
		Integer dniInt = Integer.valueOf(dni.substring(0, 8));
		String letra = dni.substring(8, 9);
		
		
	}
	
}

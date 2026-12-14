package ejercicios03.boletin1.hotel;

public class ReservaHotel {
	
	private String localizador;

	public String getLocalizador() {
		return localizador;
	}

	public void setLocalizador(String localizador) {
		Integer numeroLoc = 0;
		
		try {
			numeroLoc = Integer.valueOf(localizador.substring(4, 8));
		}
		catch(NumberFormatException ex) {
			throw new IllegalArgumentException("El localizador debe acabar en 4 dígitos. ");
		}
		
		if(localizador == null || !localizador.startsWith("RES-") || numeroLoc < 2025) {
			throw new IllegalArgumentException("El localizador no puede ser nulo, debe comenzar "
					+ "por RES- y acabar en un número mayor o igual a 2026. ");
		}
		
		this.localizador = localizador;
	}
	
	

}

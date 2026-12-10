package ejercicios03.boletin1.itv;

import java.time.LocalDate;

public class RevisionITV {

	public static final Double TARIFA_BASE = 45.00;
	public static final Double RECARGO_EMISIONES = 12.00;
	public static final Double DESCUENTO_ELECTRICO = 0.25;
	
	private String codigoInforme;
	private Vehiculo vehiculo;
	private LocalDate fechaInspeccion;
	private Boolean favorable;
	
	public RevisionITV() {
		
	}
	
	public RevisionITV(String codigoInforme, Vehiculo vehiculo,
			LocalDate fechaInspeccion, Boolean favorable) {
		setCodigoInforme(codigoInforme);
		setVehiculo(vehiculo);
		setFechaInspeccion(fechaInspeccion);
		setFavorable(favorable);
	}
	
	public String getCodigoInforme() {
		return codigoInforme;
	}
	public void setCodigoInforme(String codigoInforme) {
		if(codigoInforme == null || codigoInforme.isBlank()) {
			throw new IllegalArgumentException("El código no puede ser nulo ni vacío. ");
		}
		if(codigoInforme.trim().toUpperCase().length() != 9) {
			throw new IllegalArgumentException("El código debe tener exactamente 9 caracteres. ");
		}
		if(!codigoInforme.trim().toUpperCase().startsWith("ITV-") || 
				(!codigoInforme.trim().toUpperCase().endsWith("-OK") &&
				!codigoInforme.trim().toUpperCase().endsWith("-KO"))) {
			throw new IllegalArgumentException("El código debe empezar por ITV- y terminar por –OK o -KO. ");
		}
		
		this.codigoInforme = codigoInforme;
	}
	public Vehiculo getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(Vehiculo vehiculo) {
		if(vehiculo == null) {
			throw new IllegalArgumentException("El vehículo no puede ser nulo. ");
		}
		
		this.vehiculo = vehiculo;
	}
	public LocalDate getFechaInspeccion() {
		return fechaInspeccion;
	}
	public void setFechaInspeccion(LocalDate fechaInspeccion) {
		if(fechaInspeccion == null || fechaInspeccion.isAfter(LocalDate.now()) || 
				fechaInspeccion.isBefore(this.getVehiculo().getFechaMatriculacion())) {
			throw new IllegalArgumentException("La fecha de inspección no puede ser null, no "
					+ "puede ser posterior a hoy ni anterior a la fecha de matriculación "
					+ "del vehículo asociado.");
		}
		
		this.fechaInspeccion = fechaInspeccion;
	}
	public Boolean getFavorable() {
		return favorable;
	}
	public void setFavorable(Boolean favorable) {
		if(favorable == null) {
			throw new IllegalArgumentException("Favorable no puede ser null. ");
		}
		
		this.favorable = favorable;
	}
	
	//Métodos
	public Double calcularCosteInspeccion() {
		Double costeInspeccion = TARIFA_BASE;
		
		if(this.getVehiculo().getCombustible().equals(Combustible.DIESEL)) {
			costeInspeccion += RECARGO_EMISIONES;
		}		
		if(this.getVehiculo().getCombustible().equals(Combustible.ELECTRICO)) {
			costeInspeccion = costeInspeccion * (1 - DESCUENTO_ELECTRICO);
		}
		
		return costeInspeccion;
	}
	
	public LocalDate calcularProximaITV() {
		LocalDate proximaItv = null;
		
		if(!this.favorable) {
			proximaItv = this.fechaInspeccion.plusMonths(2);
		}
		else {
			if(this.getVehiculo().getFechaMatriculacion().plusYears(10).isBefore(this.fechaInspeccion)) {
				proximaItv = this.fechaInspeccion.plusYears(1);
			}
			else if(this.getVehiculo().getFechaMatriculacion().plusYears(10).isAfter(this.fechaInspeccion)) {
				proximaItv = this.fechaInspeccion.plusYears(2);
			}
		}
		
		return proximaItv;
	}

}

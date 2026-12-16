package simulacro03;

import java.time.LocalDate;

public class Socio {
    private String numSocio;
    private String nombre;
    private Boolean socioAbonado;
    private LocalDate fechaNacimiento;

    public Socio() {
    	
    }

    public Socio(String numSocio, String nombre, Boolean socioAbonado, LocalDate fechaNacimiento) {
        setNumSocio(numSocio);
        setNombre(nombre);
        setSocioAbonado(socioAbonado);
        setFechaNacimiento(fechaNacimiento);
    }

    public String getNumSocio() {
        return this.numSocio;
    }

    public void setNumSocio(String numSocio) {
        if (numSocio == null || numSocio.isBlank()) {
            throw new IllegalArgumentException("El número de socio no puede estar vacío.");
        }
        this.numSocio = numSocio.trim().toUpperCase();
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del socio no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public Boolean getSocioAbonado() {
        return this.socioAbonado;
    }

    public void setSocioAbonado(Boolean socioAbonado) {
        if (socioAbonado == null) {
            throw new IllegalArgumentException("Debe indicar si el socio es abonado.");
        }
        this.socioAbonado = socioAbonado;
    }

    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser nula ni futura.");
        }
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Socio [numSocio=" + this.numSocio + ", nombre=" + this.nombre + ", socioAbonado=" + this.socioAbonado
                + ", fechaNacimiento=" + this.fechaNacimiento + "]";
    }
}
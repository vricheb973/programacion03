package simulacro03;

import java.time.LocalDate;

public class ReservaPista {
    public static final Double TARIFA_HORA = 12.00;
    public static final Double SUPLEMENTO_LUZ = 4.00;

    private String codigoReserva;
    private Socio socio;
    private LocalDate fechaReserva;
    private Integer horas;
    private EstadoReserva estado;

    public ReservaPista() {
    	
    }

    public ReservaPista(String codigoReserva, Socio socio, LocalDate fechaReserva, Integer horas) {
        this.estado = EstadoReserva.PENDIENTE;
        setCodigoReserva(codigoReserva);
        setSocio(socio);
        setFechaReserva(fechaReserva);
        setHoras(horas);
    }

    public String getCodigoReserva() {
        return this.codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        if (codigoReserva == null) {
            throw new IllegalArgumentException("El código de reserva no puede ser nulo.");
        }
        
        String limpio = codigoReserva.trim().toUpperCase();
        
        if (limpio.length() != 8 || !limpio.startsWith("RES-")) {
            throw new IllegalArgumentException("El código debe tener 8 caracteres y empezar por RES-.");
        }
        
        this.codigoReserva = limpio;
    }

    public Socio getSocio() {
        return this.socio;
    }

    public void setSocio(Socio socio) {
        if (socio == null) {
            throw new IllegalArgumentException("La reserva debe tener un socio asociado.");
        }
        if (socio.getFechaNacimiento() == null || socio.getFechaNacimiento().plusYears(18).isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("El socio debe tener al menos 18 años cumplidos.");
        }
        
        this.socio = socio;
    }

    public LocalDate getFechaReserva() {
        return this.fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        if (fechaReserva == null || fechaReserva.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de reserva no puede ser nula ni anterior a hoy.");
        }
        this.fechaReserva = fechaReserva;
    }

    public Integer getHoras() {
        return this.horas;
    }

    public void setHoras(Integer horas) {
        if (this.estado.equals(EstadoReserva.COMPLETADA)) {
            throw new IllegalArgumentException("No se pueden modificar las horas de una reserva ya completada.");
        }
        if (horas == null || horas < 1 || horas > 4) {
            throw new IllegalArgumentException("Las horas deben estar entre 1 y 4.");
        }
        
        this.horas = horas;
    }

    public EstadoReserva getEstado() {
        return this.estado;
    }

    public void setEstado(EstadoReserva estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        
        this.estado = estado;
    }

    public void setEstadoReserva(String estado) {
        this.estado = EstadoReserva.valueOf(estado.trim().toUpperCase());
    }

    public void completarReserva() {
        if (this.estado.equals(EstadoReserva.COMPLETADA)) {
            throw new IllegalArgumentException("La reserva ya se encontraba completada.");
        }
        
        this.estado = EstadoReserva.COMPLETADA;
    }

    public Double calcularImporte() {
        double total = this.horas * TARIFA_HORA;
        
        if (this.socio.getSocioAbonado() != null && this.socio.getSocioAbonado()) {
            total *= 0.75;
        }
        if (!this.socio.getNumSocio().endsWith("FED")) {
            total += SUPLEMENTO_LUZ;
        }
        
        return total;
    }

    @Override
    public String toString() {
        return "ReservaPista [codigo=" + this.codigoReserva + ", socio=" + this.socio.getNombre()
                + ", estado=" + this.estado + ", horas=" + this.horas
                + ", importeFinal=" + String.format("%.2f", this.calcularImporte()) + "€]";
    }
    
    public String toStringV2() {
        return String.format("ReservaPista [codigo=%s, socio=%s, estado=%s, horas=%d, importeFinal=%.2f€]",
                this.codigoReserva, this.socio.getNombre(), this.estado, this.horas, this.calcularImporte());
    }
}
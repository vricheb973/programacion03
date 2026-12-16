package simulacro03;

import java.time.LocalDate;

public class MainReserva {
    public static void main(String[] args) {
    	
        Socio s1 = new Socio("SOC-15FED", "Carlos Gómez", true, LocalDate.of(2000, 8, 20));
        ReservaPista r1 = new ReservaPista("res-2026", s1, LocalDate.now(), 2);
        r1.completarReserva();
        System.out.println(r1);

        try {
            r1.setHoras(3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al modificar horas: " + e.getMessage());
        }
    }
}
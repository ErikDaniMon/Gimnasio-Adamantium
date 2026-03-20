package gymAdamantium;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Miembro {

    private String nombre;
    private LocalDate fechaInscripcion;
    private int diasMembresia;

    public Miembro(String nombre, LocalDate fechaInscripcion, int diasMembresia) {
        this.nombre = nombre;
        this.fechaInscripcion = fechaInscripcion;
        this.diasMembresia = diasMembresia;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaVencimiento() {
        return fechaInscripcion.plusDays(diasMembresia);
    }

    public long diasRestantes() {
        return ChronoUnit.DAYS.between(LocalDate.now(), getFechaVencimiento());
    }

    public boolean estaVigente() {
        return diasRestantes() >= 0;
    }

    @Override
    public String toString() {
        long dias = diasRestantes();

        String estado;
        if (dias < 0) {
            estado = "X vencido X";
        } else if (dias <= 0 ) {
            estado = " VENCE EN "+ dias + "DIAS";
        } else {
            estado = "ACTIVO";
        }
        return "Nombre: " + nombre +
                "\nVence: " + getFechaVencimiento() +
                "\nDías restantes: " + dias +
                "\nEstado: " + estado;
    }
}

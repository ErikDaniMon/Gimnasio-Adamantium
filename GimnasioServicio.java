package gymAdamantium;

import java.time.LocalDate;
import java.util.ArrayList;

public class GimnasioServicio {

    private ArrayList<Miembro> miembros = new ArrayList<>();

    public void registrarMiembro(String nombre) {
        Miembro nuevo = new Miembro(nombre, LocalDate.now(), 30);
        miembros.add(nuevo);
    }

    public Miembro buscarMiembro(String nombre) {
        for (Miembro m : miembros)
            if (m.getNombre().equalsIgnoreCase(nombre))
                return m;

        return null;
    }

    public ArrayList<Miembro> obtenerMiembros() {
        return miembros;
    }

    public boolean renovarMembresia(String nombre) {
        Miembro m = buscarMiembro(nombre);
        if (m != null ) {
            Miembro renovado = new Miembro(
                    m.getNombre(),
                    LocalDate.now(),
                    30
            );
            miembros.remove(m);
            miembros.add(renovado);
            return true;
        }
        return false;
    }
}
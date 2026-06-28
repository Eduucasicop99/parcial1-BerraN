package resolBerraN;

import java.time.LocalDate;

public class GamaMedia extends Celular {

    private static final double PORC_EXT_DEFAULT = 0.12; // 12% de recargo

    public GamaMedia(String nombre, double precioBase, int garantia, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, garantia, PORC_EXT_DEFAULT, fechaLanzamiento);
    }
}

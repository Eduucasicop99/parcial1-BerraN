package resolBerraN;

import java.time.LocalDate;

public class GamaAlta extends Celular {

    private static final double PORC_EXT_DEFAULT = 0.20; // 20% de recargo

    public GamaAlta(String nombre, double precioBase, int garantia, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, garantia, PORC_EXT_DEFAULT, fechaLanzamiento);
    }
}

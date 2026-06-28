package resolBerraN;

import java.time.LocalDate;

public class GamaBaja extends Celular {

    private static final double PORC_EXT_DEFAULT = 0.06; // 6% de recargo

    public GamaBaja(String nombre, double precioBase, int garantia, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, garantia, PORC_EXT_DEFAULT, fechaLanzamiento);
    }
}

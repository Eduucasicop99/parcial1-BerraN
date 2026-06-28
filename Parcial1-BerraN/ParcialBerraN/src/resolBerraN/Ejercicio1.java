package resolBerraN;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio1 {

    // Punto de entrada del ejercicio

    public static void ejecutar() {

        // 1. Crear catálogo con un equipo de cada gama

        ArrayList<Celular> catalogo = new ArrayList<>();

        // Gama Alta – Lanzado hace mas de 2 años (sobrevive al filtro)
        catalogo.add(new GamaAlta("Samsung Galaxy S24 Ultra",
                1_800_000, 24, LocalDate.of(2024, 1, 17)));

        // Gama Media – Lanzado hace mas de 2 años (será eliminado por el filtro)
        catalogo.add(new GamaMedia("Motorola Moto G82",
                550_000, 12, LocalDate.of(2022, 5, 10)));

        // Gama Baja – lanzado hace menos de 2 años (sobrevive al filtro)
        catalogo.add(new GamaBaja("Samsung Galaxy A15",
                280_000, 12, LocalDate.of(2024, 3, 20)));

        // 2. Simulación de cotizaciones con buclke básico.

        System.out.println("=".repeat(65));
        System.out.println("           SIMULACIÓN DE COTIZACIONES");
        System.out.println("=".repeat(65));

        for (int i = 0; i < catalogo.size(); i++) {
            Celular celular = catalogo.get(i);
            System.out.println("\n>>> " + celular);

            // Escenario A: efectivo + garantía extendida
            simularEfectivoConGarantia(celular);

            // Escenario B: 6 cuotas sin garantía extendida
            simularCuotas(celular, 6, false);

            // Escenario C: 0 cuotas → fuerza excepción
            simularCuotasInvalidas(celular, 0);
        }

        // 3. Filtrado con Iterator: eliminar celulares con más de 2 años
       
        System.out.println("\n" + "=".repeat(65));
        System.out.println("   DEPURACIÓN: eliminando equipos con más de 2 años");
        System.out.println("=".repeat(65));

        Iterator<Celular> iterator = catalogo.iterator();
        while (iterator.hasNext()) {
            Celular celular = iterator.next();
            if (tieneMasDeDosAnios(celular)) {
                System.out.println("  [ELIMINADO] " + celular.getNombre()
                        + " (lanzado: " + celular.getFechaLanzamiento() + ")");
                iterator.remove();
            }
        }

        // 4. Mostrar código depurado.

        mostrarCatalogo(catalogo);
    }

    // Métodos auxiliares

    /** Escenario A: pago en efectivo con garantía extendida activa. */
    private static void simularEfectivoConGarantia(Celular celular) {
        try {
            double precio = celular.calcularPrecioFinal("efectivo", 0, true);
            System.out.printf("  [Efectivo + Garantía extendida]  Precio final: $%,.2f%n", precio);
        } catch (CuotasInvalidasException e) {
            System.out.println("  ERROR inesperado: " + e.getMessage());
        }
    }

    /** Escenario B: pago en N cuotas con/sin garantía extendida. */
    private static void simularCuotas(Celular celular, int cuotas, boolean garantia) {
        try {
            double precio = celular.calcularPrecioFinal("cuotas", cuotas, garantia);
            System.out.printf("  [%d cuotas | Garantía extendida: %-5s] Precio final: $%,.2f%n",
                    cuotas, garantia ? "SI" : "NO", precio);
        } catch (CuotasInvalidasException e) {
            System.out.println("  ERROR: " + e.getMessage());
        }
    }

    /** Escenario C: forzar excepción con cuotas inválidas (0). */
    private static void simularCuotasInvalidas(Celular celular, int cuotas) {
        try {
            celular.calcularPrecioFinal("cuotas", cuotas, false);
        } catch (CuotasInvalidasException e) {
            System.out.println("  [EXCEPCIÓN CAPTURADA] " + e.getMessage());
        }
    }

    /**
     * Determina si un celular fue lanzado hace más de 2 años
     * usando {@link ChronoUnit#YEARS}.
     */
    private static boolean tieneMasDeDosAnios(Celular celular) {
        long anios = ChronoUnit.YEARS.between(celular.getFechaLanzamiento(), LocalDate.now());
        return anios > 2;
    }

    /** Muestra en la consola los celulares en el catálogo. */
    private static void mostrarCatalogo(ArrayList<Celular> catalogo) {
        System.out.println("\n" + "=".repeat(65));
        System.out.println("         CATÁLOGO VIGENTE (" + catalogo.size() + " equipo/s)");
        System.out.println("=".repeat(65));
        if (catalogo.isEmpty()) {
            System.out.println("  (sin equipos disponibles)");
        } else {
            for (Celular c : catalogo) {
                System.out.println("  " + c);
            }
        }
        System.out.println("=".repeat(65));
    }
}

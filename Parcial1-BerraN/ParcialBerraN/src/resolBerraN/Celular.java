package resolBerraN;

import java.time.LocalDate;

public abstract class Celular implements PrecioFinal {

    private String nombre;
    private double precioBase;
    private int garantia;       // meses
    private double porcExt;     // porcentaje de recargo por extensión (ej: 0.20)
    private LocalDate fechaLanzamiento;

    // Constructores

    public Celular(String nombre, double precioBase, int garantia,
                   double porcExt, LocalDate fechaLanzamiento) {
        this.nombre            = nombre;
        this.precioBase        = precioBase;
        this.garantia          = garantia;
        this.porcExt           = porcExt;
        this.fechaLanzamiento  = fechaLanzamiento;
    }

    // Implementación de PrecioFinal

    /**
     * Calcula el precio final del celular según el método de pago y opciones.
     *
     * @param metodo            "efectivo" | "cuotas"
     * @param cuotas            cantidad de cuotas (solo relevante para "cuotas")
     * @param garantiaExtendida si se aplica recargo por garantía extendida
     * @return precio final calculado
     * @throws CuotasInvalidasException si el método es "cuotas" y cuotas no está en [1,12]
     */
    @Override
    public double calcularPrecioFinal(String metodo, int cuotas, boolean garantiaExtendida)
            throws CuotasInvalidasException {

        // Validación de cuotas
        if ("cuotas".equalsIgnoreCase(metodo) && (cuotas < 1 || cuotas > 12)) {
            throw new CuotasInvalidasException(
                    "Cuotas inválidas (" + cuotas + "). Debe estar entre 1 y 12.");
        }

        // Subtotal base con garantía extendida opcional
        double subtotal = precioBase;
        if (garantiaExtendida) {
            subtotal += precioBase * porcExt;
        }

        // Aplicar método de pago
        if ("efectivo".equalsIgnoreCase(metodo)) {
            subtotal *= (1 - 0.30);  // 30% de descuento
        } else if ("cuotas".equalsIgnoreCase(metodo)) {
            subtotal *= (1 + 0.10 * cuotas);  // 10% por cuota
        }

        return subtotal;
    }

    // Getters y Setters

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }

    public int getGarantia() { return garantia; }
    public void setGarantia(int garantia) { this.garantia = garantia; }

    public double getPorcExt() { return porcExt; }
    public void setPorcExt(double porcExt) { this.porcExt = porcExt; }

    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    // toString

    @Override
    public String toString() {
        return String.format("[%s] %s | Precio Base: $%.2f | Garantía: %d meses | Lanzamiento: %s",
                getClass().getSimpleName(), nombre, precioBase, garantia, fechaLanzamiento);
    }
}

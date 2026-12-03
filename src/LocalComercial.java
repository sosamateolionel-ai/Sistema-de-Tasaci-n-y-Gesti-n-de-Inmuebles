public class LocalComercial extends Inmueble {
    private static final double BONO_VIDRIERA = 0.10; // 10% por vidriera a la calle

    private boolean vidrieraCalle;
    private String zonificacion; // "CENTRAL", "MIXTA" o "RESIDENCIAL"

    public LocalComercial(String direccion, double superficieMetros2, double precioBase,
                          boolean vidrieraCalle, String zonificacion) {
        super(direccion, superficieMetros2, precioBase);
        this.vidrieraCalle = vidrieraCalle;
        this.zonificacion = zonificacion;
    }

    public boolean tieneVidrieraCalle() { return vidrieraCalle; }
    public String getZonificacion() { return zonificacion; }

    // Cuanto más comercial la zona, mayor el multiplicador
    private double getFactorZona() {
        switch (zonificacion) {
            case "CENTRAL": return 1.40;
            case "MIXTA":   return 1.15;
            default:        return 1.00;
        }
    }

    @Override
    public String getTipo() { return "LOCAL COMERCIAL"; }

    @Override
    public double calcularTasacion() {
        double tasacion = super.calcularTasacion() * getFactorZona();
        if (vidrieraCalle) {
            tasacion *= (1 + BONO_VIDRIERA);
        }
        return tasacion;
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Vidriera a la calle: " + (vidrieraCalle ? "Sí" : "No") +
                " | Zonificación: " + zonificacion);
    }
}
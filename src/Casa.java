public class Casa extends Inmueble {
    private static final double INCREMENTO_POR_PLANTA_ADICIONAL = 0.04; // 4% por cada planta extra
    private static final double FACTOR_TERRENO = 0.50; // el patio se valúa al 50% del m² construido

    private double superficiePatioM2;
    private int cantidadPlantas;

    public Casa(String direccion, double superficieMetros2, double precioBase,
                double superficiePatioM2, int cantidadPlantas) {
        super(direccion, superficieMetros2, precioBase);
        this.superficiePatioM2 = superficiePatioM2;
        this.cantidadPlantas = Math.max(1, cantidadPlantas);
    }

    public double getSuperficiePatioM2() { return superficiePatioM2; }
    public int getCantidadPlantas() { return cantidadPlantas; }

    @Override
    public String getTipo() { return "CASA"; }

    // Construcción (con incremento por plantas) + valor del terreno del patio
    @Override
    public double calcularTasacion() {
        double construccion = super.calcularTasacion() *
                (1 + INCREMENTO_POR_PLANTA_ADICIONAL * (cantidadPlantas - 1));
        double terreno = superficiePatioM2 * precioBase * FACTOR_TERRENO;
        return construccion + terreno;
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Patio: " + String.format("%.2f", superficiePatioM2) +
                " m² | Plantas: " + cantidadPlantas);
    }
}
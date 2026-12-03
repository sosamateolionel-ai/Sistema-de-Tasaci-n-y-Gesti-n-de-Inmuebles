public class Departamento extends Inmueble {
    private static final double INCREMENTO_POR_PISO = 0.01; // 1% por piso
    private static final int PISO_MAXIMO_VALORIZADO = 20;
    private static final int MESES_ANIO = 12;
    private static final int ANIOS_EXPENSAS_DESCONTADOS = 5; // expensas capitalizadas a 5 años

    private double expensasMensuales;
    private int piso;

    public Departamento(String direccion, double superficieMetros2, double precioBase,
                        double expensasMensuales, int piso) {
        super(direccion, superficieMetros2, precioBase);
        this.expensasMensuales = expensasMensuales;
        this.piso = piso;
    }

    public double getExpensasMensuales() { return expensasMensuales; }
    public int getPiso() { return piso; }

    @Override
    public String getTipo() { return "DEPARTAMENTO"; }

    // Los pisos altos valen más; las expensas restan valor
    @Override
    public double calcularTasacion() {
        double conPiso = super.calcularTasacion() *
                (1 + INCREMENTO_POR_PISO * Math.min(piso, PISO_MAXIMO_VALORIZADO));
        double descuentoExpensas = expensasMensuales * MESES_ANIO * ANIOS_EXPENSAS_DESCONTADOS;
        return conPiso - descuentoExpensas;
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Piso: " + piso + " | Expensas mensuales: US$" +
                String.format("%.2f", expensasMensuales));
    }
}
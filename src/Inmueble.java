public class Inmueble {
    protected String direccion;
    protected double superficieMetros2;
    protected double precioBase; // precio de referencia de mercado, en US$ por m²

    public Inmueble(String direccion, double superficieMetros2, double precioBase) {
        this.direccion = direccion;
        this.superficieMetros2 = superficieMetros2;
        this.precioBase = precioBase;
    }

    public String getDireccion() { return direccion; }
    public double getSuperficieMetros2() { return superficieMetros2; }
    public double getPrecioBase() { return precioBase; }

    public String getTipo() { return "INMUEBLE"; }

    // Tasación general: superficie por precio de referencia
    public double calcularTasacion() {
        return superficieMetros2 * precioBase;
    }

    public double calcularValorPorM2() {
        return calcularTasacion() / superficieMetros2;
    }

    public void mostrarFicha() {
        System.out.println("--- [" + getTipo() + "] " + direccion + " ---");
        System.out.println("Superficie: " + String.format("%.2f", superficieMetros2) +
                " m² | Precio base: US$" + String.format("%.2f", precioBase) + " por m²");
        System.out.println("Tasación comercial: US$" + String.format("%.2f", calcularTasacion()) +
                " | Valor por m²: US$" + String.format("%.2f", calcularValorPorM2()));
    }
}
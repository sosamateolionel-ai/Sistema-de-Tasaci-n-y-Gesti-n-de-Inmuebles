public class Main {
    public static void main(String[] args) {
        Inmueble[] cartera = {
                new Inmueble("Lote Ruta 7 km 12", 500, 300),
                new Casa("Calle Falsa 742", 120, 1500, 200, 2),
                new Departamento("Av. Central 1500, 8°B", 70, 2000, 150, 8),
                new LocalComercial("Peatonal Comercio 120", 45, 2500, true, "CENTRAL"),
                new LocalComercial("Calle Norte 880", 60, 1800, false, "MIXTA")
        };

        System.out.println("=== CARTERA DE PROPIEDADES ===\n");
        double tasacionTotal = 0;
        Inmueble mayorTasacion = cartera[0];
        for (Inmueble i : cartera) {
            i.mostrarFicha();
            System.out.println();
            tasacionTotal += i.calcularTasacion();
            if (i.calcularTasacion() > mayorTasacion.calcularTasacion()) {
                mayorTasacion = i;
            }
        }

        System.out.println("------------------------------------");
        System.out.println("Propiedades en cartera: " + cartera.length);
        System.out.printf("Tasación total: US$%.2f%n", tasacionTotal);
        System.out.printf("Tasación promedio: US$%.2f%n", tasacionTotal / cartera.length);
        System.out.printf("Mayor tasación: %s (US$%.2f)%n",
                mayorTasacion.getDireccion(), mayorTasacion.calcularTasacion());
    }
}
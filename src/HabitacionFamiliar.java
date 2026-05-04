public class HabitacionFamiliar extends Habitacion{
    private int capacidadPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(String codigo, int noches, boolean disponible, int capacidadPersonas, double descuentoFamiliar) {
        super(codigo, "Familiar", 60, noches, disponible);
        this.capacidadPersonas = capacidadPersonas;
        this.descuentoFamiliar = descuentoFamiliar;
    }

    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();
        // Aplicamos el descuento especial
        if(capacidadPersonas > 4) subtotal -= descuentoFamiliar;
        return subtotal;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Habitación Familiar - Código: " + getCodigo());
        System.out.println("Noches: " + getNumeroNoches());
        System.out.println("Subtotal: $" + calcularHospedaje());
    }
}

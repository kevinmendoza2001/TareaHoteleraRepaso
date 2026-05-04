public class Suite extends Habitacion{
    private boolean jacuzzi;
    private double servicioPremium;

    public Suite(String codigo, int noches, boolean disponible, boolean jacuzzi, double servicioPremium) {
        super(codigo, "Suite", 80, noches, disponible);
        this.jacuzzi = jacuzzi;
        this.servicioPremium = servicioPremium;
    }

    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();
        if(jacuzzi) subtotal += servicioPremium;
        return subtotal;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Suite - Código: " + getCodigo());
        System.out.println("Noches: " + getNumeroNoches());
        System.out.println("Subtotal: $" + calcularHospedaje());
    }
}

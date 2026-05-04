class HabitacionSimple extends Habitacion {
    private boolean desayunoIncluido;
    private double costoServicioBasico;

    public HabitacionSimple(String codigo, int noches, boolean disponible, boolean desayunoIncluido, double costoServicioBasico) {
        // Añadimos la tarifa base fija, además aplicamos el super para
        // sumar lo que tiene dentro esta clase en el resultado final
        super(codigo, "Simple", 35, noches, disponible);
        this.desayunoIncluido = desayunoIncluido;
        this.costoServicioBasico = costoServicioBasico;
    }

    // Sobreescribimos el metodo abstracto para seguir usando
    // lo definido anteriormente
    @Override
    public double calcularHospedaje() {
        double subtotal = getTarifaBase() * getNumeroNoches();
        if(desayunoIncluido) subtotal += costoServicioBasico;
        return subtotal;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Habitación Simple - Código: " + getCodigo());
        System.out.println("Noches: " + getNumeroNoches());
        System.out.println("Subtotal: $" + calcularHospedaje());
    }
}

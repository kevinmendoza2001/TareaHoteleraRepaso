public abstract class Habitacion {
    // Usamos encapsulamiento para que cada uno de los atributos sean privados
    // así podemos asegurarnos que el código será cuidado ante intrusos
    private String codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;

    // Añadimos un constructor para inicializar los atributos, USAMOS LOS SETTERS
    public Habitacion(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible) {
        setCodigo(codigo);
        setTipoHabitacion(tipoHabitacion);
        setTarifaBase(tarifaBase);
        setNumeroNoches(numeroNoches);
        setDisponible(disponible);
    }

    // Aplicamos getters y setters con validaciones
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTipoHabitacion() { return tipoHabitacion; }
    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public double getTarifaBase() { return tarifaBase; }
    public void setTarifaBase(double tarifaBase) {
        if(tarifaBase > 0)
            this.tarifaBase = tarifaBase;
        else
            System.out.println("La tarifa debe ser positiva.");
    }

    public int getNumeroNoches() { return numeroNoches; }
    public void setNumeroNoches(int numeroNoches) {
        if(numeroNoches > 0) this.numeroNoches = numeroNoches;
        else
            System.out.println("El numero de noches deben ser mayores a cero.");
    }

    // Aquí debemos tener en cuenta que cuando usamos un metodo booleano con getter,
    // usamos la convención is
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Definimos los metodos abstractos para poder ejecutar
    public abstract double calcularHospedaje();
    public abstract void mostrarDetalle();

    // Aplicamos un metodo propio, en este caso es booleano, no lo
    // definimos con un is, dado que aplicamos un getter en él.
    public boolean verificarDisponibilidad() {
        return disponible;
    }
}

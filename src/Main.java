import java.util.Scanner;
public class Main{
    static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese nombre del huésped: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese número de noches: ");
        int noches = sc.nextInt();

        // Aplicamos un swtich para obtener mejor estructuración del caso
        // así obtendremos ubn mejor manejamiento de los datos en su operación
        System.out.print("Seleccione tipo de habitación (1.Simple 2.Suite 3.Familiar): ");
        int opcion = sc.nextInt();

        Habitacion habitacion = null;

        switch(opcion) {
            case 1:
                habitacion = new HabitacionSimple("H001", noches, true, true, 10);
                break;
            case 2:
                habitacion = new Suite("H002", noches, true, true, 25);
                break;
            case 3:
                habitacion = new HabitacionFamiliar("H003", noches, true, 5, 15);
                break;
            default:
                System.out.println("Opción inválida.");
        }

        // Mostrar la factura utilizando un condicional
        if(habitacion != null && habitacion.verificarDisponibilidad()) {
            System.out.println("\n Factura Final");
            System.out.println("Huésped: " + nombre);
            habitacion.mostrarDetalle();
        }

        sc.close();
    }
}
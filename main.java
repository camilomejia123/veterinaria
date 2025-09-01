import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        
        veterinaria vet = new veterinaria();
        
        int opcion;
        do {
            System.out.println("Menu:");
            System.out.println("1. Agregar mascota");
            System.out.println("2. Agregar cita");
            System.out.println("3. Mostrar citas");
            System.out.print("Seleccione una opcion: ");
            opcion = scan.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println(vet.agregarMascota());
                    break;
                case 2:
                    System.out.println(vet.agregarCita());
                    break;
                case 3:
                    System.out.println("Citas programadas:");
                    for (cita c : vet.citas) {
                        System.out.println(c.mostrarCita());
                    }
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
            }
        } while (opcion != 3);
    }
    
}

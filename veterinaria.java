import java.util.ArrayList;
import java.util.Scanner;
public class veterinaria {
    public ArrayList<mascota> mascotas = new ArrayList<>();
    public ArrayList<cita> citas = new ArrayList<>();
    Scanner scan = new Scanner(System.in);

    public String agregarMascota(){
        System.out.print("Ingrese el nombre de la mascota: ");
        String nombre = scan.next();
        System.out.print("Ingrese la edad de la mascota: ");
        int edad = scan.nextInt();
        System.out.print("Ingrese el tipo de mascota: ");
        String tipo = scan.next();

        mascota nuevaMascota = new mascota(nombre, edad, tipo);
        return "Mascota agregada: " + nuevaMascota.nombre;
    }
    public String agregarCita(){
        System.out.print("Ingrese la fecha de la cita (DD/MM/AAAA): ");
        String fecha = scan.next();
        System.out.print("Ingrese la hora de la cita (HH:MM): ");
        String hora = scan.next();
        System.out.print("Ingrese el motivo de la cita: ");
        String motivo = scan.next();
        System.out.print("Ingrese el nombre de la mascota para la cita: ");
        String nombreMascota = scan.next();

        mascota mascota = buscarMascota(nombreMascota);

        if (mascota != null) {
            cita nuevaCita = new cita(fecha, hora, motivo, mascota);
            citas.add(nuevaCita);
            return "Cita agregada para " + mascota.nombre;
        } else {
            return "Mascota no encontrada.";
        }
    }
    public mascota buscarMascota(String nombre) {
        for (mascota m : mascotas) {
            if (m.nombre.equalsIgnoreCase(nombre)) {
                return m;
            }
        }
        return null;
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        Scanner scanner = new Scanner(System.in);

        System.out.println("------------------------------------");
        System.out.println("        Buscador de Personas        ");
        System.out.println("------------------------------------");
        System.out.print("Ingrese el nombre de la persona a buscar: ");
        String nombreBuscado = scanner.nextLine();

        PersonaRecordDto personaEncontrada = controlador.buscarPersonaPorNombre(nombreBuscado);

        if (personaEncontrada != null) {
            System.out.println("\n--- ¡Persona encontrada! ---");
            System.out.println("Nombre: " + personaEncontrada.nombre());
            System.out.println("Vive en: " + personaEncontrada.domicilio().getCalle() + " " + personaEncontrada.domicilio().getNumero());
        } else {
            System.out.println("\n--- Persona no encontrada. ---");
            System.out.println("No se encontró a nadie con el nombre '" + nombreBuscado + "'.");
        }

        scanner.close();
        System.out.println("\n------------------------------------");
        System.out.println("      Búsqueda finalizada.          ");
        System.out.println("------------------------------------");
    }
}

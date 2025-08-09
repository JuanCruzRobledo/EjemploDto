import java.util.List;

public class Controlador {
    private final Servicio servicio;

    public Controlador() {
        this.servicio = new Servicio();
    }

    public PersonaRecordDto buscarPersonaPorNombre(String nombreBuscado) {
        List<Persona> listaDePersonas = servicio.obtenerTodasLasPersonas();
        for (Persona persona : listaDePersonas) {
            if (persona.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return new PersonaRecordDto(persona.getNombre(), persona.getDomicilio());
            }
        }
        return null;
    }
}

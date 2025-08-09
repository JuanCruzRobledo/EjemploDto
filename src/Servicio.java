import java.util.ArrayList;
import java.util.List;

public class Servicio {
    private List<Persona> personas = new ArrayList<>();

    public Servicio() {
        personas.add(new Persona("Ana", "Gomez", 28, "ana@mail.com", new DomicilioDto("Calle A", 123)));
        personas.add(new Persona("Juan", "Pérez", 35, "juan@mail.com", new DomicilioDto("Calle B", 456)));
        personas.add(new Persona("Pedro", "Sanchez", 40, "pedro@mail.com", new DomicilioDto("Calle C", 789)));
        personas.add(new Persona("Maria", "Lopez", 22, "maria@mail.com", new DomicilioDto("Avenida Central", 10)));
        personas.add(new Persona("Luis", "Martinez", 30, "luis@mail.com", new DomicilioDto("Calle Los Andes", 200)));
    }

    public List<Persona> obtenerTodasLasPersonas() {
        return personas;
    }
}
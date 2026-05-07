
import java.util.*;

interface DocumentoP {
    DocumentoP clonar();
    String contenido();
}

class DocumentoPDFP implements DocumentoP {
    private final String nombre;
    private final List<String> paginas;

    public DocumentoPDFP(String nombre, List<String> paginas) {
        this.nombre = nombre;
        this.paginas = new ArrayList<>(paginas);
    }

    @Override
    public DocumentoP clonar() {
        // Copia profunda controlada
        return new DocumentoPDFP(nombre, paginas);
    }

    @Override
    public String contenido() {
        return "PDF{" + "nombre=" + nombre + ", paginas=" + paginas.size() + "}";
    }
}

public class Prototype {
    public static void main(String[] args) {
        DocumentoP original = new DocumentoPDFP("Guia", Arrays.asList("p1", "p2", "p3"));
        DocumentoP copia = original.clonar();

        System.out.println(original.contenido());
        System.out.println(copia.contenido());
    }
}


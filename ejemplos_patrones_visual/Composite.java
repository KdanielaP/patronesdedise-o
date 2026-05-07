// Composite (Java)
// Ejecuta:
//   javac ejemplos_patrones_visual\Composite.java && java Composite

interface Componente {
    void operar();
}

class Hoja implements Componente {
    private final String nombre;

    public Hoja(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void operar() {
        System.out.println("Hoja: " + nombre);
    }
}

class Rama implements Componente {
    private final java.util.List<Componente> hijos = new java.util.ArrayList<>();

    public void agregar(Componente c) {
        hijos.add(c);
    }

    @Override
    public void operar() {
        System.out.println("Rama start");
        for (Componente c : hijos) c.operar();
        System.out.println("Rama end");
    }
}

public class Composite {
    public static void main(String[] args) {
        Rama arbol = new Rama();
        arbol.agregar(new Hoja("A"));

        Rama sub = new Rama();
        sub.agregar(new Hoja("B"));
        sub.agregar(new Hoja("C"));

        arbol.agregar(sub);
        arbol.operar();
    }
}


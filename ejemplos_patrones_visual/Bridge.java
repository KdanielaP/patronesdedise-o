// Bridge (Java)
// Ejecuta:
//   javac ejemplos_patrones_visual\Bridge.java && java Bridge

interface ImplementacionColor {
    String pintar();
}

class Rojo implements ImplementacionColor {
    public String pintar() { return "Pintando rojo"; }
}

class Azul implements ImplementacionColor {
    public String pintar() { return "Pintando azul"; }
}

abstract class Forma {
    protected final ImplementacionColor color;

    protected Forma(ImplementacionColor color) {
        this.color = color;
    }

    public abstract String dibujar();
}

class Circulo extends Forma {
    public Circulo(ImplementacionColor color) {
        super(color);
    }

    @Override
    public String dibujar() {
        return color.pintar() + " - Dibujando un círculo";
    }
}

class Cuadrado extends Forma {
    public Cuadrado(ImplementacionColor color) {
        super(color);
    }

    @Override
    public String dibujar() {
        return color.pintar() + " - Dibujando un cuadrado";
    }
}

public class Bridge {
    public static void main(String[] args) {
        Forma f1 = new Circulo(new Rojo());
        Forma f2 = new Cuadrado(new Azul());

        System.out.println(f1.dibujar());
        System.out.println(f2.dibujar());
    }
}


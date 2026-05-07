// Factory Method (Java)
// Ejecuta:
//   javac ejemplos_patrones_visual\FactoryMethod.java && java FactoryMethod

interface ProductoFM {
    String nombre();
}

class ProductoA_FM implements ProductoFM {
    public String nombre() { return "Producto A"; }
}

class ProductoB_FM implements ProductoFM {
    public String nombre() { return "Producto B"; }
}

abstract class Creador_FM {
    public final ProductoFM crear(String tipo) {
        return crearProducto(tipo);
    }

    protected abstract ProductoFM crearProducto(String tipo);
}

class CreadorConcreto_FM extends Creador_FM {
    @Override
    protected ProductoFM crearProducto(String tipo) {
        return switch (tipo) {
            case "A" -> new ProductoA_FM();
            case "B" -> new ProductoB_FM();
            default -> throw new IllegalArgumentException("Tipo no soportado: " + tipo);
        };
    }
}

public class FactoryMethod {
    public static void main(String[] args) {
        Creador_FM creador = new CreadorConcreto_FM();
        System.out.println(creador.crear("A").nombre());
        System.out.println(creador.crear("B").nombre());
    }
}


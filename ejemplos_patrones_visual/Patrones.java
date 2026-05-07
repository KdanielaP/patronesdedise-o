// Ejemplos de patrones (Java) - incluye "Abstract Builder" como Abstract Factory y "Builder" como Builder
// Ejecuta (desde la carpeta del proyecto):
//   javac ejemplos_patrones_visual\Patrones.java
//   java -cp . Patrones

import java.util.*;

public class Patrones {

    // ------------- Factory Method -------------
    interface ProductoFM { String nombre(); }
    static class ProductoA implements ProductoFM { public String nombre(){ return "Producto A"; } }
    static class ProductoB implements ProductoFM { public String nombre(){ return "Producto B"; } }

    static abstract class FabricaFM {
        public final ProductoFM crear(String tipo){
            return crearProducto(tipo);
        }
        protected abstract ProductoFM crearProducto(String tipo);
    }

    static class FabricaConcretaFM extends FabricaFM {
        @Override protected ProductoFM crearProducto(String tipo) {
            return switch (tipo) {
                case "A" -> new ProductoA();
                case "B" -> new ProductoB();
                default -> throw new IllegalArgumentException("Tipo no soportado: " + tipo);
            };
        }
    }

    // ------------- Abstract Factory (tu lista: "Abstract Builder") -------------
    interface BotonAF { String tipo(); }
    interface TemaAF { BotonAF crearBoton(); }

    static class BotonWindows implements BotonAF { public String tipo(){ return "Windows"; } }
    static class BotonMac implements BotonAF { public String tipo(){ return "Mac"; } }

    static class TemaWindows implements TemaAF {
        public BotonAF crearBoton(){ return new BotonWindows(); }
    }
    static class TemaMac implements TemaAF {
        public BotonAF crearBoton(){ return new BotonMac(); }
    }

    interface FabricaDeTemaAF { TemaAF crearTema(); }
    static class FabricaWindowsAF implements FabricaDeTemaAF {
        public TemaAF crearTema(){ return new TemaWindows(); }
    }
    static class FabricaMacAF implements FabricaDeTemaAF {
        public TemaAF crearTema(){ return new TemaMac(); }
    }

    // ------------- Builder -------------
    static class PizzaB {
        private final String masa;
        private final String queso;
        private final List<String> toppings;

        private PizzaB(String masa, String queso, List<String> toppings) {
            this.masa = masa;
            this.queso = queso;
            this.toppings = toppings;
        }

        public String toString() {
            return "Pizza{" + "masa=" + masa + ", queso=" + queso + ", toppings=" + String.join(",", toppings) + "}";
        }

        static class Builder {
            private String masa;
            private String queso;
            private final List<String> toppings = new ArrayList<>();

            public Builder masa(String masa){ this.masa = masa; return this; }
            public Builder queso(String queso){ this.queso = queso; return this; }
            public Builder toppings(String... items){ toppings.addAll(Arrays.asList(items)); return this; }

            public PizzaB build(){ return new PizzaB(masa, queso, toppings); }
        }
    }

    // ------------- Prototype -------------
    interface DocumentoP extends Cloneable {
        DocumentoP clonar();
        String contenido();
    }

    static class DocumentoPDFP implements DocumentoP {
        private final String nombre;
        private final List<String> paginas;

        DocumentoPDFP(String nombre, List<String> paginas) {
            this.nombre = nombre;
            this.paginas = new ArrayList<>(paginas);
        }

        @Override public DocumentoP clonar() {
            return new DocumentoPDFP(nombre, paginas);
        }

        @Override public String contenido() {
            return "PDF{" + "nombre=" + nombre + ", paginas=" + paginas.size() + "}";
        }
    }

    // ------------- Singleton -------------
    static class ConfigSingleton {
        private static final ConfigSingleton INSTANCIA = new ConfigSingleton();
        private String modo = "DEFAULT";
        private ConfigSingleton() {}
        public static ConfigSingleton getInstancia(){ return INSTANCIA; }
        public void setModo(String modo){ this.modo = modo; }
        public String getModo(){ return modo; }
    }

    // ------------- Adapter -------------
    interface EnchufeA {
        void conectar();
    }

    static class EnchufeEuropeoA {
        public void conectarEuropeo() {
            System.out.println("Conectando enchufe europeo (220V).");
        }
    }

    static class AdaptadorEnchufeA implements EnchufeA {
        private final EnchufeEuropeoA europeo;
        AdaptadorEnchufeA(EnchufeEuropeoA europeo){ this.europeo = europeo; }
        @Override public void conectar() {
            europeo.conectarEuropeo();
            System.out.println("Adaptado para el dispositivo.");
        }
    }

    // ------------- Bridge -------------
    interface ImplementacionColorB { String pintar(); }
    static class RojoB implements ImplementacionColorB { public String pintar(){ return "Pintando rojo"; } }
    static class AzulB implements ImplementacionColorB { public String pintar(){ return "Pintando azul"; } }

    static abstract class FormaB {
        protected final ImplementacionColorB color;
        protected FormaB(ImplementacionColorB color){ this.color = color; }
        public abstract String dibujar();
    }

    static class CirculoB extends FormaB {
        CirculoB(ImplementacionColorB color){ super(color); }
        @Override public String dibujar(){ return color.pintar() + " - Dibujando un círculo"; }
    }

    static class CuadradoB extends FormaB {
        CuadradoB(ImplementacionColorB color){ super(color); }
        @Override public String dibujar(){ return color.pintar() + " - Dibujando un cuadrado"; }
    }

    // ------------- Composite -------------
    interface ComponenteC { void operar(); }

    static class HojaC implements ComponenteC {
        private final String nombre;
        HojaC(String nombre){ this.nombre = nombre; }
        @Override public void operar(){ System.out.println("Hoja: " + nombre); }
    }

    static class RamaC implements ComponenteC {
        private final List<ComponenteC> hijos = new ArrayList<>();
        public void agregar(ComponenteC c){ hijos.add(c); }
        @Override public void operar(){
            System.out.println("Rama start");
            for (ComponenteC c : hijos) c.operar();
            System.out.println("Rama end");
        }
    }

    // ------------- Main: muestra todos -------------
    public static void main(String[] args) {
        System.out.println("===== Factory Method =====");
        FabricaFM fm = new FabricaConcretaFM();
        System.out.println(fm.crear("A").nombre());
        System.out.println(fm.crear("B").nombre());

        System.out.println("\n===== Abstract Factory =====");
        FabricaDeTemaAF fabrica = new FabricaWindowsAF();
        TemaAF tema = fabrica.crearTema();
        System.out.println("Tema botón: " + tema.crearBoton().tipo());

        System.out.println("\n===== Builder =====");
        PizzaB pizza = new PizzaB.Builder()
                .masa("delgada")
                .queso("mozzarella")
                .toppings("pepperoni", "olivas")
                .build();
        System.out.println(pizza);

        System.out.println("\n===== Prototype =====");
        DocumentoP original = new DocumentoPDFP("Guia", Arrays.asList("p1","p2","p3"));
        DocumentoP copia = original.clonar();
        System.out.println(original.contenido());
        System.out.println(copia.contenido());

        System.out.println("\n===== Singleton =====");
        ConfigSingleton c1 = ConfigSingleton.getInstancia();
        ConfigSingleton c2 = ConfigSingleton.getInstancia();
        c1.setModo("PRO");
        System.out.println(c2.getModo());

        System.out.println("\n===== Adapter =====");
        EnchufeA enchufe = new AdaptadorEnchufeA(new EnchufeEuropeoA());
        enchufe.conectar();

        System.out.println("\n===== Bridge =====");
        FormaB f1 = new CirculoB(new RojoB());
        FormaB f2 = new CuadradoB(new AzulB());
        System.out.println(f1.dibujar());
        System.out.println(f2.dibujar());

        System.out.println("\n===== Composite =====");
        RamaC arbol = new RamaC();
        arbol.agregar(new HojaC("A"));
        RamaC sub = new RamaC();
        sub.agregar(new HojaC("B"));
        sub.agregar(new HojaC("C"));
        arbol.agregar(sub);
        arbol.operar();
    }
}


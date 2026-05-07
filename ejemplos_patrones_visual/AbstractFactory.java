// Abstract Factory (tu lista: "Abstract Builder") (Java)
// Ejecuta:
//   javac ejemplos_patrones_visual\AbstractFactory.java && java AbstractFactory

interface Boton {
    String tipo();
}

interface Tema {
    Boton crearBoton();
}

interface FabricaDeTema {
    Tema crearTema();
}

// Productos Windows
class BotonWindows implements Boton {
    public String tipo() { return "Windows"; }
}

class TemaWindows implements Tema {
    public Boton crearBoton() { return new BotonWindows(); }
}

// Productos Mac
class BotonMac implements Boton {
    public String tipo() { return "Mac"; }
}

class TemaMac implements Tema {
    public Boton crearBoton() { return new BotonMac(); }
}

// Fábricas (familias)
class FabricaWindows implements FabricaDeTema {
    public Tema crearTema() { return new TemaWindows(); }
}

class FabricaMac implements FabricaDeTema {
    public Tema crearTema() { return new TemaMac(); }
}

public class AbstractFactory {
    public static void main(String[] args) {
        FabricaDeTema fabrica = new FabricaWindows();
        Tema tema = fabrica.crearTema();
        System.out.println("Tema botón: " + tema.crearBoton().tipo());

        FabricaDeTema fabricaMac = new FabricaMac();
        Tema temaMac = fabricaMac.crearTema();
        System.out.println("Tema botón: " + temaMac.crearBoton().tipo());
    }
}


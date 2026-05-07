// Adapter (Java)
// Ejecuta:
//   javac ejemplos_patrones_visual\Adapter.java && java Adapter

interface Enchufe {
    void conectar();
}

class EnchufeEuropeo {
    public void conectarEuropeo() {
        System.out.println("Conectando enchufe europeo (220V). ");
    }
}

class AdaptadorEnchufe implements Enchufe {
    private final EnchufeEuropeo europeo;

    public AdaptadorEnchufe(EnchufeEuropeo europeo) {
        this.europeo = europeo;
    }

    @Override
    public void conectar() {
        europeo.conectarEuropeo();
        System.out.println("Adaptado para el dispositivo.");
    }
}

public class Adapter {
    public static void main(String[] args) {
        Enchufe enchufe = new AdaptadorEnchufe(new EnchufeEuropeo());
        enchufe.conectar();
    }
}


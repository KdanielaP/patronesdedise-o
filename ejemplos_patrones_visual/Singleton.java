// Singleton (Java)
// Ejecuta:
//   javac ejemplos_patrones_visual\Singleton.java && java Singleton

class ConfigSingleton {
    private static final ConfigSingleton INSTANCIA = new ConfigSingleton();
    private String modo = "DEFAULT";

    private ConfigSingleton() {}

    public static ConfigSingleton getInstancia() {
        return INSTANCIA;
    }

    public void setModo(String modo) {
        this.modo = modo;
    }

    public String getModo() {
        return modo;
    }
}

public class Singleton {
    public static void main(String[] args) {
        ConfigSingleton c1 = ConfigSingleton.getInstancia();
        ConfigSingleton c2 = ConfigSingleton.getInstancia();

        c1.setModo("PRO");
        System.out.println(c2.getModo());
    }
}


// Builder (Java)
// Ejecuta:
//   javac ejemplos_patrones_visual\Builder.java && java Builder

import java.util.*;

class Pizza {
    private final String masa;
    private final String queso;
    private final List<String> toppings;

    private Pizza(String masa, String queso, List<String> toppings) {
        this.masa = masa;
        this.queso = queso;
        this.toppings = toppings;
    }

    @Override
    public String toString() {
        return "Pizza{" + "masa=" + masa + ", queso=" + queso + ", toppings=" + String.join(",", toppings) + "}";
    }

    public static class Builder {
        private String masa;
        private String queso;
        private final List<String> toppings = new ArrayList<>();

        public Builder masa(String masa) { this.masa = masa; return this; }
        public Builder queso(String queso) { this.queso = queso; return this; }
        public Builder toppings(String... items) { toppings.addAll(Arrays.asList(items)); return this; }

        public Pizza build() {
            return new Pizza(masa, queso, new ArrayList<>(toppings));
        }
    }
}

public class Builder {
    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder()
                .masa("delgada")
                .queso("mozzarella")
                .toppings("pepperoni", "olivas")
                .build();
        System.out.println(pizza);
    }
}


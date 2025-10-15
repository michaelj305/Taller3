package co.edu.uniquindio.poo;

// Decorador concreto que agrega chocolate al café
public class ChocolateDecorator extends CafeDecorator {
    public ChocolateDecorator(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String descripcion() {
        return cafe.descripcion() + " + chocolate";
    }

    @Override
    public double costo() {
        return cafe.costo() + 700; // Agrega el costo del chocolate
    }
}


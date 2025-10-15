package co.edu.uniquindio.poo;

// Decorador concreto que agrega crema al café
public class CremaDecorator extends CafeDecorator {
    public CremaDecorator(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String descripcion() {
        return cafe.descripcion() + " + crema";
    }

    @Override
    public double costo() {
        return cafe.costo() + 600; // Agrega el costo de la crema
    }
}


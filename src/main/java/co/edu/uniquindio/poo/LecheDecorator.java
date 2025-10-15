package co.edu.uniquindio.poo;

// Decorador concreto que agrega leche al café
public class LecheDecorator extends CafeDecorator {
    public LecheDecorator(Cafe cafe) {
        super(cafe);
    }

    @Override
    public String descripcion() {
        return cafe.descripcion() + " + leche";
    }

    @Override
    public double costo() {
        return cafe.costo() + 500; // Agrega el costo de la leche
    }
}


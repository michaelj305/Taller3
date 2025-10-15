package co.edu.uniquindio.poo;

// Clase abstracta que sirve como base para los decoradores
// Todos los ingredientes adicionales heredan de aquí
public abstract class CafeDecorator implements Cafe {
    protected Cafe cafe; // Referencia al café que se está decorando

    public CafeDecorator(Cafe cafe) {
        this.cafe = cafe;
    }
}

package co.edu.uniquindio.poo;

// Clase concreta que representa un café simple sin agregados
public class CafeBase implements Cafe {
    @Override
    public String descripcion() {
        return "Café básico";
    }

    @Override
    public double costo() {
        return 2000; // Precio base del café
        
    }
}


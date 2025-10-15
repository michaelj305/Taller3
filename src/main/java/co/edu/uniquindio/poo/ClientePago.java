package co.edu.uniquindio.poo;

// Clase cliente que usa la interfaz del nuevo sistema de pago
public class ClientePago {
    private PagoActual metodoPago;

    public ClientePago(PagoActual metodoPago) {
        this.metodoPago = metodoPago;
    }

    // Llama al método "pagar" del sistema configurado
    public void realizarPago(double monto) {
        metodoPago.pagar(monto);
    }
}


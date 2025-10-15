package co.edu.uniquindio.poo;

// Adaptador que permite usar el sistema de pago viejo
// como si fuera el nuevo sistema moderno
public class PagoAdapter implements PagoActual {
    private PagoAntiguo sistemaViejo;

    public PagoAdapter(PagoAntiguo sistemaViejo) {
        this.sistemaViejo = sistemaViejo;
    }

    @Override
    public void pagar(double monto) {
        // Se traduce la llamada moderna al método antiguo
        sistemaViejo.pagarEnPesos(monto);
    }
}


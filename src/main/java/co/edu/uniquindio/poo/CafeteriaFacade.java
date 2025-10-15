package co.edu.uniquindio.poo;

// Clase que implementa el patrón Facade
// Simplifica el uso del sistema completo (preparar café + pagar)
public class CafeteriaFacade {
    public void atenderCliente() {
        //Preparar el café usando los decoradores
        Cafe cafe = new CafeBase();
        cafe = new LecheDecorator(cafe);
        cafe = new ChocolateDecorator(cafe);
        System.out.println("Preparando: " + cafe.descripcion());
        System.out.println("Total: $" + cafe.costo());

        //Procesar el pago usando el adaptador
        PagoAntiguo viejo = new PagoAntiguo();
        PagoActual adaptado = new PagoAdapter(viejo);
        ClientePago cliente = new ClientePago(adaptado);
        cliente.realizarPago(cafe.costo());

        //Mensaje final
        System.out.println("✅ Pedido completado. ¡Disfrute su café!");
    }
}


import Adapter.LegacyBillingAdapter;
import Model.Cliente;
import Model.Pedido;
import Service.FacturaService;
import Service.LegacyBillingSystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE FACTURACION - TIENDA MINORISTA ===\n");

        Cliente cliente = new Cliente("Sir Diego", "75123456");
        Pedido pedido = new Pedido("PED-001", cliente, 3000.20);

        pedido.validar();

        if (pedido.isValidado()) {

            FacturaService facturaService = new LegacyBillingAdapter(
                    new LegacyBillingSystem()
            );

            System.out.println("\n--- Emitiendo factura electronica ---");
            boolean exito = facturaService.emitirFactura(
                    pedido.getCliente(),
                    pedido.getMonto()
            );

            System.out.println("\n--- Estado de la factura ---");
            if (exito) {
                System.out.println("OK: " + facturaService.obtenerEstadoUltimaFactura());
                System.out.println("Cliente: " + pedido.getCliente().getNombre());
                System.out.println("Monto facturado: S/ " + pedido.getMonto());
            } else {
                System.out.println("ERROR: " + facturaService.obtenerEstadoUltimaFactura());
            }
        } else {
            System.out.println("El pedido no fue validado, no se puede facturar");
        }
    }
}
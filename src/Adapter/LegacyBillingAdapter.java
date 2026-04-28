package Adapter;

import Model.Cliente;
import Service.FacturaService;
import Service.LegacyBillingSystem;

public class LegacyBillingAdapter implements FacturaService {

    private LegacyBillingSystem legacySystem;
    private int ultimoCodigoFactura;

    public LegacyBillingAdapter(LegacyBillingSystem legacySystem) {
        this.legacySystem = legacySystem;
        this.ultimoCodigoFactura = 0;
    }

    @Override
    public boolean emitirFactura(Cliente cliente, double monto) {
        System.out.println("[ADAPTER] Traduciendo llamada moderna -> legacy...");

        String nombreCliente = cliente.getNombre();
        String documento = cliente.getDocumento();
        float montoLegacy = (float) monto;

        int resultado = legacySystem.generateOldInvoice(
                nombreCliente,
                documento,
                montoLegacy
        );

        this.ultimoCodigoFactura = resultado;

        return resultado == 1;
    }

    @Override
    public String obtenerEstadoUltimaFactura() {
        System.out.println("[ADAPTER] Traduciendo consulta de estado...");
        String estadoLegacy = legacySystem.checkInvoiceStatus(ultimoCodigoFactura);

        if (estadoLegacy.equals("OK_INVOICE_GENERATED")) {
            return "Factura emitida exitosamente";
        } else {
            return "Error al emitir la factura";
        }
    }
}
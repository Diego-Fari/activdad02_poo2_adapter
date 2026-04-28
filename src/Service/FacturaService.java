package Service;

import Model.Cliente;

public interface FacturaService {
    boolean emitirFactura(Cliente cliente, double monto);
    String obtenerEstadoUltimaFactura();
}
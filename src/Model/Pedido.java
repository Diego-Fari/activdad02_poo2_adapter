package Model;

public class Pedido {
    private String idPedido;
    private Cliente cliente;
    private double monto;
    private boolean validado;

    public Pedido(String idPedido, Cliente cliente, double monto) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.monto = monto;
        this.validado = false;
    }

    public void validar() {
        System.out.println("Validando pedido " + idPedido + "...");
        this.validado = true;
        System.out.println("Pedido validado correctamente");
    }

    public String getIdPedido() { return idPedido; }
    public Cliente getCliente() { return cliente; }
    public double getMonto() { return monto; }
    public boolean isValidado() { return validado; }
}
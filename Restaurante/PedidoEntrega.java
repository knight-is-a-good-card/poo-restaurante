package Restaurante;

public class PedidoEntrega extends Pedido {

    @Override
    public double calcularTaxa() {
        return 7.00;
    }
}
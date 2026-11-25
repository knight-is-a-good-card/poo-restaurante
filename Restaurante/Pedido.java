package Restaurante;

import java.util.ArrayList;

public abstract class Pedido {

    private ArrayList<ItemPedido> itens = new ArrayList<>();
    private String status = "Aberto";

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public double calcularTotal() {
        double total = 0;

        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }

        return total + calcularTaxa();
    }

    public abstract double calcularTaxa();

    public void pagar() {
        if (status.equals("Aberto")) {
            status = "Pago";
            System.out.println("Pedido pago!");
        } else {
            System.out.println("Não é possível pagar o pedido.");
        }
    }

    public void cancelar() {
        if (status.equals("Aberto")) {
            status = "Cancelado";
            System.out.println("Pedido cancelado!");
        }
    }

    public String getStatus() {
        return status;
    }
}
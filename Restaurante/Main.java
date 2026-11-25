package Restaurante;

public class Main {
    public static void main(String[] args) {

        Cliente Kaleb = new Cliente("Kaleb", "99999-1111",  "00000-000");
        Cliente Gabriel = new Cliente("Gabriel", "99999-2222", "11111-111");

        Prato hamburguer = new Prato("Hamburguer", 15);
        Prato batata = new Prato("Batata", 10);

        Pedido pedidoKaleb = new PedidoRestaurante();

        pedidoKaleb.adicionarItem(new ItemPedido(hamburguer, 2));
        pedidoKaleb.adicionarItem(new ItemPedido(batata, 1));

        System.out.println("PEDIDO DE " + Kaleb.getNome());
        System.out.println("Total: R$ " + pedidoKaleb.calcularTotal());

        pedidoKaleb.pagar();

        System.out.println("Status: " + pedidoKaleb.getStatus());

        System.out.println("--------------------------");

        Pedido pedidoGabriel = new PedidoEntrega();

        pedidoGabriel.adicionarItem(new ItemPedido(hamburguer, 2));
        pedidoGabriel.adicionarItem(new ItemPedido(batata, 1));

        System.out.println("PEDIDO DE " + Gabriel.getNome());
        System.out.println("Total: R$ " + pedidoGabriel.calcularTotal());

        pedidoGabriel.cancelar();
        pedidoGabriel.pagar();

        System.out.println("Status: " + pedidoGabriel.getStatus());
    }
}
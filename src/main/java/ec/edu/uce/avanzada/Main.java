package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private ClienteService clienteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Cliente cliente = new Cliente();
        cliente.setNombre("Erick Capa");
        cliente.setCedula("1234567890");

        Pedido pedido1 = new Pedido();
        pedido1.setNumero("001");
        pedido1.setFecha(LocalDate.now());
        pedido1.setCliente(cliente);

        Pedido pedido2 = new Pedido();
        pedido2.setNumero("002");
        pedido2.setFecha(LocalDate.now());
        pedido2.setCliente(cliente);

        Pedido pedido3 = new Pedido();
        pedido3.setNumero("003");
        pedido3.setFecha(LocalDate.now());
        pedido3.setCliente(cliente);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(pedido1);
        pedidos.add(pedido2);
        pedidos.add(pedido3);

        cliente.setPedidos(pedidos);

        this.clienteService.insertar(cliente);

        
        return 0;
    }
}
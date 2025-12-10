import java.util.ArrayList;
import java.util.List;

public class Tienda {

    private final int sillas;
    private final List<Cliente> lista = new ArrayList<>();

    public Tienda() {
        this.sillas = 5;
    }

    public synchronized boolean entrar(Cliente c) {
        if (lista.size() >= sillas) {
            return false;
        }
        lista.addLast(c);
        System.out.println("Cliente "+ c.getId()+" entra, hay "+lista.size()+" clientes.");
        notifyAll();
        return true;
    }

    public synchronized Cliente siguienteCliente() throws InterruptedException {
        while (lista.isEmpty()) {
            System.out.println("El barbero se duerme");
            wait();
        }
        return lista.removeFirst();
    }
}


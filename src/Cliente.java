public class Cliente implements Runnable {

    private boolean terminado = false;
    private final Tienda tienda;
    private final int id;

    public Cliente(Tienda tienda, int id) {
        this.tienda = tienda;
        this.id = id;
    }

    public int getId() {return id;}

    public synchronized void esperarHastaTerminado() throws InterruptedException {
        while (!terminado) {
            this.wait();
        }
    }

    public synchronized void avisarCliente() throws InterruptedException {
        terminado = true;
        System.out.println("Cliente "+id+" ha terminado");
        this.notify(); // despertar SOLO a este cliente
    }

    @Override
    public void run() {
        Cliente c = this;

        // Intentar entrar a la sala de espera
        boolean intento = tienda.entrar(c);
        if (!intento) {
            System.out.println("Cliente " + id + " se va: sala llena");
            return;
        }

        // Esperar a que el barbero termine el corte
        try {
            c.esperarHastaTerminado();
            System.out.println("Cliente " + id + " salió con corte listo");
        } catch (InterruptedException e) {
            System.out.println("Cliente " + id + " interrumpido mientras esperaba");
            Thread.currentThread().interrupt();
        }
    }
}

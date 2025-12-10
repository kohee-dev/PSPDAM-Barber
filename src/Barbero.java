public class Barbero implements Runnable {
    private final Tienda tienda;
    private final long haircutMillis;

    public Barbero(Tienda tienda, long haircutMillis) {
        this.tienda = tienda;
        this.haircutMillis = haircutMillis;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Cliente c = tienda.siguienteCliente();
                System.out.println("Cortando pelo a cliente " + c.getId() );
                Thread.sleep(haircutMillis);
                c.avisarCliente();
                System.out.println(Thread.currentThread().getName() + ": corte terminado");
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrumpido, cerrando barbería.");
            Thread.currentThread().interrupt();
        }
    }
}

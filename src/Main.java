//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda();

        Thread barbero = new Thread(new Barbero(tienda,4000), "Barbero");
        barbero.start();

        int i=0;
        while(true) {
            Thread cliente = new Thread(new Cliente( tienda, i), "Cliente-" + i);
            cliente.start();

            try {
                Thread.sleep((long) (1000*(Math.random()*2+1)));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            i++;
        }
    }
}
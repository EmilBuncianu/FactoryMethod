
public class Main {
    public static void main(String[] args) {
        TransportFactory fabrica = new TransportFactory();

        // Programul nu știe exact ce obiect va primi, știe doar că "livrează"
        Transport t1 = fabrica.creeazaTransport("CAMION");
        t1.livreaza();

        Transport t2 = fabrica.creeazaTransport("NAVA");
        t2.livreaza();
    }
}

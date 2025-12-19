public class TransportFactory {
    // Metoda Factory
    public Transport creeazaTransport(String tip) {
        if (tip == null || tip.isEmpty()) return null;

        if (tip.equalsIgnoreCase("CAMION")) {
            return new Camion();
        } else if (tip.equalsIgnoreCase("NAVA")) {
            return new Nava();
        }

        return null;
    }
}

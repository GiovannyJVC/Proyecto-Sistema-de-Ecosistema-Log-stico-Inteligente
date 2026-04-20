public class Main {
    public static void main(String[] args) {
        CentroControl centro = new CentroControl();
        DronTransporte dron1 = new DronTransporte(11);
        CamionAutonomo camion1 = new CamionAutonomo(28);
        dron1.sincronizarGPS();
        centro.registrarUnidad(dron1);
        centro.registrarUnidad(camion1);
        centro.monitorearFlota();
    }
}
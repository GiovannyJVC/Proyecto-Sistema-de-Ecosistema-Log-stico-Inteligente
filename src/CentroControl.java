// Ejercicio 4 - Gestión de Datos y Estructura (Colecciones y Composición) AlumnoRealizado: Giovanny Velazquez
import java.util.ArrayList;
public class CentroControl {
    private ArrayList<Vehiculo> flota;

    public CentroControl() {
        this.flota = new ArrayList<>();
    }

    public void registrarUnidad(Vehiculo v) {
        flota.add(v);
        System.out.println("Unidad con ID " + v.getId() + " registrada en la flota.");
    }

    public void monitorearFlota() {
        System.out.println("\n--- Monitoreando Flota ---");
        for (Vehiculo v : flota) {
            v.patronMovimiento();
        }
    }
}
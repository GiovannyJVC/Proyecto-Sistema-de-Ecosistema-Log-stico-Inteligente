// Ejercicio 3 Concreción y Polimorfismo (Sobreescritura)  AlumnoRealizado: Giovanny Velazquez
public class DronTransporte extends Vehiculo implements IConectable {
    public DronTransporte(int id) {
        super(id);
    }

    @Override
    public void patronMovimiento() {
        System.out.println("Dron con ID " + getId() + ": Volando en patrón de cuadrícula.");
    }

    @Override
    public void sincronizarGPS() {
        System.out.println("Dron con ID " + getId() + ": GPS sincronizado vía satélite.");
    }
}
// Ejercicio 3 Concreción y Polimorfismo (Sobreescritura)  AlumnoRealizado: Giovanny Velazquez
public class CamionAutonomo extends Vehiculo {

    public CamionAutonomo(int id) {
        super(id);
    }

    @Override
    public void patronMovimiento() {
        System.out.println("Camión Autónomo con ID " + getId() + ": Siguiendo ruta por carretera principal.");
    }
}
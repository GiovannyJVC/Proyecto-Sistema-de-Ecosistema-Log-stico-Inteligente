// Ejercicio 1 - Definición de la Identidad (Clase Abstracta y Herencia) AlumnoRealizado: Cristel Ayala
public abstract class Vehiculo {
    private int id;

    public Vehiculo(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract void patronMovimiento();
}
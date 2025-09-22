package models;

public class Camion extends vehiculo implements vehiculo.Combustible {
    @Override
    public void Marca() {
        System.out.println("Toyota");
    }

    @Override
    public void Modelo() {
        System.out.println("45TS");
    }

    @Override
    public void mover() {
        System.out.println("Vamos a 240 chico");
    }

    @Override
    public void recargar() {

        System.out.println("Recargando el vehiculo");
    }
}

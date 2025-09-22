package models;

public class Carro extends vehiculo implements vehiculo.Combustible{


    @Override
    public void Marca() {
        System.out.println("Ferrari");
    }

    @Override
    public void Modelo() {
        System.out.println("488 Spider");
    }

    @Override
    public void mover() {
        System.out.println("El auto va a 200km/h");
    }


    @Override
    public void recargar() {
        System.out.println("Recargando el vehiculo");
    }
}

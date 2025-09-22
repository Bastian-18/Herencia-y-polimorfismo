package models;

public class Moto extends vehiculo{
    @Override
    public void Marca() {
        System.out.println("Honda");
    }

    @Override
    public void Modelo() {
        System.out.println("CBF150S");
    }

    @Override
    public void mover() {
        System.out.println("y la moto hace rum rum");
    }
}

package models;

public abstract class vehiculo { // Clase Abstract de vehiculo

    public abstract void Marca();
    public abstract void Modelo();
    public abstract void mover(); // Metodo Abstracto de mover
    public interface Combustible {
        void recargar(); // método abstracto (sin cuerpo)
    }

}



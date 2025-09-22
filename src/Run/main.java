package Run;

import models.Camion;
import models.Carro;
import models.Moto;

public class main {

    public static void main(String[] args) {
        Camion camion = new Camion();
        camion.Marca();
        camion.Modelo();
        camion.mover();
        camion.recargar();

        Carro carro = new Carro();
        carro.Marca();
        carro.Modelo();
        carro.mover();
        carro.recargar();

        Moto moto = new Moto();
        moto.Marca();
        moto.Modelo();
        moto.mover();

    }

}

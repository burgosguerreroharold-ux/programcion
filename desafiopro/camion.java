package desafiopro;

class Camion extends Vehiculo implements Transportable { private double capacidadCarga; // en toneladas

public Camion(String marca, String modelo, int anio, double capacidadCarga) {
    super(marca, modelo, anio);
    this.capacidadCarga = capacidadCarga;
}

public double getCapacidadCarga() { return capacidadCarga; }
public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }

@Override
public void arrancar() {
    System.out.println("El camión " + marca + " está encendiendo su motor diesel.");
}

@Override
public void detener() {
    System.out.println("El camión " + marca + " ha frenado completamente.");
}

@Override
public int capacidadTransporte() {
    return (int) capacidadCarga; // redondea hacia abajo
}

}
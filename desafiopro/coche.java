package desafiopro;

class Coche extends Vehiculo implements Transportable { private int numeroPuertas;

public Coche(String marca, String modelo, int anio, int numeroPuertas) {
    super(marca, modelo, anio);
    this.numeroPuertas = numeroPuertas;
}

public int getNumeroPuertas() { return numeroPuertas; }
public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }

@Override
public void arrancar() {
    System.out.println("El coche " + marca + " está arrancando.");
}

@Override
public void detener() {
    System.out.println("El coche " + marca + " se ha detenido.");
}

@Override
public int capacidadTransporte() {
    return 5; // pasajeros
}

// Sobrecarga de getInfo
public String getInfo(boolean incluirDetalles) {
    if (incluirDetalles) {
        return getInfo() + "\nDetalles del coche: " + numeroPuertas + " puertas";
    } else {
        return getInfo();
    }
}

}
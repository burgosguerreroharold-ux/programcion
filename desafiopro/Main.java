
package desafiopro;

abstract class Vehiculo { protected String marca; protected String modelo; protected int anio;

public Vehiculo(String marca, String modelo, int anio) {
    this.marca = marca;
    this.modelo = modelo;
    this.anio = anio;
}

// Getters y setters
public String getMarca() { return marca; }
public void setMarca(String marca) { this.marca = marca; }

public String getModelo() { return modelo; }
public void setModelo(String modelo) { this.modelo = modelo; }

public int getAnio() { return anio; }
public void setAnio(int anio) { this.anio = anio; }

// Métodos abstractos
public abstract void arrancar();
public abstract void detener();

// Método concreto
public String getInfo() {
    return "Información: Marca=" + marca + ", Modelo=" + modelo + ", Año=" + anio;
}

}

interface Transportable { int capacidadTransporte(); }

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

class Moto extends Vehiculo implements Transportable { private String tipo;

// Constructor con tipo
public Moto(String marca, String modelo, int anio, String tipo) {
    super(marca, modelo, anio);
    this.tipo = tipo;
}

// Constructor sin tipo (usa un tipo por defecto)
public Moto(String marca, String modelo, int anio) {
    this(marca, modelo, anio, "Standard");
}

public String getTipo() { return tipo; }
public void setTipo(String tipo) { this.tipo = tipo; }

@Override
public void arrancar() {
    System.out.println("La moto " + marca + " está rugiendo.");
}

@Override
public void detener() {
    System.out.println("La moto " + marca + " se ha apagado.");
}

@Override
public int capacidadTransporte() {
    return 2;
}

}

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

public class Main { public static void main(String[] args) { Vehiculo[] vehiculos = new Vehiculo[3];

vehiculos[0] = new Coche("Toyota", "Corolla", 2020, 4);
    vehiculos[1] = new Moto("Honda", "CBR", 2022, "Deportiva");
    vehiculos[2] = new Camion("Volvo", "FM", 2021, 10.0);

    // Usando polimorfismo para arrancar y detener
    for (Vehiculo v : vehiculos) {
        v.arrancar();
        v.detener();
        System.out.println(v.getInfo());

        // Si es coche, usamos la sobrecarga para mostrar detalles
        if (v instanceof Coche) {
            Coche c = (Coche) v;
            System.out.println(c.getInfo(true));
        }

        System.out.println();
    }

    // Mostrar capacidades de transporte
    System.out.println("Capacidad de transporte:");
    for (Vehiculo v : vehiculos) {
        if (v instanceof Transportable) {
            Transportable t = (Transportable) v;
            String tipo = v.getClass().getSimpleName();
            System.out.println(tipo + ": " + t.capacidadTransporte());
        }
    }
}

}
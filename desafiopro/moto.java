package desafiopro;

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
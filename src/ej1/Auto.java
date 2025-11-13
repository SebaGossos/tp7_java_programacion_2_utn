package ej1;

public class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(int cantidadPuertas, String marca, String modelo) {
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }
 
    @Override
    public void mostrarInfo(){
        System.out.println("El auto tiene " + cantidadPuertas + " puertas es de marca " + getMarca() + " y el modelo es " + getModelo() );
    }
    
}

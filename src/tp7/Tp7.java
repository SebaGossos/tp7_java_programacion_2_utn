package tp7;

//import ej1.Auto;
//import ej2.Circulo;
//import ej2.Figura;
//import ej2.Rectangulo;
//import ej3.Empleado;
//import ej3.EmpleadoPlanta;
//import ej3.EmpleadoTemporal;
import ej4.Animal;
import ej4.Gato;
import ej4.Perro;
import ej4.Vaca;
import java.util.ArrayList;


public class Tp7 {

    public static void main(String[] args) {
//        1)
//        Auto auto = new Auto(2, "ford", "f100");
//        auto.mostrarInfo();

//        2)
//        ArrayList<Figura> figuras = new ArrayList<>();
//        
////        Crear
//        Circulo c1 = new Circulo(1.3, "circulo 1");
//        Circulo c2 = new Circulo(6.4, "circulo 2");
//        Rectangulo r1 = new Rectangulo(2.34, 5.2, "rectangulo 1");
//        Rectangulo r2 = new Rectangulo(5.34, 3.2, "rectangulo 2");
//        
////        Añadir
//        figuras.add(c1);
//        figuras.add(c2);
//        figuras.add(r1);
//        figuras.add(r2);
//        
////        Mostrar
//        for (Figura f : figuras ) {
//            System.out.println("El area de la figura " + f.getNombre() + " es " + f.calcularArea());
//        }
        
//         3)
//        Inicializamos un array de empleados
//        ArrayList<Empleado> empleados = new ArrayList<>();
//        
////        Creamos empleados y los agregamos al array
//        EmpleadoPlanta e1 = new EmpleadoPlanta();
//        EmpleadoPlanta e2 = new EmpleadoPlanta();
//        EmpleadoTemporal e3 = new EmpleadoTemporal();
//        EmpleadoTemporal e4 = new EmpleadoTemporal();
////        agregamos al array
//        empleados.add(e1);
//        empleados.add(e2);
//        empleados.add(e3);
//        empleados.add(e4);
//        
//        int i = 0;
//        // llamamos al  metodo para calcular sueldo
//        for(Empleado e : empleados) {
//            System.out.println("El empleado " + i + " cobra: " + e.calcularSueldo(e));
//            i++; // Incrementamos el indice
//        }

//      4)
//      Inicializar array vacio
        ArrayList<Animal> animales = new ArrayList<>();

//       Creamos 
        Perro p1 = new Perro();
        Gato g1 = new Gato();
        Vaca v1 = new Vaca();

//        Agregar
        animales.add(p1);
        animales.add(g1);
        animales.add(v1);

        // Recorrer el array y llamar al metodo hacer sonido
        for (Animal a : animales) {
            a.hacerSonido();
        }
    }
    
}

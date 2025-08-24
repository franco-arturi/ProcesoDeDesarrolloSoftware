package clases;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RutinaEjercicio {

    private List<Ejercicio> ejercicios = new ArrayList<Ejercicio>();
    private String titulo;

    public Ejercicio agregarEjercicio() {
        Scanner sc = new Scanner(System.in);
        /*
        * Ir verificar los datos y luego agregarlos a el constructor del ejercicio
        *
        * */

        //nombre, tiene que ser un string lo suficientemente largo
        boolean valido;
        String titulo;
        do{
            System.out.println("Ingrese el titulo del ejercicio");
            titulo = sc.nextLine();
            valido = SistemaValidacionDatos.validarNombre(titulo);
            if(!valido){
                System.out.println("Debe ingresar un titulo valido.");
            }
        }while(!valido);


        //repeticiones
        int repeticion;
        do {
            System.out.println("Ingrese el numero de repeticiones");
            repeticion = sc.nextInt();
            valido = SistemaValidacionDatos.validarRepeticion(repeticion);
            if(!valido){
                System.out.println("Debe ingresar un numero de repeticiones valido.");
            }

        }while(!valido);

        //series
        int series;
        do {
            System.out.println("Ingrese las series del ejercicio");
            series = sc.nextInt();
            valido = SistemaValidacionDatos.validarRepeticion(series);
            if(!valido){
                System.out.println("Debe ingresar un numero de series valido.");
            }
        }while(!valido);

        //descanso
        float tiempoDescanso;
        do {
            System.out.println("Ingrese el tiempo descanso");
            tiempoDescanso = sc.nextFloat();
            valido = SistemaValidacionDatos.validarTiempoDescanso(tiempoDescanso);
            if(!valido){
                System.out.println("Debe ingresar un tiempo de descanso valido.");
            }
        }while(!valido);



        Ejercicio ejercicioAux = new Ejercicio(titulo,repeticion,series,tiempoDescanso);
        return ejercicioAux;

    }
    public void crearRutina(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el titulo de la rutina: ");
        boolean valido;
        String tituloAux;
        do {
            tituloAux = sc.nextLine();
            valido = SistemaValidacionDatos.validarNombre(titulo);
            if (!valido) {
                System.out.println("Debe ingresar un titulo valido.");
            }
        }while(!valido);
        this.titulo = tituloAux;
        System.out.println("Añadir nuevo ejercicio(1) o cerrar sistama(0)");
        valido = false;
        while(!valido){
            //Scanner para numero
            int opcion = sc.nextInt();
            if(opcion == 0){
                this.ejercicios.add(agregarEjercicio());
            }
            else if(opcion == 1){
                valido = true;
            }
        }
    }
    public String getTitulo(){
        return this.titulo;
    }

}

package clases;

import java.util.Scanner;

public class SistemaRutinas {
    /*
    * Dar metodos para crear rutinas, mostrarlas y asignarlas
    * */

    public void crearRutinaEjercicio(Entrenador entrenador) {
        RutinaEjercicio rutina = new RutinaEjercicio();
        rutina.crearRutina();
        entrenador.addRutina(rutina);
    }

    public void asignarRutinas(Entrenador entrenador) {
        Scanner sc = new Scanner(System.in);

        entrenador.imprimirClientes();
        System.out.print("Ingrese el nombre del usuario: ");
        String nombre = sc.nextLine();
        Cliente clienteAux = entrenador.getCliente(nombre);
        if(clienteAux == null){
            System.out.println("El usuario no existe");
            return;
        }
        else {
            System.out.print("Usuario encontrado.");
        }

        entrenador.imprimirRutinas();
        System.out.println("Ingrese nombre de la rutina");
        String titulo = sc.nextLine();



        RutinaEjercicio rutinaAux = entrenador.getRutina(titulo);
        if(rutinaAux == null){
            System.out.println("No se encontro el rutina");
            return;
        }
        else{
            clienteAux.addRutina(rutinaAux);
            System.out.println("El rutina ha sido asignado");
        }
    }



}

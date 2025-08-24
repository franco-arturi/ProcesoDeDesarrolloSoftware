package clases;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Agenda {
    private List<Clase> clases = new ArrayList<Clase>();

    public void reprogramarCliente(Clase clase, Cliente cliente) {
        Date fecha = clase.getFecha();
        String area = clase.getAreaEspecializacion();
        for (Clase claseAux : clases) {
            if (!claseAux.getFecha().equals(fecha) && area.equals(claseAux.getAreaEspecializacion())) {
                Scanner sc = new Scanner(System.in);
                System.out.print(claseAux.getFecha());
                System.out.print("Desea reprogramar a esta fecha? Si(1) No(0): ");
                int opcion = sc.nextInt();
                if (opcion == 1) {
                    claseAux.agregarSolicitud(cliente);
                    return;
                }
                else  {
                    System.out.println("Pasando a la siguiente clase...");
                }
            }
        }

    }

    public void agregarClase(Entrenador entrenador) throws ParseException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresá una fecha (dd/MM/yyyy): ");
        String input = sc.nextLine();

        // Parsear el string a Date usando SimpleDateFormat
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date fecha = sdf.parse(input);

        boolean valido;
        String areaAux;
        do{
            System.out.println("Ingrese area de la clase: ");
            areaAux = sc.nextLine();
            valido=SistemaValidacionDatos.validarNombre(areaAux);
        }while(!valido);{
            System.out.println("Error al ingresar area, intente nuevamente.");
        }

        float precioAux;
        do {
            System.out.println("Ingrese precio de la clase: ");
            precioAux = sc.nextFloat();
            valido = SistemaValidacionDatos.validarPrecio(precioAux);
        }while(!valido);{
            System.out.println("Error al ingresar precio, intente nuevamente.");
        }


        Clase clase = new Clase(fecha,areaAux,entrenador,this,precioAux);
        clases.add(clase);
    }

    public List<Clase> getClases(){
        return clases;
    }
}

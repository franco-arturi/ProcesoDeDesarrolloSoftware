package clases;

import java.util.Scanner;

public class SistemaCreacionUsuario {

    public void registrarCliente(String nombreUsuario, int contrasenia) {


        if (SistemaValidacionUsuario.buscarCliente(nombreUsuario, contrasenia) != null) {
            System.out.println("El cliente ya existe");
            return;
        }
        Scanner sc = new Scanner(System.in);
        Cliente cliente = new Cliente();

        String nombreUsuarioAux = nombreUsuario;
        boolean valido;
        do {
            if (!SistemaValidacionDatos.validarNombre(nombreUsuarioAux)) {
                System.out.print("Ingresá tu nombre de usuario valido: ");
                nombreUsuarioAux = sc.nextLine();

            }
            valido = SistemaValidacionDatos.validarNombre(nombreUsuarioAux);
            if(!valido){
                System.out.println("Nombre de usuario inválido. Probá de nuevo.");
            }
        } while (!valido);
        cliente.setNombreUsuario(nombreUsuarioAux);

        int contraseniaAux = contrasenia;
        do {
            if (!SistemaValidacionDatos.validarContraseña(contraseniaAux)) {
                System.out.print("Ingresá contraseña valida: ");
                contraseniaAux = sc.nextInt();
            }
            valido = SistemaValidacionDatos.validarContraseña(contraseniaAux);
            if(!valido){
                System.out.println("Contraseña invalida, pruebe de nuevo.");
            }
        } while (!valido);


        cliente.setContrasenia(contrasenia);

        String nombre;
        do {
            System.out.print("Ingresá tu nombre: ");
            nombre = sc.nextLine();
            valido = SistemaValidacionDatos.validarNombre(nombre);
            if (!valido) {
                System.out.println("Nombre inválido. Probá de nuevo.");
            }
        } while (!valido);
        cliente.setNombre(nombre);

        // Pedir y validar email
        String mail;
        do {
            System.out.print("Ingresá tu email: ");
            mail = sc.nextLine();
            valido = SistemaValidacionDatos.validarEmail(mail);
            if (!valido) {
                System.out.println("Email inválido. Probá de nuevo.");
            }
        } while (!valido);
        cliente.setEmail(mail);

        // Pedir y validar medio de pago
        String medioPago;
        do {
            System.out.print("Ingresá tu medio de pago (Efectivo, Tarjeta, MercadoPago): ");
            medioPago = sc.nextLine();
            valido = SistemaValidacionDatos.validarMedioPago(medioPago);
            if (!valido) {
                System.out.println("Medio de pago inválido. Probá de nuevo.");
            }
        } while (!valido);
        cliente.setMedioPago(medioPago);

        SistemaValidacionUsuario.addCliente(cliente);
        System.out.println("Cliente registrado con éxito.");
    }

    public void registrarEntrenador(String nombreUsuario, int contrasenia){
        if(clases.SistemaValidacionUsuario.buscarEntrenador(nombreUsuario,contrasenia)!=null){
            System.out.println("El entrenador ya existe");
        }
        else{
            Scanner sc = new Scanner(System.in);
            Entrenador entrenador = new Entrenador();

            String nombreUsuarioAux = nombreUsuario;
            boolean valido;
            do {
                if (!SistemaValidacionDatos.validarNombre(nombreUsuarioAux)) {
                    System.out.print("Ingresá tu nombre de usuario valido: ");
                    nombreUsuarioAux = sc.nextLine();

                }
                valido = SistemaValidacionDatos.validarNombre(nombreUsuarioAux);
                if(!valido){
                    System.out.println("Nombre de usuario inválido. Probá de nuevo.");
                }
            } while (!valido);
            entrenador.setNombreUsuario(nombreUsuarioAux);

            int contraseniaAux = contrasenia;
            do {
                if (!SistemaValidacionDatos.validarContraseña(contraseniaAux)) {
                    System.out.print("Ingresá contraseña valida: ");
                    contraseniaAux = sc.nextInt();
                }
                valido = SistemaValidacionDatos.validarContraseña(contraseniaAux);
                if(!valido){
                    System.out.println("Contraseña invalida, pruebe de nuevo.");
                }
            } while (!valido);

            entrenador.setContrasenia(contrasenia);

            int matricula;
            do {
                System.out.print("Ingresa numero de matricula: ");
                matricula = sc.nextInt();
                valido = SistemaValidacionDatos.valiadarMatricula(matricula);
                if (!valido) {
                    System.out.print("Numero de matricula incorrecto. Pruebe de nuevo.");
                }
            } while (!valido);
            entrenador.setNumeroMatricula(matricula);
            entrenador.setHabilitado(true);

            boolean pararBucle = false;
            while(!pararBucle){
                System.out.println("Ingrese area de especializacion o enter para finalizar: ");
                String area = sc.nextLine();
                if (area.equals("")){
                    pararBucle = true;
                }
                else{
                    entrenador.addAreaEspecializacion(area);
                }
            }
        SistemaValidacionUsuario.addEntrenador(entrenador);

        }
    }


}

package clases;

import java.util.List;

public class SistemaValidacionUsuario {
    private static List<Cliente> clientes;
    private static List<Entrenador> entrenadores;

    public static Usuario buscarCliente(String nombreUsuario, int contrasenia){
        Usuario usuario = null;
        for (Cliente cliente : clientes) {
            if (cliente.getNombreUsuario().equals(nombreUsuario) && cliente.getContrasenia() == contrasenia) {
                usuario = cliente;
            }
        }
        return usuario;
    }

    public static Usuario buscarEntrenador(String nombreUsuario, int contrasenia){
        Usuario usuario = null;
        for (Entrenador entrenador : entrenadores) {
            if(entrenador.getNombreUsuario().equals(nombreUsuario) && entrenador.getContrasenia() == contrasenia){
                usuario = entrenador;
            }
        }
        return usuario;
    }
    public static void addCliente(Cliente cliente){
        clientes.add(cliente);
    }
    public static void addEntrenador(Entrenador entrenador){
        entrenadores.add(entrenador);
    }

}

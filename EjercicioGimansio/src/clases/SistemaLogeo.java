package clases;

public class SistemaLogeo {
    public Usuario loginCliente(String usuario, int contrasenia) {
        return SistemaValidacionUsuario.buscarCliente(usuario,contrasenia);
    }
    public Usuario loginEntrenador(String usuario, int contrasenia) {
        return SistemaValidacionUsuario.buscarEntrenador(usuario,contrasenia);
    }
}

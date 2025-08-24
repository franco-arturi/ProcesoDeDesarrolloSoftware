package clases;

public abstract class Usuario {
    protected String nombreUsuario;
    protected int contrasenia;

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    public void setContrasenia(int contrasenia) {
        this.contrasenia = contrasenia;
    }
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    public int getContrasenia() {
        return contrasenia;
    }
}

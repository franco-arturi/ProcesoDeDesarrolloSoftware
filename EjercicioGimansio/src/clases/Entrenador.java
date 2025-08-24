package clases;

import java.util.List;

public class Entrenador extends Usuario{
    private int matricula;
    private boolean habilitado;
    private List<String> areasEspecializacion;
    private List<Cliente> clientes;
    private Billetera billetera = new Billetera();
    private List<RutinaEjercicio> rutinas;


    public void setNumeroMatricula(int matricula){
        this.matricula = matricula;
    }
    public void addAreaEspecializacion(String area){
        this.areasEspecializacion.add(area);
    }
    public void setHabilitado(boolean habilitado){
        this.habilitado = habilitado;
    }
    public void addCliente(Cliente cliente){
        this.clientes.add(cliente);
    }
    public void addRutina(RutinaEjercicio rutina){
        this.rutinas.add(rutina);
    }

    public RutinaEjercicio getRutina(String titulo){
        for(RutinaEjercicio rutina : rutinas){
            if (rutina.getTitulo().equals(titulo)){
                return rutina;
            }
        }
        return null;
    }
    public void imprimirRutinas(){
        for(RutinaEjercicio rutina : rutinas){
            System.out.println(rutina.getTitulo());
        }
    }
    public void imprimirClientes(){
        for(Cliente cliente : clientes){
            System.out.println(cliente.getNombreUsuario());
        }
    }
    public Cliente getCliente(String nombre){
        for(Cliente cliente : clientes){
            if(cliente.getNombreUsuario().equals(nombre)){
                return cliente;
            }
        }
        return null;
    }
    public void cobrarMonto(float monto){
        billetera.cobrarMonto(monto);
    }

}

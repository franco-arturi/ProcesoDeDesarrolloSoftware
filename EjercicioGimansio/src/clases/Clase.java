package clases;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Clase {
    private Entrenador entrenador;
    private Date fecha;
    private String areaEspecializacion;
    private List<Cliente> clientes = new ArrayList<>();
    private List<Cliente> clientesEspera = new ArrayList<>();
    private Agenda agenda;
    private float precio;

    public Clase(Date fecha, String areaEspecializacion, Entrenador entrenador, Agenda agenda, float precio) {
        this.agenda = agenda;
        this.entrenador = entrenador;
        this.fecha = fecha;
        this.areaEspecializacion = areaEspecializacion;
        this.precio = precio;
    }


    public void agregarSolicitud(Cliente cliente){
        clientesEspera.add(cliente);
    }

    public void agregarClientesEnEspera(Cliente cliente){
        for(Cliente clienteEspera : clientesEspera){
            Scanner sc = new Scanner(System.in);
            System.out.println(clienteEspera.getNombreUsuario());
            System.out.println("Agregar Cliente(1) o cancelar(0)");
            int opcion = sc.nextInt();
            if(opcion == 0){
                clientes.add(clienteEspera);
            }
            else if(opcion == 1){
                clienteEspera.addClaseReprogramada(this);
            }

        }
    }

    public Date getFecha() {
        return fecha;
    }
    public String getAreaEspecializacion() {
        return areaEspecializacion;
    }
    public Agenda getAgenda() {
        return agenda;
    }
    public float getPrecio() {
        return precio;
    }
    public Entrenador getEntrenador() {
        return entrenador;
    }
}

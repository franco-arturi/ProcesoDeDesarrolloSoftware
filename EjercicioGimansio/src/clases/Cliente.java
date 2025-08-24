package clases;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {
    private String nombre;
    private String email;
    private String medioPago;
    private List<RutinaEjercicio> rutina = new ArrayList();
    private List<Clase> clasesAReprogramar = new ArrayList<Clase>();


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setMedioPago(String medioPago) {
        this.medioPago = medioPago;
    }

    public void addRutina(RutinaEjercicio rutina) {
        this.rutina.add(rutina);
    }

    public void addClaseReprogramada(Clase clase) {
        this.clasesAReprogramar.add(clase);
    }
    public void reprogramarClases() {
        for (Clase clase : clasesAReprogramar) {
            Agenda agendaAux = clase.getAgenda();
            agendaAux.reprogramarCliente(clase, this);
        }
    }


}

package clases;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SistemaClases {
    private static List<Agenda> agendas = new ArrayList<>();

    public static Clase buscarClase(Date fecha, String area){
        for (Agenda agenda : agendas) {
            for (Clase clase: agenda.getClases()){
                if (clase.getFecha()==fecha && clase.getAreaEspecializacion().equalsIgnoreCase(area)){
                    return clase;
                }
            }
        }
        return null;
    }

    public static List<Clase> buscarClases(Date fecha, String area){
        List<Clase> clases = new ArrayList<>();
        int contador = 0;
        for (Agenda agenda : agendas) {
            for (Clase clase: agenda.getClases()){
                if (clase.getFecha().after(fecha) && clase.getAreaEspecializacion().equalsIgnoreCase(area)){
                    clases.add(clase);
                    contador++;
                    if (contador == 3){
                        return clases;
                    }
                }
            }
        }
        return null;
    }

    public static void crearAgenda(Entrenador entrenador) throws ParseException {
        Agenda agendaAux = new Agenda();
        agendaAux.agregarClase(entrenador);
        agendas.add(agendaAux);
    }

}

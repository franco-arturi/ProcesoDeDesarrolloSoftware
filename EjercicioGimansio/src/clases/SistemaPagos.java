package clases;

import java.util.Date;
import java.util.List;

public class SistemaPagos {
    private Billetera cuentaGimnasio = new Billetera();


    public float cobrarComision(float monto, double porcentaje){
        cuentaGimnasio.cobrarMonto((float) (monto*porcentaje));
        return (float) (monto - (monto+porcentaje));
    }


    //Comprar sesion
    public boolean comprarSesion(Date fecha, String area, Cliente cliente){

        Clase clase = SistemaClases.buscarClase(fecha, area);

        if (clase != null){
            gestionCompra(clase, cliente);
            return true;
        }
        return false;

    }

    public void gestionCompra(Clase clase, Cliente cliente){
        float monto = clase.getPrecio();
        monto = cobrarComision(monto,0.15);
        clase.getEntrenador().cobrarMonto(monto); //Posible metodo a corregir
        clase.agregarClientesEnEspera(cliente);
    }

    public void comprarPaquete(String area, Cliente cliente){
        Date fecha = new Date();
        List<Clase> clasesPaquete = SistemaClases.buscarClases(fecha, area);
        if (clasesPaquete != null){
            for (Clase clase : clasesPaquete){
                gestionCompra(clase, cliente);
            }
        }
        else{
            System.out.println("No existe paquete para esas clases.");
        }
    }

}

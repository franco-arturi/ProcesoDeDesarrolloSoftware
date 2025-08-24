package clases;

public class Billetera {
    private float balance = 0;

    public float getBalance() {
        return balance;
    }
    public void cobrarMonto(float monto){
        balance = balance + monto;
    }

    public void recargaPorTarjeta(float monto){
        balance = balance - monto;
    }

    public void transferenciaBancaria(float monto){
        balance = balance - monto;
    }
}

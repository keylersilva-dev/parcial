package cuenta;

public class Cuenta {

    private double saldo = 435000;

    public void depositar(double monto){
        saldo += monto;
    }

    public void retirar(double monto){
        saldo -= monto;
    }

    public double consultarSaldo(){
        return saldo;
    }
}

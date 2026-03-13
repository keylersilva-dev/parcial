package cuenta;

public class Cuenta {

    public double saldo;

    public Cuenta(){
        this.saldo = saldo;
    }

    public void retirar(double monto){
        saldo -= monto;
    }

    public double consultarSaldo(){
        return saldo;
    }
}

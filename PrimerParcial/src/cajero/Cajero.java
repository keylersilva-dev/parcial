package cajero;

import cuenta.Cuenta;


public class Cajero {

    private int retirosHoy = 0;

    public boolean validarRetiro(double monto, Cuenta cuenta){

        if(monto < 20000){
            System.out.println("puedes sacar minimo 20000");
            return false;
        }

        if(monto > 400000){
            System.out.println("puedes sacar Maximo 400000");
            return false;
        }

        if(retirosHoy >= 3){
            System.out.println("Maximo 3 retiros");
            return false;
        }

        if(monto > cuenta.consultarSaldo()){
            System.out.println("Saldo insuficiente");
            return false;
        }

        retirosHoy++;
        return true;
    }
}
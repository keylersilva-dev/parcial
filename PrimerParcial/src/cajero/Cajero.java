package cajero;

import cuenta.Cuenta;


public class Cajero {

    private int retirosHoy;

    public boolean validarRetiro(double monto){

        if(monto < 20000 || monto > 400000){
            return false;
        }

        if(retirosHoy >= 3){
            return false;
        }

        retirosHoy++;
        return true;
    }

    public void registrarOperacion(){
        System.out.println("Operacion registrada");
    }
}
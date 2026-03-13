package cliente;

import cuenta.Cuenta;

public class Cliente {

    private Cuenta cuenta = new Cuenta();

    public boolean validarClave(String clave){
        return clave.equals("1234");
    }

    public Cuenta getCuenta(){
        return cuenta;
    }
}
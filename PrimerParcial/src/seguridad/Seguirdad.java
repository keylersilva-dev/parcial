package seguridad;

public class Seguirdad {

    private String clave = "1234";

    public boolean validarClave(String claveIngresada){
        return clave.equals(claveIngresada);
    }
}
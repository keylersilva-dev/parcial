package operacion;

import comprobante.Comprobante;
import cuenta.Cuenta;


public class Operacion {

    private String tipoOperacion;
    private double monto;

    public Operacion(String tipoOperacion,double monto){
        this.tipoOperacion = tipoOperacion;
        this.monto = monto;
    }

    public void ejecutar(Cuenta cuenta){
        if(tipoOperacion.equals("Retiro")){
            cuenta.retirar(monto);
        }
    }

    public Comprobante generarComprobante(String sucursal){
        return new Comprobante(tipoOperacion,monto,sucursal);
    }
}

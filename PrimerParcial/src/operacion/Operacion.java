package operacion;

import comprobante.Comprobante;

import java.time.LocalDateTime;

public class Operacion {

    private String tipoOperacion;
    private double monto;
    private LocalDateTime fechaHoraOperacion;

    public Operacion(String tipoOperacion,double monto){

        this.tipoOperacion = tipoOperacion;
        this.monto = monto;
        this.fechaHoraOperacion = LocalDateTime.now();
    }

    public void generarComprobante(double saldo,String sucursal){

        Comprobante c = new Comprobante(
                tipoOperacion,
                monto,
                fechaHoraOperacion,
                sucursal,
                saldo
        );

        c.imprimir();
    }
}

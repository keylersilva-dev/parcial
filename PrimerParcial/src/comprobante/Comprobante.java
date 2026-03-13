package comprobante;

public class Comprobante {

    private String tipoOperacion;
    private double valor;
    private String sucursal;

    public Comprobante(String tipoOperacion,double valor,String sucursal){
        this.tipoOperacion = tipoOperacion;
        this.valor = valor;
        this.sucursal = sucursal;
    }

    public void imprimir(){
        System.out.println("Operacion: " + tipoOperacion);
        System.out.println("Valor: $" + valor);
        System.out.println("Sucursal: " + sucursal);
    }

    public void mostrarDetalle(){
        imprimir();
    }
}
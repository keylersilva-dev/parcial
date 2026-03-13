package ejecucion;

import cajero.Cajero;
import cliente.Cliente;
import comprobante.Comprobante;
import cuenta.Cuenta;
import operacion.Operacion;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        Cajero cajero = new Cajero();

        if(cliente.validarClave("1234")){

            double saldo = cliente.getCuenta().consultarSaldo();
            System.out.println("Saldo: $" + saldo);

            Operacion op = new Operacion("Retiro",50000);
            op.ejecutar(cliente.getCuenta());

            Comprobante c = op.generarComprobante("Cajero Centro");
            c.imprimir();
        }

    }
}
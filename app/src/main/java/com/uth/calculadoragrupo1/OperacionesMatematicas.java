package com.uth.calculadoragrupo1;

import java.io.Serializable;

public class OperacionesMatematicas implements Serializable {
    private double numero1;
    private double numero2;
    private String operacion;
    private double resultado;

    public OperacionesMatematicas(double numero1, double numero2, String operacion) {
        this.numero1 = numero1;
        this.numero2 = numero2;
        this.operacion = operacion;
        calcular();
    }

    private void calcular() {
        switch (operacion) {
            case "Suma":
                resultado = numero1 + numero2;
                break;
            case "Resta":
                resultado = numero1 - numero2;
                break;
            case "Multiplicación":
                resultado = numero1 * numero2;
                break;
            case "División":
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                } else {
                    resultado = Double.NaN;
                }
                break;
        }
    }

    public double getResultado() {
        return resultado;
    }

    public String getOperacion() {
        return operacion;
    }

    public double getNumero1() {
        return numero1;
    }

    public double getNumero2() {
        return numero2;
    }
}

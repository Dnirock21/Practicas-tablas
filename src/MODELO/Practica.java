/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author Pc
 */
public class Practica {
    private int numTabla;
    private int numAleatorio;
    private int result;

    public Practica(int numTabla, int numAleatorio, int result) {
        this.numTabla = numTabla;
        this.numAleatorio = numAleatorio;
        this.result = result;
    }

    public int getNumTabla() {
        return numTabla;
    }

    public void setNumTabla(int numTabla) {
        this.numTabla = numTabla;
    }

    public int getNumAleatorio() {
        return numAleatorio;
    }

    public void setNumAleatorio(int numAleatorio) {
        this.numAleatorio = numAleatorio;
    }

    public int getResult() {
        return result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "Practica{" + "Tabla del: " + numTabla + ", x " + numAleatorio + "=" + result + "\n}";
    }
    
    
}

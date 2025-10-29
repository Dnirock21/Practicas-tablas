package CONTROL;

import MODELO.Practica;

public class PracticaDAO {
    
    public int generarMulti(){
        int numAleatorio = (int)(Math.random()*12)+1;
        return numAleatorio;
    }
    
    public int calcularMulti(int numTabla, int numAleatorio){
        int result = numTabla * numAleatorio;
        
        return result;
    }
}

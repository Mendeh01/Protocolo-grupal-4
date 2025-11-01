package Ej1;

public class CalculadoraDescuentoX {
    public double total(double precio, String tipo){
        if("PORC".equals(tipo)) return precio * 0.90;
        else if("FIJO".equals(tipo)) return precio - 10000;
        return precio;
    }
}


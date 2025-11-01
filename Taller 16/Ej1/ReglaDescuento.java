package Ej1;

interface ReglaDescuento { double aplicar(double precio); }

class DescPorcentaje implements ReglaDescuento {
    private final double pct; public DescPorcentaje(double pct){ this.pct = pct; }
    public double aplicar(double p){ return p * (1 - pct); }
}
class DescFijo implements ReglaDescuento {
    private final double fijo; public DescFijo(double fijo){ this.fijo = fijo; }
    public double aplicar(double p){ return Math.max(0, p - fijo); }
}

class CalculadoraDescuento {
    public double total(double precio, ReglaDescuento regla){ return regla.aplicar(precio); }
}


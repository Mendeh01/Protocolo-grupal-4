package Ej2;

class CuentaBancariaX {
    protected double saldo;
    public void retirar(double m){ saldo -= m; }
}
class CuentaAhorrosX extends CuentaBancariaX {
    @Override public void retirar(double m){ throw new UnsupportedOperationException("No se puede retirar"); }
}


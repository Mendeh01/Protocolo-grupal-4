package Ej2;
abstract class CuentaBancaria {
    protected double saldo;
    public void depositar(double m){ saldo += m; }
    public abstract boolean retirar(double m); // contrato claro
}

 class CuentaAhorros extends CuentaBancaria {
    private final double limite; public CuentaAhorros(double limite){ this.limite = limite; }
    @Override public boolean retirar(double m){
        if(m<=0 || m>limite || m>saldo) return false;
        saldo -= m; return true;
    }
}


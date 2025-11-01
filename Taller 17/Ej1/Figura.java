package Ej1;

abstract  class Figura { public abstract double area(); }

class Circulo extends Figura {
    private final double r; public Circulo(double r){ this.r = r; }
    public double area(){ return Math.PI * r * r; }
}

class Rectangulo extends Figura {
    private final double a,b; public Rectangulo(double a,double b){ this.a=a; this.b=b; }
    public double area(){ return a*b; }
}


package Ej3;

class Transporte {
    public void mover(){ System.out.println("Moviendo"); }
}
class Bicicleta extends Transporte {
    @Override public void mover(){ System.out.println("Pedaleando"); }
}
class Coche extends Transporte {
    @Override public void mover(){ System.out.println("Conduciendo"); }
}


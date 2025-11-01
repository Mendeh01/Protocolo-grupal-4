package Ej3;

class TransporteX {
    public void mover(){ System.out.println("Moviendo"); }
}
class CocheElectricoX extends TransporteX {
    @Override public void mover(){ throw new IllegalStateException("Sin batería"); }
}


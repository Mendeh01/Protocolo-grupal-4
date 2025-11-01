package Ej2;

interface Exportador { void exportar(String nombre, byte[] data); }

class ExportPdf implements Exportador {
    public void exportar(String n, byte[] d){ System.out.println("PDF: " + n); }
}
class ExportWord implements Exportador {
    public void exportar(String n, byte[] d){ System.out.println("Word: " + n); }
}
class ExportExcel implements Exportador {
    public void exportar(String n, byte[] d){ System.out.println("Excel: " + n); }
}

class GestorDocumento {
    private final Exportador exportador;
    public GestorDocumento(Exportador exportador){ this.exportador = exportador; }
    public void exportar(String n, byte[] d){ exportador.exportar(n,d); }
}


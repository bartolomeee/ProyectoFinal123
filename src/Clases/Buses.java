
package Clases;

public class Buses extends Pasajes{
    private int nroBus;
    private int asiento;
    private Pasajes Datos;

    public Buses(int nroBus, int asiento, Pasajes Datos) {
        this.nroBus = nroBus;
        this.asiento = asiento;
        this.Datos = Datos;
    }

    public Buses(int nroBus, int asiento, Pasajes Datos, String Tipo, double Total, int cantBoletos) {
        super(Tipo, Total, cantBoletos);
        this.nroBus = nroBus;
        this.asiento = asiento;
        this.Datos = Datos;
    }

      

    public Pasajes getDatos() {
        return Datos;
    }

    public void setDatos(Pasajes Datos) {
        this.Datos = Datos;
    }

    public int getNroBus() {
        return nroBus;
    }

    public void setNroBus(int nroBus) {
        this.nroBus = nroBus;
    }

    public int getAsiento() {
        return asiento;
    }

    public void setAsiento(int asiento) {
        this.asiento = asiento;
    }
    
}

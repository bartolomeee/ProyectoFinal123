
package Clases;

/**
 *
 * @author Edgard
 */
public class Descuento extends Pasajes {
    
    private double Cantidad_des;

    public Descuento() {
    }

    public Descuento(double Cantidad_des) {
        this.Cantidad_des = Cantidad_des;
    }

    public Descuento(double Cantidad_des, String Tipo, double Total, int cantBoletos) {
        super(Tipo, Total, cantBoletos);
        this.Cantidad_des = Cantidad_des;
    }
    
    

    public double getCantidad_des() {
        return Cantidad_des;
    }

    public void setCantidad_des(double Cantidad_des) {
        this.Cantidad_des = Cantidad_des;
    }

    
   
    
}

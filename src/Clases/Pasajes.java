
package Clases;

/**
 *
 * @author Patrick
 */
public class Pasajes {
    private String Tipo;
    private double Total;
    private int cantBoletos;
    
    public Pasajes(){
        
    }

    public Pasajes(String Tipo, double Total, int cantBoletos) {
        this.Tipo = Tipo;
        this.Total = Total;
        this.cantBoletos = cantBoletos;
    }

   
    
    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public double getTotal() {
        return Total;
    }

    public void setTotal(double Total) {
        this.Total = Total;
    }

    public int getCantBoletos() {
        return cantBoletos;
    }

    public void setCantBoletos(int cantBoletos) {
        this.cantBoletos = cantBoletos;
    }
    
    
}

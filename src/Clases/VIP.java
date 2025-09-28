
package Clases;


public class VIP {
    private String comida;
    private double precioC;
    private String bebida;
    private double precioB;
    private String maletas;
    private double precioM;
    private String TAsiento;
    private double precioTAsiento;
    private double total;
    
    
    public void calcularPrecioComida(){
        switch(comida){
            case "Arroz Chaufa" -> precioC=10.00;
               
            case "Huancaina" -> precioC=15.00;
            case "Tallarines" -> precioC=12.00;
                
        }
    }
    
        public void calcularPrecioBebida(){
        switch(bebida){
            case "Gaseosa(Coca cola)" -> precioB=3.00;
            case "Gaseosa(Inka Kola)" -> precioB=3.00;
            case "Red bull" -> precioB=12.00;
            case "Copa de vino Tinto" -> precioB=15.00;
            
        }
    }
    
    public void calcularPrecioMaletas(){
        switch(maletas){
            case "personal" -> precioM=0.00;
            case "equipaje de mano" -> precioM=10.00;
            case "equipaje bodega" -> precioM=20.00;
            
        }
    }
    
     public void calcularPrecioTAsiento(){
        switch(TAsiento){
            case "asiento cama" -> precioTAsiento=30.00;
            case "160 grados" -> precioTAsiento=20.00;
            case "140 grados" -> precioTAsiento=10.00;    
        }
    }
     
     public void calcularTotal(){
         total=precioC+precioB+precioM+precioTAsiento;
     }
     
    public String getComida() {
        return comida;
    }

    public void setComida(String comida) {
        this.comida = comida;
    }

    public double getPrecioC() {
        return precioC;
    }

    public void setPrecioC(double precioC) {
        this.precioC = precioC;
    }

    public String getBebida() {
        return bebida;
    }

    public void setBebida(String bebida) {
        this.bebida = bebida;
    }

    public double getPrecioB() {
        return precioB;
    }

    public void setPrecioB(double precioB) {
        this.precioB = precioB;
    }

    public String getMaletas() {
        return maletas;
    }

    public void setMaletas(String maletas) {
        this.maletas = maletas;
    }

    public double getPrecioM() {
        return precioM;
    }

    public void setPrecioM(double precioM) {
        this.precioM = precioM;
    }

    public String getTAsiento() {
        return TAsiento;
    }

    public void setTAsiento(String TAsiento) {
        this.TAsiento = TAsiento;
    }

    public double getPrecioTAsiento() {
        return precioTAsiento;
    }

    public void setPrecioTAsiento(double precioTAsiento) {
        this.precioTAsiento = precioTAsiento;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}



package Clases;

/**
 *
 * @author Patrick
 */
public class Cliente extends Persona {
    private String Ruta;
    Persona Pasajero;

    public Cliente() {
    }

    public Cliente(String Ruta, Persona Pasajero, String nombres, String apellidos, int edad, String dni) {
        super(nombres, edad, dni);
        this.Ruta = Ruta;
        this.Pasajero = Pasajero;
    }

    public Cliente(String Ruta) {
        this.Ruta = Ruta;
    }

    
    public String getRuta() {
        return Ruta;
    }

    public void setRuta(String Ruta) {
        this.Ruta = Ruta;
    }
    
}

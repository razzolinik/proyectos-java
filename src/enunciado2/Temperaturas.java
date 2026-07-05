
package enunciado2;
import enunciado1.EntradaSalida;

public class Temperaturas {
    private int latitud;
    private double temperatura;

    public Temperaturas() {
        this.latitud = latitud;
        this.temperatura = temperatura;
    }

    public void cargarDatos(){
        cargarLatitud();
        cargarTemperatura();
    }

    public void cargarLatitud(){
        boolean esValido = false;
        do{
            System.out.println("Ingrese latitud: ");
            latitud = EntradaSalida.leerEntero();
            if(latitud >= -90 && latitud <=90){
                esValido = true;
            }
        }while(!esValido);
    }
    
    public void cargarTemperatura(){
        boolean esValido = false;
        do{
            System.out.println("Ingrese temperatura: ");
            temperatura = EntradaSalida.leerEntero();
            if(temperatura >= -100 && temperatura <=100){
                esValido = true;
            }
        }while(!esValido);
    }
    
    //getters y setters

    public int getLatitud() {
        return latitud;
    }

    public void setLatitud(int latitud) {
        this.latitud = latitud;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
   
}


package enunciado1;

import java.util.ArrayList;
import java.util.Iterator;

public class PinturasApp {
    private ArrayList<Pintura> almacenamiento;

    public PinturasApp() {
        almacenamiento = new ArrayList<>();
    }
    
    public void menu(){
        int op;
        do{
            mostrarOpciones();
            op = EntradaSalida.leerEntero();
            switch(op){
                case 1:
                    cargarDatosPintura();
                    break;
                case 2:
                    mostrarDatos();
                    break;
                case 3:
                    incrementar();
                    break;
                case 4:
                    eliminar();
                    break;
                case 0:
                    System.out.println("saliendo. . .");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
                    break;
            }
        }while(op!=0);
        System.out.println("");
    }
    
    public void mostrarOpciones(){
        System.out.println("1. Cargar datos de pintura");
        System.out.println("2. Mostrar datos de la pintura");
        System.out.println("3. Incrementar precios ");
        System.out.println("4. Eliminar pintura segund codigo");
        System.out.println("0. Salir");
    }
    
    public void cargarDatosPintura(){
        for(int i=1;i<=3;i++){
        Pintura p = new Pintura();
        p.cargarDatos();
        almacenamiento.add(p);
            System.out.println("Pintura "+ i + " cargada");
        }
    }
    
   public void mostrarDatos(){
       Pintura p1 = new Pintura();
       double montoTInvertido = 0;
       System.out.println("........................................................................................");
            System.out.println("LISTADO DE PINTURAS");
            System.out.println("CODIGO\tMARCA\tCOLOR\tLITROS\tPRECIO\tMONTOINVERTIDO");
            System.out.println("........................................................................................");
        for(Pintura p : almacenamiento){
           System.out.println(p);
           montoTInvertido +=p.getMontoInvertido();
           p.setMontoTI(montoTInvertido);
       }
       System.out.println("........................................................................................");
       System.out.println("Total de monto invertido: "+ montoTInvertido);
       
   }
   
   public void incrementar(){
       double incremento;
       double acum=0;
       for(Pintura p : almacenamiento){
           incremento = p.getPrecio()+(p.getPrecio()*0.15);
           p.setPrecio(incremento);
           p.setMontoInvertido(p.getPrecio()*p.getLitros());
           acum += p.getMontoInvertido();
       }
       Pintura p2 = new Pintura();
       p2.setMontoTI(acum);
       mostrarDatos();
   }
   
   public void eliminar(){
      Pintura p1 = new Pintura();
      int codp;
      boolean esValido = false;
        do {
            System.out.print("Ingrese codigo: ");
            codp = EntradaSalida.leerEntero();
            esValido = codp >= 1000 && codp <= 9999 ;
        } while (!esValido);
        
      Iterator <Pintura> iter = almacenamiento.iterator();
      while(iter.hasNext()){
          Pintura p = iter.next();
          if(p.getCodPintura() == codp){
              iter.remove();
          }
      }
   }
}
    
    

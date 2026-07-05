package enunciado2;

import enunciado1.EntradaSalida;
import java.util.ArrayList;

public class AppTemperaturas {

    ArrayList<Temperaturas> temp;

    public AppTemperaturas() {
        temp = new ArrayList<>();
    }

    public void menu() {
        int op;
        do {
            mostrarOpciones();
            op = EntradaSalida.leerEntero();
            switch (op) {
                case 1:
                    cargarLatitudes();
                    break;
                case 2:
                    buscarLatitud();
                    break;
                case 3:
                    calcularPromedioHemisferios();
                    break;
                case 0:
                    System.out.println("Saliendo . . .");
                    break;
                default:
                    System.out.println("Error, opcion invalida");
            }
        } while (op != 0);
    }

    public void mostrarOpciones() {
        System.out.println("1. Cargar latitudes");
        System.out.println("2. Temperatura promedio segun latitud");
        System.out.println("3. Temperatura promedio segun hemisferios norte y sur");
        System.out.println("0. Salir");
    }

    public void cargarLatitudes() {
        do {
            Temperaturas t = new Temperaturas();
            t.cargarDatos();
            temp.add(t);
        } while (EntradaSalida.confirmar());
    }

    public void buscarLatitud() {
        System.out.println("Ingrese una latitud: ");
        int lat = EntradaSalida.leerEntero();
        int cant = 0;
        double acum = 0;
        for (Temperaturas t : temp) {
            if (t.getLatitud() == lat) {
                acum = t.getTemperatura() + acum;
                cant++;
            }
        }
        System.out.println("La temperatura promedio es: " + acum / cant);
    }

    public void calcularPromedioHemisferios() {
        double promtotal = 0;
        double acumNorte = 0;
        double acumSur = 0;
        int cantNorte = 0;
        int cantSur = 0;
        double promNorte = 0;
        double promSur = 0;
        for (Temperaturas t : temp) {
            if (t.getLatitud() > 0 && t.getLatitud() <= 90) { //sur
                cantSur++;
                acumSur = acumSur + t.getTemperatura(); //acum para sacar prom de temp
            }
            if (t.getLatitud() < 0 && t.getLatitud() >= -90) { //norte
                cantNorte++;
                acumNorte = acumNorte + t.getTemperatura();  //acum para sacar prom de temp
            }
        }
        if (cantSur > 0) {
            promSur = acumSur / cantSur;
            System.out.println("Promedio de hemisferio sur " + promSur);
        }else{
            System.out.println("No se registraron ");
        }
        if (cantNorte > 0) {
            promNorte = acumNorte / cantNorte;
            System.out.println("Promedio de hemisferio norte " + promNorte);
        } else {
            System.out.println("No se registraron");
        }
        if (cantSur > 0 && cantNorte > 0) {
            promtotal = (promSur + promNorte) / 2;
            System.out.println("Promedio de hemisferios " + promtotal);
        }
    }
}

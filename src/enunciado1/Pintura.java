
package enunciado1;

public class Pintura {
    private int codPintura;
    private String marca;
    private String color;
    private double litros;
    private double precio;
    private double montoInvertido;
    private double montoTI;

    public Pintura() {
        this.codPintura = codPintura;
        this.marca = marca;
        this.color = color;
        this.litros = litros;
        this.precio = precio;
        this.montoInvertido = montoInvertido;
    }

    @Override
    public String toString() {
        return codPintura + "\t" + marca + "\t" + color + "\t" + litros + "\t" + precio + "\t"+ montoInvertido;
    }

    public void cargarDatos(){
        cargarCodPintura();
        cargarMarca();
        cargarColor();
        cargarLitros();
        cargarPrecio();
        this.montoInvertido = litros * precio;
    }
    
    public void cargarCodPintura() {
        boolean esValido = false;
        do {
            System.out.print("Ingrese codigo: ");
            codPintura = EntradaSalida.leerEntero();
            esValido = codPintura >= 1000 && codPintura <= 9999 ;
        } while (!esValido);
    }
    
    public void cargarMarca() {
        boolean esValido = false;
        do {
            System.out.print("Ingrese marca: ");
            marca = EntradaSalida.leerString();
            esValido = marca.length() > 0 && !" ".equals(marca);
        } while (!esValido);
    }
    
    public void cargarColor() {
        boolean esValido = false;
        int colorOp;
        do {
            System.out.println("Ingrese color: ");
            System.out.println("1. Rojo");
            System.out.println("2. Verde");
            System.out.println("3. Azul");
            System.out.println("4. Amarillo");
            colorOp = EntradaSalida.leerEntero();
            esValido = (colorOp >= 1 && colorOp <= 4);
        } while (!esValido);
        switch(colorOp){
                case 1:
                    this.color = "Rojo";
                    break;
                case 2:
                    this.color = "Verde";
                    break;
                case 3:
                    this.color = "Azul";
                    break;
                case 4:
                    this.color = "Amarillo";
                    break;
            }
    }
    
    public void cargarLitros() {
        boolean esValido = false;
        do {
            System.out.print("Cantidad de Litros: ");
            litros = EntradaSalida.leerDoble();
            esValido = litros >= 5;
        } while (!esValido);
    }
    
    public void cargarPrecio() {
        boolean esValido = false;
        do {
            System.out.print("Ingrese Precio: ");
            precio = EntradaSalida.leerDoble();
            esValido = precio > 0;
        } while (!esValido);
    }

    public double getMontoTI() {
        return montoTI;
    }

    public void setMontoTI(double montoTI) {
        this.montoTI = montoTI;
    }
    
    
    
    public double getMontoInvertido() {
        return montoInvertido;
    }

    public void setMontoInvertido(double montoInvertido) {
        this.montoInvertido = montoInvertido;
    }

    public int getCodPintura() {
        return codPintura;
    }

    public void setCodPintura(int codPintura) {
        this.codPintura = codPintura;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getLitros() {
        return litros;
    }

    public void setLitros(double Litros) {
        this.litros = Litros;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    
}

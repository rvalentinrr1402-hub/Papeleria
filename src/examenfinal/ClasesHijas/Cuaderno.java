package examenfinal.ClasesHijas;

import examenfinal.Descontable;
import examenfinal.Producto;

public class Cuaderno extends Producto implements Descontable{
    //valor propio de la clase cuaderno para limitar el descuento y evitar perdidas
    //en este caso de un 50%
    final private double maxDescuento = 50;
    //caracteristicas aparte de las de la clase principal
    private int numHojas;
    private String tipoHoja;

    //constructor
    public Cuaderno(String nombre, double precio, int stock, String idProducto, int numHojas, String tipoHoja) {
        if (numHojas <= 0) {
            throw new IllegalArgumentException("La libreta deve tener mas hojas");
        }else if (tipoHoja.isBlank() || tipoHoja.isEmpty()) {
            throw new IllegalArgumentException("La libreta deve tener un tipo de hoja valido");
        }
        super(nombre, precio, stock, idProducto);
        this.numHojas = numHojas;
        this.tipoHoja = tipoHoja;
    }

    //sobre escritura del metodo de detalles
    @Override public String detallesEpecificos(){
        return numHojas + " hijas, tipo: " + tipoHoja;
    }

    //sobre escritura del metodo de descuentos
    @Override
    public double calcularDescuento(double porcentaje){
        //darle un porcentaje le da una forma mas dinamica
        
        if (porcentaje > maxDescuento) {
            //en caso de que el decuento que se le quiera dar sea superior al limite
            throw new IllegalArgumentException("El porcentaje de descuent no puede ser mayor al " + maxDescuento + "%");
        }
        return getPrecio() - (getPrecio() * (porcentaje / 100));
    }
    
}

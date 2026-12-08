package examenfinal.ClasesHijas;

import examenfinal.Descontable;
import examenfinal.Producto;

public class Regla extends Producto implements Descontable{
    final private int maxDescuento = 20;
    private String material;

    public Regla(String nombre, double precio, int stock, String idProducto, String material) {
        super(nombre, precio, stock, idProducto);
        if(material.isBlank() || material.isBlank()){
            throw new IllegalArgumentException("La regla deve ser de algun material");
        }
        this.material = material;
    }
    
    public String getMaterial() {return material;}
    
    //sobre escritura del metodo de detalles
    @Override public String detallesEpecificos(){
        return getNombre() + " de " + material;
    }

    //sobre escritura del metodo de descuentos
    @Override
    public double calcularDescuento(double porcentaje){
        
        if (porcentaje > maxDescuento) {
            //en caso de que el decuento que se le quiera dar sea superior al limite
            throw new IllegalArgumentException("El porcentaje de descuent no puede ser mayor al " + maxDescuento + "%");
        }
        return getPrecio() - (getPrecio() * (porcentaje / 100));
    }



}

package examenfinal.ClasesHijas;

import examenfinal.Descontable;
import examenfinal.Producto;

public class Regla extends Producto implements Descontable{
    final private int maxDescuento = 20;
    private String material;
    private String tipo;

    public Regla(String nombre, double precio, int stock, String idProducto, String material, String tipo) {
        super(nombre, precio, stock, idProducto);
        if(material.isBlank() || material.isBlank()){
            throw new IllegalArgumentException("La regla deve ser de algun material");
        }
        if(tipo.isBlank() || tipo.isBlank()){
            throw new IllegalArgumentException("La regla deve tener un tipo valido");
        }
        
        this.material = material;
        this.tipo = tipo;
    }
    
    public int getMaxDescuento() {return maxDescuento;}
    public String getMaterial() {return material;}
    public String getTipo() {return tipo;}
    
    //sobre escritura del metodo de detalles
    @Override public String detallesEpecificos(){
        return tipo + " de " + material;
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

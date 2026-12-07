package examenfinal.ClasesHijas;

import examenfinal.Producto;

public class Lapicero extends Producto{
    //clase de la picero sin la implementacion de Descontable
    private String colorTinta;

    public Lapicero(String nombre, double precio, int stock, String idProducto, String colorTinta) {
        super(nombre, precio, stock, idProducto);
        this.colorTinta = colorTinta;
    }

    //sobre escritura del metodo de detalles
    @Override public String detallesEpecificos(){
        return "Color de tinta: " + colorTinta;
    }
    
}

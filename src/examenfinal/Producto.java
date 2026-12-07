package examenfinal;

public abstract class Producto {
    //atributos de los producots (nombre,precio,cantidad,identificador)
    private String nombre;
    private double precio;
    private int stock;
    private String idProducto;
    //construcotor
    public Producto(String nombre, double precio, int stock, String idProducto){
        //verificaciones de datos vacios o en blanco
        if (nombre.isEmpty() || nombre.isBlank()) {
            throw new IllegalArgumentException("El producto deve tener un nombre");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("El producto no puede tener un precio menor o igual a 0");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        if (idProducto.isEmpty() || idProducto.isBlank()) {
            throw new IllegalArgumentException("Deve existir alguna forma de reconocer el producto");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.idProducto = idProducto;
    }
    
    //para obtener informacion del producto
    public abstract String detallesEpecificos();

    //metodo para lanzar la excepcion propia
    public void venta(int cantidad) throws StockInsuficiente {
        if (cantidad > this.stock) {
            throw new StockInsuficiente("No hay suficiente stock de " + nombre + ". Disponible: " + stock);
        }
        //en caso de aver sificiente stock
        this.stock -= cantidad;
    }

    //geters para la obtencion de datos
    public String getNombre(){return nombre;}
    public double getPrecio(){return precio;}
    public int getStock(){return stock;}
    public String getIdProducto(){return idProducto;}

    //metele mas diseño
    @Override public String toString(){
        return "[" + idProducto + "] " + nombre + " - $" + precio + " (Stock: " + stock + ") | " + detallesEpecificos();
    }

}

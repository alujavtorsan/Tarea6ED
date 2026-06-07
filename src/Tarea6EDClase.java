public class Tarea6EDClase {
    public void aplicarDescuento(double precioProducto, int numProductos){     double total;
    if(numProductos>3)
        precioProducto-=5;
            if (numProductos!=0){
            total = precioProducto*DESCUENTO;
            mostrarResultado(total);
        }else {
            total = precioProducto*0.95;
            mostrarResultado(total);
        }   

    }
    private static final double DESCUENTO = 0.8;

    private void mostrarResultado(double total) {
        System.out.println("El total a pagar es:"+total);
        System.out.println("Enviado");
    }
}
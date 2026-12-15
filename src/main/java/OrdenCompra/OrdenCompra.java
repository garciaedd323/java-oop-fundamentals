package OrdenCompra;

import java.util.Date;

public class OrdenCompra {

    private Integer identificador;
    private static int totalOrdenes;
    private String descripcion;
    private Date fecha;
    private Cliente cliente;
    private Producto[] productos = new Producto[4];
    private int numeroProducto;



    public OrdenCompra(String descripcion) {
        this.descripcion = descripcion;
        totalOrdenes++;
        identificador = totalOrdenes;
    }

    public Integer getIdentificador() {
        return identificador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Producto[] getProductos() {
        return productos;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public void addProducto(Producto producto) {
        if(numeroProducto <  productos.length){
            productos[numeroProducto] = producto;
            numeroProducto++;
        }else {
            System.out.println("Solo se admiten cuatro productos");
        }

    }

    public int total (){
         int acumuladorPrecio = 0;
        for ( Producto producto : productos){
            if(producto != null){
                acumuladorPrecio = acumuladorPrecio + producto.getPrecio();
            }

        }
        return acumuladorPrecio;
    }
}

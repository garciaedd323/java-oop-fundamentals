package OrdenCompra;

import java.util.Date;

public class EjemploOrdenes {

    public static void main(String[] args) {


        Cliente usuario = new Cliente("Edward", "Garcia");

        OrdenCompra mueble = new OrdenCompra("se ingresa la orden de compra de bien mueble");

        mueble.setCliente(usuario);

        mueble.setFecha(new Date());

        Producto producto = new Producto("concorde", "fabella", 2500);
        Producto productoDos = new Producto("riviera", "net", 3200);
        Producto productoTres = new Producto("hogar", "sala", 1300);
        Producto productoCuatro = new Producto("concorde", "rio", 800);

        mueble.addProducto(producto);
        mueble.addProducto(productoDos);
        mueble.addProducto(productoTres);
        mueble.addProducto(productoCuatro);

        impresion(mueble);



    }

    public static void impresion(OrdenCompra orden){
        System.out.println("Identificador:" + orden.getIdentificador());
        System.out.println("Descripción:" + orden.getDescripcion());
        System.out.println("Fecha:" + orden.getFecha());
        System.out.println("Cliente: " + orden.getCliente().getNombre() + " " + orden.getCliente().getApellido());

        for( Producto tipoProducto : orden.getProductos()){

            System.out.println("Fabricante: " + tipoProducto.getFabricante());
            System.out.println("Nombre: " + tipoProducto.getNombre());
            System.out.println("Precio $: " + tipoProducto.getPrecio());


        }

        System.out.println("Precio total de los productos: $" + orden.total());


    }
}

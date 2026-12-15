package com.tienda.modelo;

public class Producto {

    private final String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        setPrecio(precio);
        setStock(stock);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setPrecio(double precio){
        if(precio <= 0){
            System.out.println("No se puede colocar un precio negativo o '0' a un producto");
        }else {
            this.precio = precio;
        }

    }

    public void setStock(int stock){
        if(stock < 0){
            System.out.println("No se puede colocar un numero negativo al inventario del producto");
        }else {
            this.stock = stock;
        }
    }


    public void mostrarInfo(){
        System.out.println("nombre = " + nombre);
        System.out.println("precio = " + precio);
        System.out.println("stock = " + stock);

    }

    public double calcularInventario(){
        return precio * stock;
    }

    public boolean vender(int productoVendidos) {
        if (productoVendidos <= 0) {
            System.out.println("No se ha vendido ningún producto");
            return false;
        }
        if (productoVendidos > this.stock) {
            System.out.println("Solo hay " + this.stock + " en el inventario, por ende no se puede vender la cantidad solicitada");
            return false;
        }
        this.stock -= productoVendidos;
        return true;
    }

    public void reabastecer(int ingresoAInventario){
        if (ingresoAInventario <= 0){
            System.out.println("No se ha ingresado una cantidad de producto para anexar al inventario");
        }else{
            this.stock += ingresoAInventario;
        }

    }
}

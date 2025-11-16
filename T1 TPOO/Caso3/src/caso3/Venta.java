/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package caso3;

/**
 *
 * @author DEYVI
 */
// Clase que representa una venta (una transacción)
public class Venta {

    private Producto producto;
    private int cantidad;
    private double total;

    // ESTE es el constructor correcto que necesitas
    public Venta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = producto.getPrecio() * cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Venta de " + cantidad + " x " + producto.getNombre() +
               " => Total: S/ " + total;
    }
}
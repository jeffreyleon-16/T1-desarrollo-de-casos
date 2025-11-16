/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package caso3;
import caso3.StockInsuficienteException;
/**
 *
 * @author DEYVI
 */
// Excepción personalizada para manejar cuando no hay suficiente stock


// Clase que representa un producto de la tienda
public class Producto {

    private final String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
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

    public void disminuirStock(int cantidad) throws StockInsuficienteException {
        if (cantidad > stock) {
            throw new StockInsuficienteException("No hay stock suficiente");
        }
        stock -= cantidad;
    }

    @Override
    public String toString() {
        return nombre + " - S/ " + precio + " - Stock: " + stock;
    }
}



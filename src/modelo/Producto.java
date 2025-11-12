/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author LUIS
 */
public class Producto extends Item{
    private int sku;
    private String categoria;
    private String color;
    private String tamano;
    private String peso;
    private String ubicacionCodAlmacen; // mapeo de ubicacion_cod_almacen

    public Producto() {}

    public Producto(int sku, String nombre, String marca, String categoria,
                    String color, String tamano, String peso, String ubicacionCodAlmacen) {
        super(nombre, marca);
        this.sku = sku;
        this.categoria = categoria;
        this.color = color;
        this.tamano = tamano;
        this.peso = peso;
        this.ubicacionCodAlmacen = ubicacionCodAlmacen;
    }

    // Encapsulamiento: getters y setters
    public int getSku() {
        return sku;
    }

    public void setSku(int sku) {
        this.sku = sku;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getPeso() {
        return peso;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    public String getUbicacionCodAlmacen() {
        return ubicacionCodAlmacen;
    }

    public void setUbicacionCodAlmacen(String ubicacionCodAlmacen) {
        this.ubicacionCodAlmacen = ubicacionCodAlmacen;
    }

    // Implementación del método abstracto de Item (polimorfismo)
    @Override
    public String getIdentificador() {
        return String.valueOf(sku);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "sku=" + sku +
                ", nombre='" + getNombre() + '\'' +
                ", marca='" + getMarca() + '\'' +
                ", categoria='" + categoria + '\'' +
                ", color='" + color + '\'' +
                ", tamano='" + tamano + '\'' +
                ", peso='" + peso + '\'' +
                ", ubicacion='" + ubicacionCodAlmacen + '\'' +
                '}';
    }
}

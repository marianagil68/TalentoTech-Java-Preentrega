package abm;

// Archivo: ProductoImportado.java
public class ProductoImportado extends Producto 
{
    private double impuestoImportacion;

    // Constructor
    public ProductoImportado(String nombre, String marca, double peso, double precio, double impuestoImportacion) 
    {
        super(nombre, marca, peso, precio);
        this.impuestoImportacion = impuestoImportacion;
    }

    // Getter y Setter
    public double getImpuestoImportacion() {
        return impuestoImportacion;
    }

    public void setImpuestoImportacion(double impuestoImportacion) {
        this.impuestoImportacion = impuestoImportacion;
    }

    // Sobrescribir método para mostrar información (Polimorfismo)
    @Override
    public String toString() 
    {
        return "Producto{codigo=" + getCodigo()
            + ", nombre='" + getNombre() + '\''
            + ", marca='" + getMarca() + '\''
            + ", peso=" + getPeso()
            + ", precio= $" + getPrecio()
            + ", impuesto importación= $" + impuestoImportacion            
            + "}";
    }

}
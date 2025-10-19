package abm;
public class Producto
{
    private int codigo;
    private String nombre;
    private String marca;
    private double peso;
    private double precio;

    private static int contador = 1;

    public Producto (String nombre, String marca, double peso, double precio)
    {
        this.codigo = contador++;
        this.nombre = nombre;
        this.marca = marca;
        this.peso = peso;
        this.precio = precio;
    }

    public int getCodigo()
    {
        return codigo;
    }

    public String getNombre()
    {
        return nombre;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public String getMarca()
    {
        return marca;
    }

    public void setMarca(String marca)
    {
        this.marca = marca;
    }
        
    public double getPeso()
    {
        return peso;
    }

    public void setPeso(double peso)
    {
        this.peso = peso;
    }

    public double getPrecio()
    {
        return precio;
    }

    public void setPrecio(double precio)
    {
        this.precio = precio;
    }

    @Override
    public String toString() 
    {
        return "Producto{codigo=" + codigo
            + ", nombre='" + nombre + '\''
            + ", marca='" + marca + '\''
            + ", peso=" + peso
            + ", precio=" + precio
            + "}";
    }
    
}

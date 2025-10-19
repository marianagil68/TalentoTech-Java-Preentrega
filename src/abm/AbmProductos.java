package abm;

import java.util.ArrayList;
import java.util.Scanner;

public class AbmProductos 
{
    private ArrayList<Producto> productos;
    private Scanner scanner;

    public AbmProductos(ArrayList<Producto> productos)
    {
        this(productos, new Scanner(System.in));
    }

    // Constructor que permite inyectar un Scanner (útil para tests o para compartir la misma entrada)
    public AbmProductos(ArrayList<Producto> productos, Scanner scanner)
    {
        this.productos = productos;
        this.scanner = scanner;
    }

    public void crear()
    {
        System.out.println("=== CREAR NUEVO PRODUCTO ===");
    System.out.println("Ingrese nombre: ");
    String nombre = scanner.nextLine();
    System.out.println("Ingrese marca: ");
    String marca = scanner.nextLine();
    System.out.println("Ingrese peso: ");
    double peso = scanner.nextDouble();
    // consumir newline pendiente antes de nextLine() si se usa después
    scanner.nextLine();
    System.out.println("Ingrese precio: ");
    double precio = scanner.nextDouble();
    scanner.nextLine();

        Producto nuevoProducto = new Producto(nombre, marca, peso, precio);
        productos.add(nuevoProducto);

        System.out.println("El producto se creó exitosamente");
        System.out.println("Datos del producto");
        System.out.println(nuevoProducto.toString());
    }

    public void listar() 
    {
        System.out.println("== LISTA DE PRODUCTOS ==");
        if (productos.isEmpty()) {
            System.out.println("(sin productos)");
        } else {
            for (Producto p : productos) {
                System.out.println(p.toString());
            }
        }
    }    

    public void actualizar()
    {
        System.out.println("== ACTUALIZAR PRODUCTO ==");
    System.out.println("Ingrese el código del producto a actualizar: ");
    int codigo = scanner.nextInt();
    scanner.nextLine();
        for (Producto p : productos) 
        {
            if (p.getCodigo() == codigo) 
            {
                System.out.println("Ingrese el nuevo nombre: ");
                String nuevoNombre = scanner.nextLine();
                System.out.println("Ingrese la nueva marca: ");
                String nuevaMarca = scanner.nextLine();
                System.out.println("Ingrese el nuevo peso: ");
                double nuevoPeso = scanner.nextDouble();
                scanner.nextLine();
                System.out.println("Ingrese el nuevo precio: ");
                double nuevoPrecio = scanner.nextDouble();
                scanner.nextLine();
                p.setNombre(nuevoNombre);
                p.setMarca(nuevaMarca);
                p.setPeso(nuevoPeso);
                p.setPrecio(nuevoPrecio);
                System.err.println("El producto se ha actualizado correctamente:");
                System.out.println("Datos del producto actualizado: ");
                System.out.println(p.toString());  
            }
        }
    }

    public void eliminar()
    {
    System.out.println("== ELIMINAR PRODUCTO ==");
    System.out.println("Ingrese el código del producto a eliminar: ");
    int codigo = scanner.nextInt();
    Producto productoAEliminar = new Producto(null, null, codigo, codigo);
    scanner.nextLine();
        boolean encontro = false;

        for (Producto p : productos) 
        {
            if (p.getCodigo() == codigo) 
            {
                encontro = true;
                productoAEliminar = p;
            }
        }
        if (encontro == false)
        {
            System.out.println("No se encontró ese producto");
        }
        else
        {
            productos.remove(productoAEliminar);
            System.out.println("El producto se eliminó correctamente");
        }
    }
}

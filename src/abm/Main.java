package abm;

import java.util.ArrayList;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        ArrayList<Producto> productos = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    AbmProductos abm = new AbmProductos(productos, scanner);

        int opcion = 0;

        System.out.println("== MENÚ DE GESTIÓN DE PRODUCTOS ==");

        do
        {
            System.out.println("1 - Crear producto");
            System.out.println("2 - Listar producto");
            System.out.println("3 - Actualizar producto");
            System.out.println("4 - Eliminar producto");
            System.out.println("5 - Salir");

            try
            {
                opcion = scanner.nextInt();
                // consume el salto de línea pendiente para que posteriores nextLine() no tomen una línea vacía
                scanner.nextLine();
                switch (opcion) 
                {
                    case 1:
                        abm.crear();
                        break;
                    case 2:
                        abm.listar();
                        break;
                    case 3:
                        abm.actualizar();
                        break;
                    case 4:
                        abm.eliminar();
                        break;
                    case 5:
                        System.out.println("¡Hasta pronto!");
                        break;
                    default:
                        System.err.println("Opción inválida, por favor ingrese un valor de 1 a 5");
                        break;
                }
            }
            catch (java.util.InputMismatchException e) 
            {
                System.out.println("Error, debe ingresar un número");
                opcion = 0;
                // descartar entrada inválida
                scanner.nextLine();
            }
        } while (opcion != 5);
        scanner.close();
    }
}

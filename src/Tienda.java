public class Tienda {

    Producto[] productos = new Producto[3];

    public Tienda() {

        productos[0] =
                new Producto(1, "Laptop", 800);

        productos[1] =
                new Producto(2, "Mouse", 25);

        productos[2] =
                new Producto(3, "Teclado", 50);
    }
}
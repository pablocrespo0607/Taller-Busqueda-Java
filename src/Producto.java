public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int[] ventas = new int[3];

    public Producto(int id, String nombre, double precio) {

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void registrarVenta(int mes, int cantidad) {

        if (mes >= 0 && mes < 3) {
            ventas[mes] += cantidad;
        }
    }

    public int getVentaMes(int mes) {
        return ventas[mes];
    }

    public int getTotalVentas() {

        int total = 0;

        for (int venta : ventas) {
            total += venta;
        }

        return total;
    }

    @Override
    public String toString() {

        return "ID: " + id +
                " | Nombre: " + nombre +
                " | Precio: $" + precio;
    }
}
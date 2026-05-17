public interface Busqueda {

    Producto buscarPorId(Producto[] productos, int id);

    Producto buscarPorNombre(Producto[] productos, String nombre);
}
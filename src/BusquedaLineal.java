public class BusquedaLineal implements Busqueda {

    @Override
    public Producto buscarPorId(Producto[] productos, int id) {

        for (Producto producto : productos) {

            if (producto != null && producto.getId() == id) {
                return producto;
            }
        }

        return null;
    }

    @Override
    public Producto buscarPorNombre(
            Producto[] productos,
            String nombre
    ) {

        for (Producto producto : productos) {

            if (producto != null &&
                    producto.getNombre().equalsIgnoreCase(nombre)) {

                return producto;
            }
        }

        return null;
    }
}
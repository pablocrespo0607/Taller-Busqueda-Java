import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaTienda extends JFrame {

    private Tienda tienda;
    private BusquedaLineal busqueda;

    private JTextArea areaTexto;

    public VentanaTienda() {

        tienda = new Tienda();
        busqueda = new BusquedaLineal();

        setTitle("Sistema de Tienda");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JPanel panelBotones = new JPanel();

        panelBotones.setLayout(
                new GridLayout(6, 1, 10, 10)
        );

        JButton btnMostrar =
                new JButton("Mostrar Productos");

        JButton btnBuscarId =
                new JButton("Buscar por ID");

        JButton btnBuscarNombre =
                new JButton("Buscar por Nombre");

        JButton btnActualizar =
                new JButton("Actualizar Precio");

        JButton btnVenta =
                new JButton("Registrar Venta");

        JButton btnVerVentas =
                new JButton("Ver Productos Vendidos");

        panelBotones.add(btnMostrar);
        panelBotones.add(btnBuscarId);
        panelBotones.add(btnBuscarNombre);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnVenta);
        panelBotones.add(btnVerVentas);

        areaTexto = new JTextArea();

        areaTexto.setEditable(false);

        areaTexto.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        JScrollPane scroll =
                new JScrollPane(areaTexto);

        panel.add(panelBotones, BorderLayout.WEST);
        panel.add(scroll, BorderLayout.CENTER);

        add(panel);

        // MOSTRAR PRODUCTOS
        btnMostrar.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        areaTexto.setText("");

                        for (Producto p : tienda.productos) {

                            areaTexto.append(
                                    p.toString() + "\n"
                            );
                        }
                    }
                });

        // BUSCAR POR ID
        btnBuscarId.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        try {

                            int id = Integer.parseInt(
                                    JOptionPane.showInputDialog(
                                            "Ingrese ID"
                                    )
                            );

                            Producto p =
                                    busqueda.buscarPorId(
                                            tienda.productos,
                                            id
                                    );

                            if (p != null) {

                                areaTexto.setText(
                                        p.toString()
                                );

                            } else {

                                areaTexto.setText(
                                        "Producto no encontrado"
                                );
                            }

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Ingrese un número válido"
                            );
                        }
                    }
                });

        // BUSCAR POR NOMBRE
        btnBuscarNombre.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        String nombre =
                                JOptionPane.showInputDialog(
                                        "Ingrese nombre"
                                );

                        Producto p =
                                busqueda.buscarPorNombre(
                                        tienda.productos,
                                        nombre
                                );

                        if (p != null) {

                            areaTexto.setText(
                                    p.toString()
                            );

                        } else {

                            areaTexto.setText(
                                    "Producto no encontrado"
                            );
                        }
                    }
                });

        // ACTUALIZAR PRECIO
        btnActualizar.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        try {

                            int id = Integer.parseInt(
                                    JOptionPane.showInputDialog(
                                            "Ingrese ID"
                                    )
                            );

                            Producto p =
                                    busqueda.buscarPorId(
                                            tienda.productos,
                                            id
                                    );

                            if (p != null) {

                                double nuevoPrecio =
                                        Double.parseDouble(
                                                JOptionPane.showInputDialog(
                                                        "Nuevo precio"
                                                )
                                        );

                                p.setPrecio(nuevoPrecio);

                                areaTexto.setText(
                                        "Precio actualizado\n\n"
                                                + p
                                );

                            } else {

                                areaTexto.setText(
                                        "Producto no encontrado"
                                );
                            }

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Dato inválido"
                            );
                        }
                    }
                });

        // REGISTRAR VENTA
        btnVenta.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        try {

                            int id = Integer.parseInt(
                                    JOptionPane.showInputDialog(
                                            "Ingrese ID"
                                    )
                            );

                            Producto p =
                                    busqueda.buscarPorId(
                                            tienda.productos,
                                            id
                                    );

                            if (p != null) {

                                int mes = Integer.parseInt(
                                        JOptionPane.showInputDialog(
                                                "Mes (1-3)"
                                        )
                                );

                                int cantidad = Integer.parseInt(
                                        JOptionPane.showInputDialog(
                                                "Cantidad"
                                        )
                                );

                                if (mes >= 1 && mes <= 3) {

                                    p.registrarVenta(
                                            mes - 1,
                                            cantidad
                                    );

                                    areaTexto.setText(
                                            "Venta registrada correctamente"
                                    );

                                } else {

                                    areaTexto.setText(
                                            "Mes inválido"
                                    );
                                }

                            } else {

                                areaTexto.setText(
                                        "Producto no encontrado"
                                );
                            }

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Dato inválido"
                            );
                        }
                    }
                });

        // VER PRODUCTOS VENDIDOS
        btnVerVentas.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        areaTexto.setText("");

                        for (Producto p : tienda.productos) {

                            areaTexto.append(
                                    "Producto: "
                                            + p.getNombre()
                                            + "\n"
                            );

                            areaTexto.append(
                                    "Mes 1: "
                                            + p.getVentaMes(0)
                                            + "\n"
                            );

                            areaTexto.append(
                                    "Mes 2: "
                                            + p.getVentaMes(1)
                                            + "\n"
                            );

                            areaTexto.append(
                                    "Mes 3: "
                                            + p.getVentaMes(2)
                                            + "\n"
                            );

                            areaTexto.append(
                                    "TOTAL: "
                                            + p.getTotalVentas()
                                            + "\n"
                            );

                            areaTexto.append(
                                    "------------------------\n"
                            );
                        }
                    }
                });
    }
}
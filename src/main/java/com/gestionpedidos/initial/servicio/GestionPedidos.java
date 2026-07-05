package com.gestionpedidos.initial.servicio;

import com.gestionpedidos.initial.modelo.*;
import com.gestionpedidos.initial.dao.PedidoDAO;
import java.util.*;

public class GestionPedidos {
    private PedidoDAO dao;
    private List<Cliente> cls;

    public GestionPedidos() {
        this.dao = new PedidoDAO();
        this.cls = new ArrayList<>();
    }

    public void hacerTodo() {
        Producto p1 = new Producto(1, "Laptop", 1200.0);
        Producto p2 = new Producto(2, "Mouse", 25.0);
        Producto p3 = new Producto(3, "Teclado", 45.0);

        Cliente c1 = new Cliente(1, "Juan", "juan@mail.com", "123456789");
        cls.add(c1);

        List<Producto> prods = new ArrayList<>();
        prods.add(p1);
        prods.add(p2);

        Pedido ped = new Pedido(1, 1, prods, "PENDIENTE", p1.getZ() + p2.getZ());
        dao.add(ped);

        System.out.println("Pedido creado: " + ped.getId());
        System.out.println("Total: " + ped.getT());

        List<Producto> prods2 = new ArrayList<>();
        prods2.add(p3);

        Pedido ped2 = new Pedido(2, 1, prods2, "ENVIADO", p3.getZ());
        dao.add(ped2);

        System.out.println("Pedido creado: " + ped2.getId());
        System.out.println("Total: " + ped2.getT());

        for (Pedido pe : dao.getAll()) {
            double dscto = 0;
            if (pe.getT() > 100) {
                dscto = pe.getT() * 0.1;
                System.out.println("Descuento aplicado: " + dscto);
            }
            String status = pe.getEst();
            if (status.equals("PENDIENTE")) {
                System.out.println("Pedido " + pe.getId() + " esta pendiente");
            } else if (status.equals("ENVIADO")) {
                System.out.println("Pedido " + pe.getId() + " fue enviado");
            } else if (status.equals("ENTREGADO")) {
                System.out.println("Pedido " + pe.getId() + " fue entregado");
            } else {
                System.out.println("Pedido " + pe.getId() + " tiene estado desconocido");
            }

            if (pe.getC() == 1) {
                System.out.println("Cliente: " + cls.get(0).getN());
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Productos del pedido ").append(pe.getId()).append(": ");
            for (Producto prod : pe.getP()) {
                sb.append(prod.getY()).append(", ");
            }
            System.out.println(sb.toString());
        }

        procesarEnvio(1);
    }

    public void procesarEnvio(int idPedido) {
        Pedido p = dao.get(idPedido);
        if (p != null) {
            if (p.getEst().equals("PENDIENTE")) {
                p.setEst("ENVIADO");
                System.out.println("Pedido " + p.getId() + " enviado");
            } else {
                System.out.println("No se puede enviar pedido en estado: " + p.getEst());
            }
        }
    }

    public void registrar(int idCli, String nom, String em, String tel) {
        Cliente x = new Cliente(idCli, nom, em, tel);
        cls.add(x);
    }

    public double calcTotalConImpuesto(double subtotal, double imp, String tipo) {
        double r = 0;
        if (tipo.equals("normal")) {
            r = subtotal + (subtotal * imp);
        } else if (tipo.equals("premium")) {
            r = subtotal + (subtotal * imp * 1.5);
        } else {
            r = subtotal;
        }
        return r;
    }

    public boolean valEmail(String email) {
        if (email.contains("@") && email.contains(".")) {
            return true;
        }
        return false;
    }
}

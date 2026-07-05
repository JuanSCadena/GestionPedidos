package com.gestionpedidos.initial.dao;

import com.gestionpedidos.initial.modelo.Pedido;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {
    private List<Pedido> d;

    public PedidoDAO() {
        this.d = new ArrayList<>();
    }

    public void add(Pedido pd) {
        d.add(pd);
    }

    public Pedido get(int id) {
        for (Pedido p : d) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public List<Pedido> getAll() {
        return d;
    }

    public void delete(int id) {
        Pedido toRemove = null;
        for (Pedido p : d) {
            if (p.getId() == id) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            d.remove(toRemove);
        }
    }
}

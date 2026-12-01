package com.cibercuida.app.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.cibercuida.app.model.Plan;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Carrito de compras sencillo, guardado en SharedPreferences
 * para que no se pierda al cerrar la aplicación.
 */
public class Carrito {

    private static final String PREFS = "carrito_cibercuida";
    private static final String CLAVE = "items";

    private static Carrito instancia;

    private final SharedPreferences prefs;
    private final List<CarritoItem> items = new ArrayList<>();

    private Carrito(Context contexto) {
        prefs = contexto.getApplicationContext()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        cargar();
    }

    public static synchronized Carrito get(Context contexto) {
        if (instancia == null) {
            instancia = new Carrito(contexto);
        }
        return instancia;
    }

    public void agregar(Plan plan) {
        for (CarritoItem item : items) {
            if (item.id.equals(plan.id)) {
                item.cantidad++;
                guardar();
                return;
            }
        }
        items.add(new CarritoItem(plan.id, plan.nombre, plan.precio, plan.periodo, 1));
        guardar();
    }

    public void cambiarCantidad(String id, int nuevaCantidad) {
        for (CarritoItem item : items) {
            if (item.id.equals(id)) {
                if (nuevaCantidad <= 0) {
                    items.remove(item);
                } else {
                    item.cantidad = nuevaCantidad;
                }
                guardar();
                return;
            }
        }
    }

    public void eliminar(String id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).id.equals(id)) {
                items.remove(i);
                guardar();
                return;
            }
        }
    }

    public void vaciar() {
        items.clear();
        guardar();
    }

    public List<CarritoItem> items() {
        return new ArrayList<>(items);
    }

    public int cantidad() {
        int total = 0;
        for (CarritoItem item : items) {
            total += item.cantidad;
        }
        return total;
    }

    public int total() {
        int total = 0;
        for (CarritoItem item : items) {
            total += item.subtotal();
        }
        return total;
    }

    public boolean estaVacio() {
        return items.isEmpty();
    }

    private void cargar() {
        String json = prefs.getString(CLAVE, "[]");
        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                items.add(CarritoItem.desdeJson(array.getJSONObject(i)));
            }
        } catch (JSONException e) {
            items.clear();
        }
    }

    private void guardar() {
        JSONArray array = new JSONArray();
        try {
            for (CarritoItem item : items) {
                array.put(item.aJson());
            }
        } catch (JSONException e) {
            return;
        }
        prefs.edit().putString(CLAVE, array.toString()).apply();
    }
}
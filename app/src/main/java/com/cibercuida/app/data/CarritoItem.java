package com.cibercuida.app.data;

import org.json.JSONException;
import org.json.JSONObject;

public class CarritoItem {

    public final String id;
    public final String nombre;
    public final int precio;
    public final String periodo;
    public int cantidad;

    public CarritoItem(String id, String nombre, int precio, String periodo, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.periodo = periodo;
        this.cantidad = cantidad;
    }

    public int subtotal() {
        return precio * cantidad;
    }

    public JSONObject aJson() throws JSONException {
        JSONObject o = new JSONObject();
        o.put("id", id);
        o.put("nombre", nombre);
        o.put("precio", precio);
        o.put("periodo", periodo);
        o.put("cantidad", cantidad);
        return o;
    }

    public static CarritoItem desdeJson(JSONObject o) throws JSONException {
        return new CarritoItem(
                o.getString("id"),
                o.getString("nombre"),
                o.getInt("precio"),
                o.optString("periodo", ""),
                o.optInt("cantidad", 1));
    }
}
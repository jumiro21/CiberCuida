package com.cibercuida.app.util;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import java.util.Locale;

/**
 * Enlaces oficiales de CiberCuida y utilidades para abrirlos.
 */
public final class Enlaces {

    public static final String WHATSAPP = "https://wa.me/50432634343";
    public static final String TELEFONO = "tel:+50432634343";
    public static final String CORREO = "cibercuida.hn@gmail.com";
    public static final String FACEBOOK = "https://www.facebook.com/share/1G9n6kUY6G/?mibextid=wwXIfr";
    public static final String INSTAGRAM = "https://www.instagram.com/cibercuida?dmpr=NXB3ZzlvNXA3NDZn";
    public static final String TIKTOK = "https://www.tiktok.com/@cibercuida0?_r=1&_t=ZS-9Bi3aO38IDf";
    public static final String SITIO_WEB = "https://anabelcanales0701.wixsite.com/cibercuida";

    private Enlaces() {
    }

    public static String lempiras(int cantidad) {
        return "L " + String.format(Locale.US, "%,d", cantidad);
    }

    public static void abrir(Context contexto, String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            contexto.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(contexto, "No se encontró una app para abrir este enlace",
                    Toast.LENGTH_SHORT).show();
        }
    }

    public static void whatsapp(Context contexto, String mensaje) {
        String url = WHATSAPP;
        if (mensaje != null && !mensaje.isEmpty()) {
            url += "?text=" + Uri.encode(mensaje);
        }
        abrir(contexto, url);
    }

    public static void llamar(Context contexto) {
        abrir(contexto, TELEFONO);
    }

    public static void correo(Context contexto) {
        try {
            Intent intent = new Intent(Intent.ACTION_SENDTO,
                    Uri.parse("mailto:" + CORREO));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Consulta desde la app CiberCuida");
            contexto.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(contexto, "No hay una app de correo instalada",
                    Toast.LENGTH_SHORT).show();
        }
    }

    public static void mapa(Context contexto) {
        abrir(contexto, "https://www.google.com/maps/search/?api=1&query=Tegucigalpa,Honduras");
    }
}
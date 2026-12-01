package com.cibercuida.app.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Catálogo de servicios y planes de CiberCuida.
 * Los precios y descripciones coinciden con el sitio web oficial.
 */
public class Plan {

    public final String id;
    public final String nombre;
    public final String descripcion;
    public final int precio;
    public final String periodo;
    public final String badge;
    public final String[] incluye;

    public Plan(String id, String nombre, String descripcion, int precio,
                String periodo, String badge, String[] incluye) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.periodo = periodo;
        this.badge = badge;
        this.incluye = incluye;
    }

    public static List<Plan> catalogo() {
        List<Plan> planes = new ArrayList<>();

        planes.add(new Plan(
                "taller_intro",
                "Taller de introducción",
                "Primer taller gratuito para conocer CiberCuida y aprender a reconocer estafas en internet.",
                0, "Gratis · 1 sesión", "GRATIS",
                new String[]{
                        "Introducción a la seguridad en internet",
                        "Cómo reconocer mensajes y enlaces falsos",
                        "Orientación inicial sin costo"
                }));

        planes.add(new Plan(
                "familiar",
                "Plan Básico Familiar",
                "Protege a tu familia con revisión de cuentas y alertas de estafas.",
                200, "por mes", "MÁS POPULAR",
                new String[]{
                        "Revisión de tus cuentas",
                        "Alertas de estafas nuevas",
                        "Soporte por WhatsApp",
                        "Consejos de seguridad para toda la familia"
                }));

        planes.add(new Plan(
                "negocio",
                "Plan Negocio",
                "Cuida tu negocio y tu WhatsApp Business con alertas y soporte.",
                450, "por mes", null,
                new String[]{
                        "Todo lo del plan familiar",
                        "Protección de WhatsApp Business",
                        "Revisión de cuentas del negocio",
                        "Soporte prioritario por WhatsApp"
                }));

        planes.add(new Plan(
                "asesoria",
                "Asesoría personalizada",
                "Configuramos de forma segura tus cuentas y dispositivos.",
                600, "pago único", null,
                new String[]{
                        "Revisión de tus cuentas y dispositivos",
                        "Configuración segura paso a paso",
                        "Recomendaciones para tu negocio o familia"
                }));

        planes.add(new Plan(
                "paquete",
                "Paquete Negocio Protegido",
                "Capacitación para tu personal y seguimiento por 3 meses.",
                3500, "por 3 meses", null,
                new String[]{
                        "Capacitación para tu personal",
                        "Protección de WhatsApp Business",
                        "Revisión de cuentas del negocio",
                        "Seguimiento durante 3 meses",
                        "Soporte prioritario por WhatsApp"
                }));

        return planes;
    }
}
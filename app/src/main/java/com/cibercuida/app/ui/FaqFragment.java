package com.cibercuida.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cibercuida.app.MainActivity;
import com.cibercuida.app.R;
import com.cibercuida.app.util.Enlaces;

public class FaqFragment extends Fragment {

    private static final String[][] PREGUNTAS = {
            {
                    "¿Es útil para pequeños negocios?",
                    "Sí. Trabajamos con pequeños negocios que necesitan proteger sus cuentas, "
                            + "su WhatsApp Business y los datos de sus clientes sin complicaciones. "
                            + "Explicamos todo con palabras sencillas y adaptamos las recomendaciones "
                            + "al tamaño de tu negocio."
            },
            {
                    "¿Cuánto cuestan sus servicios?",
                    "El taller de introducción es gratis. El Plan Básico Familiar cuesta L 200 al mes, "
                            + "el Plan Negocio L 450 al mes, la asesoría personalizada L 600 como pago único "
                            + "y el Paquete Negocio Protegido L 3,500 por 3 meses."
            },
            {
                    "¿Qué se aprende en los talleres?",
                    "A reconocer mensajes, enlaces y llamadas falsas; a crear contraseñas seguras; "
                            + "a activar la verificación en dos pasos y a usar tus redes y cuentas con más "
                            + "cuidado. Practicamos con ejemplos reales que te pueden pasar en el día a día."
            },
            {
                    "¿En qué consiste el plan mensual?",
                    "El Plan Básico Familiar incluye la revisión de tus cuentas, alertas de estafas nuevas, "
                            + "soporte por WhatsApp y consejos de seguridad para toda la familia. "
                            + "El Plan Negocio agrega la protección de WhatsApp Business y soporte prioritario."
            },
            {
                    "¿Ofrecen atención en modalidad virtual?",
                    "Sí. Atendemos de forma virtual por videollamada o WhatsApp, y también de forma "
                            + "presencial en Tegucigalpa. El horario de atención es de lunes a viernes, "
                            + "de 8:00 a. m. a 5:00 p. m."
            }
    };

    private View respuestaAbierta;
    private ImageView chevronAbierto;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_faq, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MainActivity actividad = (MainActivity) requireActivity();
        LinearLayout lista = vista.findViewById(R.id.lista_faq);
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        for (int i = 0; i < PREGUNTAS.length; i++) {
            View item = inflater.inflate(R.layout.item_faq, lista, false);
            TextView pregunta = item.findViewById(R.id.texto_pregunta);
            TextView respuesta = item.findViewById(R.id.texto_respuesta);
            View contenedor = item.findViewById(R.id.contenedor_respuesta);
            ImageView chevron = item.findViewById(R.id.icono_chevron);

            pregunta.setText(PREGUNTAS[i][0]);
            respuesta.setText(PREGUNTAS[i][1]);

            item.findViewById(R.id.fila_pregunta).setOnClickListener(v ->
                    alternar(contenedor, chevron));

            if (i > 0) {
                LinearLayout.LayoutParams parametros =
                        (LinearLayout.LayoutParams) item.getLayoutParams();
                parametros.topMargin = (int) (10 * getResources().getDisplayMetrics().density);
                item.setLayoutParams(parametros);
            }
            lista.addView(item);
        }

        vista.findViewById(R.id.btn_faq_whatsapp).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, tengo una consulta sobre sus servicios."));
        vista.findViewById(R.id.btn_faq_planes).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));
    }

    private void alternar(View contenedor, ImageView chevron) {
        boolean abrir = contenedor.getVisibility() != View.VISIBLE;

        if (respuestaAbierta != null && respuestaAbierta != contenedor) {
            respuestaAbierta.setVisibility(View.GONE);
            if (chevronAbierto != null) {
                chevronAbierto.animate().rotation(0f).setDuration(150).start();
            }
        }

        contenedor.setVisibility(abrir ? View.VISIBLE : View.GONE);
        chevron.animate().rotation(abrir ? 180f : 0f).setDuration(150).start();

        respuestaAbierta = abrir ? contenedor : null;
        chevronAbierto = abrir ? chevron : null;
    }
}
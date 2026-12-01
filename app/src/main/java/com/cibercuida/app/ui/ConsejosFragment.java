package com.cibercuida.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cibercuida.app.R;
import com.cibercuida.app.util.Enlaces;
import com.google.android.material.materialswitch.MaterialSwitch;

public class ConsejosFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_consejos, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MaterialSwitch password = vista.findViewById(R.id.switch_password);
        MaterialSwitch enlaces = vista.findViewById(R.id.switch_enlaces);
        MaterialSwitch dosPasos = vista.findViewById(R.id.switch_dospasos);
        MedidorView medidor = vista.findViewById(R.id.medidor);
        TextView resultado = vista.findViewById(R.id.resultado_test);

        vista.findViewById(R.id.btn_test).setOnClickListener(v -> {
            int respuestasSeguras = 0;
            if (password.isChecked()) {
                respuestasSeguras++;
            }
            if (enlaces.isChecked()) {
                respuestasSeguras++;
            }
            if (dosPasos.isChecked()) {
                respuestasSeguras++;
            }

            int[] niveles = {15, 45, 72, 100};
            String[] mensajes = {
                    "Hay varias señales de riesgo. Empieza por usar contraseñas distintas y activar la verificación en dos pasos.",
                    "Vas empezando. Elige hoy una cuenta importante y activa la verificación en dos pasos.",
                    "Vas bien. Revisa siempre el remitente de los enlaces y mantén contraseñas únicas.",
                    "¡Excelente! Mantén estos hábitos y compártelos con tu familia o equipo de trabajo."
            };

            medidor.setNivel(niveles[respuestasSeguras]);
            resultado.setText(mensajes[respuestasSeguras]);
        });

        vista.findViewById(R.id.btn_consejo_whatsapp).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, recibí un mensaje sospechoso y quiero saber si es una estafa."));
    }
}
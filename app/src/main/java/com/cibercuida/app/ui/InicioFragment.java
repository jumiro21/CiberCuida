package com.cibercuida.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cibercuida.app.MainActivity;
import com.cibercuida.app.R;
import com.cibercuida.app.util.Enlaces;

public class InicioFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_inicio, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MainActivity actividad = (MainActivity) requireActivity();

        vista.findViewById(R.id.btn_protegerse).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));
        vista.findViewById(R.id.btn_saber_mas).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_CONSEJOS));
        vista.findViewById(R.id.card_talleres).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_TALLERES));
        vista.findViewById(R.id.card_planes).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));
        vista.findViewById(R.id.card_asesoria).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_SERVICIOS));
        vista.findViewById(R.id.card_paquetes).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));

        vista.findViewById(R.id.btn_estafa).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, recibí un mensaje sospechoso y quiero saber si es una estafa."));

        vista.findViewById(R.id.btn_hablemos).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, quiero información sobre sus servicios."));
    }
}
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

public class TalleresFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_talleres, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MainActivity actividad = (MainActivity) requireActivity();

        vista.findViewById(R.id.btn_taller_whatsapp).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, quiero reservar el taller de introducción gratis."));
        vista.findViewById(R.id.btn_taller_planes).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));
    }
}
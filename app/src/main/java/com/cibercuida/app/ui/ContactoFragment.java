package com.cibercuida.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cibercuida.app.R;
import com.cibercuida.app.util.Enlaces;

public class ContactoFragment extends Fragment {

    private static final String MENSAJE = "Hola CiberCuida, quiero información sobre sus servicios.";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_contacto, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        vista.findViewById(R.id.btn_contacto_whatsapp).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(), MENSAJE));
        vista.findViewById(R.id.fila_whatsapp).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(), MENSAJE));
        vista.findViewById(R.id.fila_telefono).setOnClickListener(v ->
                Enlaces.llamar(requireContext()));
        vista.findViewById(R.id.fila_correo).setOnClickListener(v ->
                Enlaces.correo(requireContext()));
        vista.findViewById(R.id.fila_ubicacion).setOnClickListener(v ->
                Enlaces.mapa(requireContext()));
        vista.findViewById(R.id.btn_contacto_mapa).setOnClickListener(v ->
                Enlaces.mapa(requireContext()));

        vista.findViewById(R.id.btn_contacto_facebook).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.FACEBOOK));
        vista.findViewById(R.id.btn_contacto_instagram).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.INSTAGRAM));
        vista.findViewById(R.id.btn_contacto_tiktok).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.TIKTOK));
    }
}
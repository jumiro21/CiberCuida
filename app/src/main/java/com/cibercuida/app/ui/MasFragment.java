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

public class MasFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_mas, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MainActivity actividad = (MainActivity) requireActivity();

        vista.findViewById(R.id.fila_talleres).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_TALLERES));
        vista.findViewById(R.id.fila_consejos).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_CONSEJOS));
        vista.findViewById(R.id.fila_nosotros).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_NOSOTROS));
        vista.findViewById(R.id.fila_faq).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_FAQ));
        vista.findViewById(R.id.fila_contacto).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_CONTACTO));

        vista.findViewById(R.id.btn_sitio_web).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.SITIO_WEB));
        vista.findViewById(R.id.btn_blog).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.SITIO_WEB + "/blog"));

        vista.findViewById(R.id.btn_facebook).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.FACEBOOK));
        vista.findViewById(R.id.btn_instagram).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.INSTAGRAM));
        vista.findViewById(R.id.btn_tiktok).setOnClickListener(v ->
                Enlaces.abrir(requireContext(), Enlaces.TIKTOK));
    }
}
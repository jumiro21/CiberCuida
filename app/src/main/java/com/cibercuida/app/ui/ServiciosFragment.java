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

public class ServiciosFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_servicios, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MainActivity actividad = (MainActivity) requireActivity();

        vista.findViewById(R.id.btn_serv_talleres).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_TALLERES));
        vista.findViewById(R.id.btn_serv_planes).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));
        vista.findViewById(R.id.btn_serv_asesoria).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, quiero solicitar una asesoría personalizada."));
        vista.findViewById(R.id.btn_serv_negocios).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, quiero información del Paquete Negocio Protegido."));
        vista.findViewById(R.id.btn_serv_whatsapp).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, quiero información sobre sus servicios."));
    }
}
package com.cibercuida.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cibercuida.app.MainActivity;
import com.cibercuida.app.R;
import com.cibercuida.app.model.Plan;
import com.cibercuida.app.util.Enlaces;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class PlanesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_planes, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MainActivity actividad = (MainActivity) requireActivity();
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        LinearLayout contenedor = vista.findViewById(R.id.lista_planes);
        List<Plan> planes = Plan.catalogo();

        for (Plan plan : planes) {
            View tarjeta = inflater.inflate(R.layout.item_plan, contenedor, false);

            TextView badge = tarjeta.findViewById(R.id.badge_plan);
            TextView nombre = tarjeta.findViewById(R.id.nombre_plan);
            TextView descripcion = tarjeta.findViewById(R.id.desc_plan);
            TextView precio = tarjeta.findViewById(R.id.precio_plan);
            TextView periodo = tarjeta.findViewById(R.id.periodo_plan);
            TextView incluye = tarjeta.findViewById(R.id.lista_incluye);
            MaterialButton agregar = tarjeta.findViewById(R.id.btn_agregar);
            MaterialButton comprar = tarjeta.findViewById(R.id.btn_comprar);

            nombre.setText(plan.nombre);
            descripcion.setText(plan.descripcion);
            periodo.setText(plan.periodo);

            if (plan.precio == 0) {
                precio.setText("Gratis");
            } else {
                precio.setText(Enlaces.lempiras(plan.precio));
            }
            agregar.setText(plan.precio == 0 ? "Agregar gratis" : "Agregar");

            if (plan.badge != null) {
                badge.setText(plan.badge);
                badge.setVisibility(View.VISIBLE);
            } else {
                badge.setVisibility(View.GONE);
            }

            StringBuilder lista = new StringBuilder();
            for (String item : plan.incluye) {
                lista.append("•  ").append(item).append('\n');
            }
            incluye.setText(lista.toString().trim());

            agregar.setOnClickListener(v -> {
                actividad.agregarAlCarrito(plan);
                Snackbar.make(vista, plan.nombre + " agregado al carrito",
                                Snackbar.LENGTH_LONG)
                        .setAction(R.string.ver_carrito, x ->
                                actividad.mostrar(MainActivity.SEC_CARRITO))
                        .show();
            });

            comprar.setOnClickListener(v -> {
                actividad.agregarAlCarrito(plan);
                actividad.mostrar(MainActivity.SEC_CARRITO);
            });

            contenedor.addView(tarjeta);
        }

        GraficoPlanesView grafico = vista.findViewById(R.id.grafico_planes);
        grafico.setDatos(
                new String[]{"Familiar", "Negocio", "Asesoría", "Paquete*"},
                new int[]{200, 450, 600, 1167});

        vista.findViewById(R.id.btn_ayuda_planes).setOnClickListener(v ->
                Enlaces.whatsapp(requireContext(),
                        "Hola CiberCuida, no sé qué plan elegir. ¿Me pueden orientar?"));
    }
}
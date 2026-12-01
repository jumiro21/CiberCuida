package com.cibercuida.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.cibercuida.app.MainActivity;
import com.cibercuida.app.R;
import com.cibercuida.app.data.Carrito;
import com.cibercuida.app.data.CarritoItem;
import com.cibercuida.app.util.Enlaces;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class CarritoFragment extends Fragment {

    private LinearLayout lista;
    private View estadoVacio;
    private View panelLleno;
    private TextView resumenCantidad;
    private TextView resumenTotal;
    private TextView resumenTexto;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_carrito, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        MainActivity actividad = (MainActivity) requireActivity();

        lista = vista.findViewById(R.id.lista_carrito);
        estadoVacio = vista.findViewById(R.id.estado_vacio);
        panelLleno = vista.findViewById(R.id.panel_lleno);
        resumenCantidad = vista.findViewById(R.id.resumen_cantidad);
        resumenTotal = vista.findViewById(R.id.resumen_total);
        resumenTexto = vista.findViewById(R.id.carrito_resumen);

        vista.findViewById(R.id.btn_vacio_planes).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));
        vista.findViewById(R.id.btn_seguir).setOnClickListener(v ->
                actividad.mostrar(MainActivity.SEC_PLANES));
        vista.findViewById(R.id.btn_confirmar).setOnClickListener(v -> abrirCheckout());
        vista.findViewById(R.id.btn_vaciar).setOnClickListener(v -> confirmarVaciar());

        refrescar();
    }

    @Override
    public void onResume() {
        super.onResume();
        refrescar();
    }

    private void refrescar() {
        if (lista == null) {
            return;
        }
        Carrito carrito = Carrito.get(requireContext());

        ((MainActivity) requireActivity()).actualizarContadorCarrito();

        boolean vacio = carrito.estaVacio();
        estadoVacio.setVisibility(vacio ? View.VISIBLE : View.GONE);
        panelLleno.setVisibility(vacio ? View.GONE : View.VISIBLE);
        lista.removeAllViews();

        if (vacio) {
            resumenTexto.setText("Revisa tus servicios y confirma por WhatsApp.");
            return;
        }

        int cantidad = carrito.cantidad();
        resumenTexto.setText(cantidad == 1
                ? "1 servicio listo para confirmar."
                : cantidad + " servicios listos para confirmar.");
        resumenCantidad.setText(String.valueOf(cantidad));
        resumenTotal.setText(Enlaces.lempiras(carrito.total()));

        LayoutInflater inflater = LayoutInflater.from(requireContext());
        for (CarritoItem item : carrito.items()) {
            View fila = inflater.inflate(R.layout.item_carrito, lista, false);

            TextView nombre = fila.findViewById(R.id.item_nombre);
            TextView periodo = fila.findViewById(R.id.item_periodo);
            TextView cantidadItem = fila.findViewById(R.id.item_cantidad);
            TextView subtotal = fila.findViewById(R.id.item_subtotal);
            ImageButton menos = fila.findViewById(R.id.item_menos);
            ImageButton mas = fila.findViewById(R.id.item_mas);
            ImageButton eliminar = fila.findViewById(R.id.item_eliminar);

            nombre.setText(item.nombre);
            periodo.setText(item.periodo);
            cantidadItem.setText(String.valueOf(item.cantidad));
            subtotal.setText(item.precio == 0
                    ? "Gratis"
                    : Enlaces.lempiras(item.subtotal()));

            menos.setOnClickListener(v -> {
                carrito.cambiarCantidad(item.id, item.cantidad - 1);
                refrescar();
            });
            mas.setOnClickListener(v -> {
                carrito.cambiarCantidad(item.id, item.cantidad + 1);
                refrescar();
            });
            eliminar.setOnClickListener(v -> {
                carrito.eliminar(item.id);
                refrescar();
                Snackbar.make(requireView(), item.nombre + " se quitó del carrito",
                        Snackbar.LENGTH_SHORT).show();
            });

            lista.addView(fila);
        }
    }

    private void confirmarVaciar() {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("¿Vaciar el carrito?")
                .setMessage("Se quitarán todos los servicios que agregaste.")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Sí, vaciar", (dialogo, i) -> {
                    Carrito.get(requireContext()).vaciar();
                    refrescar();
                })
                .show();
    }

    private void abrirCheckout() {
        Carrito carrito = Carrito.get(requireContext());
        if (carrito.estaVacio()) {
            return;
        }

        View formulario = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_checkout, null, false);

        TextInputLayout campoNombre = formulario.findViewById(R.id.campo_nombre);
        TextInputLayout campoTelefono = formulario.findViewById(R.id.campo_telefono);
        TextInputEditText inputNombre = formulario.findViewById(R.id.input_nombre);
        TextInputEditText inputTelefono = formulario.findViewById(R.id.input_telefono);
        RadioGroup grupo = formulario.findViewById(R.id.grupo_modalidad);

        AlertDialog dialogo = new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Confirmar pedido")
                .setView(formulario)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Enviar", null)
                .create();

        dialogo.setOnShowListener(d -> {
            dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                String nombre = textoDe(inputNombre);
                String telefono = textoDe(inputTelefono);

                campoNombre.setError(null);
                campoTelefono.setError(null);

                boolean valido = true;
                if (nombre.length() < 3) {
                    campoNombre.setError("Escribe tu nombre");
                    valido = false;
                }
                if (telefono.replaceAll("[^0-9]", "").length() < 8) {
                    campoTelefono.setError("Escribe un número válido");
                    valido = false;
                }
                if (!valido) {
                    return;
                }

                String modalidad = grupo.getCheckedRadioButtonId() == R.id.modalidad_presencial
                        ? "Presencial en Tegucigalpa"
                        : "Virtual (videollamada)";

                Enlaces.whatsapp(requireContext(), construirPedido(nombre, telefono, modalidad));
                dialogo.dismiss();
            });
        });

        dialogo.show();
    }

    private String construirPedido(String nombre, String telefono, String modalidad) {
        Carrito carrito = Carrito.get(requireContext());
        StringBuilder mensaje = new StringBuilder();
        mensaje.append("Hola CiberCuida,\n");
        mensaje.append("Quiero confirmar este pedido desde la app:\n\n");

        for (CarritoItem item : carrito.items()) {
            mensaje.append("- ").append(item.nombre).append(" x").append(item.cantidad)
                    .append(": ")
                    .append(item.precio == 0 ? "Gratis" : Enlaces.lempiras(item.subtotal()))
                    .append("\n");
        }

        mensaje.append("\nTotal: ").append(Enlaces.lempiras(carrito.total())).append("\n");
        mensaje.append("Nombre: ").append(nombre).append("\n");
        mensaje.append("Teléfono: ").append(telefono).append("\n");
        mensaje.append("Modalidad: ").append(modalidad).append("\n");
        return mensaje.toString();
    }

    private String textoDe(TextInputEditText campo) {
        return campo.getText() == null ? "" : campo.getText().toString().trim();
    }
}
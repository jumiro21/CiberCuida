package com.cibercuida.app;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.cibercuida.app.data.Carrito;
import com.cibercuida.app.model.Plan;
import com.cibercuida.app.ui.CarritoFragment;
import com.cibercuida.app.ui.ConsejosFragment;
import com.cibercuida.app.ui.ContactoFragment;
import com.cibercuida.app.ui.FaqFragment;
import com.cibercuida.app.ui.InicioFragment;
import com.cibercuida.app.ui.MasFragment;
import com.cibercuida.app.ui.NosotrosFragment;
import com.cibercuida.app.ui.PlanesFragment;
import com.cibercuida.app.ui.ServiciosFragment;
import com.cibercuida.app.ui.TalleresFragment;
import com.cibercuida.app.util.Enlaces;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    public static final String SEC_INICIO = "inicio";
    public static final String SEC_SERVICIOS = "servicios";
    public static final String SEC_PLANES = "planes";
    public static final String SEC_CARRITO = "carrito";
    public static final String SEC_MAS = "mas";
    public static final String SEC_TALLERES = "talleres";
    public static final String SEC_CONSEJOS = "consejos";
    public static final String SEC_NOSOTROS = "nosotros";
    public static final String SEC_FAQ = "faq";
    public static final String SEC_CONTACTO = "contacto";

    private BottomNavigationView navegacion;
    private String seccionActual = SEC_INICIO;
    private boolean ignorarNavegacion = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        navegacion = findViewById(R.id.navegacion);

        findViewById(R.id.btn_whatsapp_barra).setOnClickListener(v ->
                Enlaces.whatsapp(this, "Hola CiberCuida, quiero información sobre sus servicios."));

        navegacion.setOnItemSelectedListener(item -> {
            if (ignorarNavegacion) {
                return true;
            }
            int id = item.getItemId();
            String seccion;
            if (id == R.id.nav_inicio) {
                seccion = SEC_INICIO;
            } else if (id == R.id.nav_servicios) {
                seccion = SEC_SERVICIOS;
            } else if (id == R.id.nav_planes) {
                seccion = SEC_PLANES;
            } else if (id == R.id.nav_carrito) {
                seccion = SEC_CARRITO;
            } else {
                seccion = SEC_MAS;
            }
            if (!seccion.equals(seccionActual)) {
                mostrar(seccion);
            }
            return true;
        });

        if (savedInstanceState != null) {
            seccionActual = savedInstanceState.getString("seccion", SEC_INICIO);
        }
        mostrar(seccionActual);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (!SEC_INICIO.equals(seccionActual)) {
                    mostrar(SEC_INICIO);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarContadorCarrito();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("seccion", seccionActual);
    }

    public void mostrar(String seccion) {
        Fragment fragmento = crearFragmento(seccion);
        if (fragmento == null) {
            fragmento = new InicioFragment();
            seccion = SEC_INICIO;
        }

        getSupportFragmentManager()
                .beginTransaction()
                .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
                .replace(R.id.contenedor, fragmento)
                .commit();

        seccionActual = seccion;

        ignorarNavegacion = true;
        navegacion.setSelectedItemId(itemDe(seccion));
        ignorarNavegacion = false;

        actualizarContadorCarrito();
    }

    public void agregarAlCarrito(Plan plan) {
        Carrito.get(this).agregar(plan);
        actualizarContadorCarrito();
    }

    public void actualizarContadorCarrito() {
        int cantidad = Carrito.get(this).cantidad();
        if (cantidad > 0) {
            BadgeDrawable badge = navegacion.getOrCreateBadge(R.id.nav_carrito);
            badge.setNumber(cantidad);
            badge.setBackgroundColor(getColor(R.color.verde));
            badge.setBadgeTextColor(getColor(R.color.blanco));
        } else {
            navegacion.removeBadge(R.id.nav_carrito);
        }
    }

    private int itemDe(String seccion) {
        switch (seccion) {
            case SEC_SERVICIOS:
                return R.id.nav_servicios;
            case SEC_PLANES:
                return R.id.nav_planes;
            case SEC_CARRITO:
                return R.id.nav_carrito;
            case SEC_MAS:
            case SEC_TALLERES:
            case SEC_CONSEJOS:
            case SEC_NOSOTROS:
            case SEC_FAQ:
            case SEC_CONTACTO:
                return R.id.nav_mas;
            default:
                return R.id.nav_inicio;
        }
    }

    private Fragment crearFragmento(String seccion) {
        switch (seccion) {
            case SEC_SERVICIOS:
                return new ServiciosFragment();
            case SEC_PLANES:
                return new PlanesFragment();
            case SEC_CARRITO:
                return new CarritoFragment();
            case SEC_MAS:
                return new MasFragment();
            case SEC_TALLERES:
                return new TalleresFragment();
            case SEC_CONSEJOS:
                return new ConsejosFragment();
            case SEC_NOSOTROS:
                return new NosotrosFragment();
            case SEC_FAQ:
                return new FaqFragment();
            case SEC_CONTACTO:
                return new ContactoFragment();
            case SEC_INICIO:
            default:
                return new InicioFragment();
        }
    }
}
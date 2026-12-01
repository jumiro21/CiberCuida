package com.cibercuida.app.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

import com.cibercuida.app.R;
import com.cibercuida.app.util.Enlaces;

import java.util.Locale;

/**
 * Gráfico de barras dibujado a mano (sin librerías externas)
 * para comparar el costo mensual de los planes.
 */
public class GraficoPlanesView extends View {

    private final Paint pBarra = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pTexto = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pGrilla = new Paint(Paint.ANTI_ALIAS_FLAG);

    private String[] etiquetas = {"Familiar", "Negocio", "Asesoría", "Paquete*"};
    private int[] valores = {200, 450, 600, 1167};
    private float progreso = 1f;

    private Typeface tfMedium;
    private Typeface tfBold;

    public GraficoPlanesView(Context context) {
        this(context, null);
    }

    public GraficoPlanesView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        tfMedium = ResourcesCompat.getFont(context, R.font.instrument_medium);
        tfBold = ResourcesCompat.getFont(context, R.font.bricolage_semibold);

        pGrilla.setColor(ContextCompat.getColor(context, R.color.borde));
        pGrilla.setStrokeWidth(dp(1));
        pTexto.setTextAlign(Paint.Align.CENTER);
        setLayerType(LAYER_TYPE_SOFTWARE, null);
    }

    public void setDatos(String[] etiquetas, int[] valores) {
        this.etiquetas = etiquetas;
        this.valores = valores;
        ValueAnimator animador = ValueAnimator.ofFloat(0f, 1f);
        animador.setDuration(750);
        animador.setInterpolator(new DecelerateInterpolator());
        animador.addUpdateListener(a -> {
            progreso = (float) a.getAnimatedValue();
            invalidate();
        });
        animador.start();
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        if (valores.length == 0) {
            return;
        }

        float padIzq = dp(4);
        float padDer = dp(4);
        float padArriba = dp(28);
        float padAbajo = dp(30);

        float baseY = getHeight() - padAbajo;
        float altura = baseY - padArriba;

        int maximo = 1;
        for (int valor : valores) {
            maximo = Math.max(maximo, valor);
        }
        float escala = maximo * 1.16f;

        // Líneas de referencia suaves
        for (int i = 1; i <= 3; i++) {
            float y = baseY - (altura * i / 4f);
            canvas.drawLine(padIzq, y, getWidth() - padDer, y, pGrilla);
        }

        float anchoSlot = (getWidth() - padIzq - padDer) / valores.length;
        float anchoBarra = Math.min(dp(42), anchoSlot * 0.52f);

        for (int i = 0; i < valores.length; i++) {
            float centro = padIzq + anchoSlot * i + anchoSlot / 2f;
            float alturaBarra = (valores[i] / escala) * altura * progreso;

            if (i == 1) {
                pBarra.setColor(ContextCompat.getColor(getContext(), R.color.verde_oscuro));
            } else {
                pBarra.setColor(ContextCompat.getColor(getContext(), R.color.verde_logo));
            }

            RectF barra = new RectF(centro - anchoBarra / 2f, baseY - alturaBarra,
                    centro + anchoBarra / 2f, baseY);
            canvas.drawRoundRect(barra, dp(10), dp(10), pBarra);

            String monto = String.format(Locale.US, "%,d", valores[i]);
            pTexto.setTypeface(tfBold);
            pTexto.setTextSize(sp(11.5f));
            pTexto.setColor(ContextCompat.getColor(getContext(), R.color.tinta));
            canvas.drawText("L " + monto,
                    centro, baseY - alturaBarra - dp(7), pTexto);

            pTexto.setTypeface(tfMedium);
            pTexto.setTextSize(sp(10.5f));
            pTexto.setColor(ContextCompat.getColor(getContext(), R.color.texto_suave));
            canvas.drawText(etiquetas[i], centro, baseY + dp(18), pTexto);
        }

        pGrilla.setColor(ContextCompat.getColor(getContext(), R.color.borde));
        canvas.drawLine(padIzq, baseY, getWidth() - padDer, baseY, pGrilla);
    }

    private float dp(float valor) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, valor,
                getResources().getDisplayMetrics());
    }

    private float sp(float valor) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, valor,
                getResources().getDisplayMetrics());
    }
}
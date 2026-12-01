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

/**
 * Medidor circular para mostrar el resultado del test de seguridad.
 */
public class MedidorView extends View {

    private final Paint pista = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint progreso = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pTexto = new Paint(Paint.ANTI_ALIAS_FLAG);

    private int nivel = 0;
    private float nivelAnimado = 0f;

    private Typeface tfBold;
    private Typeface tfMedium;

    public MedidorView(Context context) {
        this(context, null);
    }

    public MedidorView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        tfBold = ResourcesCompat.getFont(context, R.font.bricolage_extrabold);
        tfMedium = ResourcesCompat.getFont(context, R.font.instrument_medium);

        pista.setStyle(Paint.Style.STROKE);
        pista.setStrokeWidth(dp(15));
        pista.setStrokeCap(Paint.Cap.ROUND);
        pista.setColor(ContextCompat.getColor(context, R.color.menta_fuerte));

        progreso.setStyle(Paint.Style.STROKE);
        progreso.setStrokeWidth(dp(15));
        progreso.setStrokeCap(Paint.Cap.ROUND);
        progreso.setColor(ContextCompat.getColor(context, R.color.verde));

        pTexto.setTextAlign(Paint.Align.CENTER);
    }

    public void setNivel(int nivel) {
        this.nivel = Math.max(0, Math.min(100, nivel));
        ValueAnimator animador = ValueAnimator.ofFloat(nivelAnimado, this.nivel);
        animador.setDuration(850);
        animador.setInterpolator(new DecelerateInterpolator());
        animador.addUpdateListener(a -> {
            nivelAnimado = (float) a.getAnimatedValue();
            invalidate();
        });
        animador.start();
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        float cx = getWidth() / 2f;
        float cy = getHeight() * 0.60f;
        float radio = Math.min(getWidth() / 2f - dp(18), getHeight() * 0.52f);

        RectF arco = new RectF(cx - radio, cy - radio, cx + radio, cy + radio);
        float inicio = 135f;
        float barrido = 270f;

        canvas.drawArc(arco, inicio, barrido, false, pista);
        canvas.drawArc(arco, inicio, barrido * (nivelAnimado / 100f), false, progreso);

        pTexto.setTypeface(tfBold);
        pTexto.setTextSize(sp(36));
        pTexto.setColor(ContextCompat.getColor(getContext(), R.color.tinta));
        canvas.drawText(Math.round(nivelAnimado) + "%", cx, cy + dp(12), pTexto);

        pTexto.setTypeface(tfMedium);
        pTexto.setTextSize(sp(11));
        pTexto.setColor(ContextCompat.getColor(getContext(), R.color.texto_suave));
        canvas.drawText("Nivel de protección", cx, cy + dp(30), pTexto);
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
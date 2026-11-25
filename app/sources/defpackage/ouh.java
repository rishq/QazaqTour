package defpackage;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ouh {
    public final CharSequence a;
    public final TextPaint b;
    public final int c;
    public float d = Float.NaN;
    public float e = Float.NaN;
    public BoringLayout.Metrics f;
    public boolean g;
    public CharSequence h;

    public ouh(CharSequence charSequence, TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
    }

    public final BoringLayout.Metrics a() {
        if (!this.g) {
            TextDirectionHeuristic textDirectionHeuristicH = gny.h(this.c);
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.a;
            TextPaint textPaint = this.b;
            this.f = i >= 33 ? q6c.o(charSequence, textPaint, textDirectionHeuristicH) : z0v.D(charSequence, textPaint, textDirectionHeuristicH);
            this.g = true;
        }
        return this.f;
    }

    public final float b() {
        if (!Float.isNaN(this.d)) {
            return this.d;
        }
        BoringLayout.Metrics metricsA = a();
        float fCeil = metricsA != null ? metricsA.width : -1;
        TextPaint textPaint = this.b;
        CharSequence charSequence = this.a;
        if (fCeil < 0.0f) {
            CharSequence charSequenceM = this.h;
            if (charSequenceM == null) {
                charSequenceM = p510.M(charSequence);
                this.h = charSequenceM;
            }
            int length = charSequenceM.length();
            CharSequence charSequenceM2 = this.h;
            if (charSequenceM2 == null) {
                charSequenceM2 = p510.M(charSequence);
                this.h = charSequenceM2;
            }
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequenceM2, 0, length, textPaint));
        }
        if (p510.L(fCeil, charSequence, textPaint)) {
            fCeil += 0.5f;
        }
        this.d = fCeil;
        return fCeil;
    }
}

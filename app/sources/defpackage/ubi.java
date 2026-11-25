package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ubi implements LineHeightSpan {
    public final float b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final float f;
    public final int g;
    public int h = Level.ALL_INT;
    public int i = Level.ALL_INT;
    public int j = Level.ALL_INT;
    public int k = Level.ALL_INT;
    public int l;
    public int m;

    public ubi(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.b = f;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = f2;
        this.g = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            hmg.c("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        double dCeil;
        if (doj.H(fontMetricsInt) <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.c;
        int i5 = this.g;
        boolean z3 = this.e;
        boolean z4 = this.d;
        if (z && z2 && z4 && z3 && !rbi.b(i5, 2)) {
            return;
        }
        if (this.h == Integer.MIN_VALUE) {
            int iH = doj.H(fontMetricsInt);
            int iCeil = (int) Math.ceil(this.b);
            int i6 = iCeil - iH;
            if (!rbi.b(i5, 1) || i6 > 0) {
                float fAbs = this.f;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / doj.H(fontMetricsInt);
                }
                if (i6 <= 0) {
                    dCeil = Math.ceil(i6 * fAbs);
                } else {
                    dCeil = Math.ceil((1.0f - fAbs) * i6);
                }
                int i7 = fontMetricsInt.descent + ((int) dCeil);
                this.j = i7;
                this.i = i7 - iCeil;
                if (rbi.b(i5, 0) || i6 >= 0) {
                    int i8 = z4 ? fontMetricsInt.ascent : this.i;
                    this.h = i8;
                    int i9 = z3 ? fontMetricsInt.descent : this.j;
                    this.k = i9;
                    this.l = fontMetricsInt.ascent - i8;
                    this.m = i9 - fontMetricsInt.descent;
                } else if (rbi.b(i5, 2)) {
                    int i10 = fontMetricsInt.ascent;
                    int i11 = this.i;
                    this.h = z4 ? Math.max(i10, i11) : Math.min(i10, i11);
                    int i12 = fontMetricsInt.descent;
                    int i13 = this.j;
                    this.k = z3 ? Math.min(i12, i13) : Math.max(i12, i13);
                    this.l = 0;
                    this.m = 0;
                }
            } else {
                int i14 = fontMetricsInt.ascent;
                this.i = i14;
                int i15 = fontMetricsInt.descent;
                this.j = i15;
                this.h = i14;
                this.k = i15;
                this.l = 0;
                this.m = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.h : this.i;
        fontMetricsInt.descent = z2 ? this.k : this.j;
    }
}

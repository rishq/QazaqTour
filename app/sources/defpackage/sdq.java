package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sdq extends ReplacementSpan {
    public final float b;
    public final int c;
    public final float d;
    public final int e;
    public final float f;
    public final float g;
    public final int h;
    public Paint.FontMetricsInt i;
    public int j;
    public int k;
    public boolean l;

    public sdq(float f, int i, float f2, int i2, j39 j39Var, int i3) {
        float fR = i == 0 ? j39Var.R(roy.l(4294967296L, f)) : 0.0f;
        float fR2 = i2 == 0 ? j39Var.R(roy.l(4294967296L, f2)) : 0.0f;
        this.b = f;
        this.c = i;
        this.d = f2;
        this.e = i2;
        this.f = fR;
        this.g = fR2;
        this.h = i3;
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.i;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        Intrinsics.l("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.l) {
            hmg.c("PlaceholderSpan is not laid out yet.");
        }
        return this.k;
    }

    public final int c() {
        if (!this.l) {
            hmg.c("PlaceholderSpan is not laid out yet.");
        }
        return this.j;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        float f2;
        this.l = true;
        float textSize = paint.getTextSize();
        this.i = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            hmg.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i3 = this.c;
        if (i3 == 0) {
            f = this.f;
        } else {
            if (i3 != 1) {
                hmg.b("Unsupported unit.");
                lr6.f();
                return 0;
            }
            f = this.b * textSize;
        }
        this.j = l3j.A(f);
        int i4 = this.e;
        if (i4 == 0) {
            f2 = this.g;
        } else {
            if (i4 != 1) {
                hmg.b("Unsupported unit.");
                lr6.f();
                return 0;
            }
            f2 = this.d * textSize;
        }
        this.k = l3j.A(f2);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.h) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                    }
                    break;
                case 1:
                case 4:
                    if (b() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                        fontMetricsInt.descent = b() + fontMetricsInt.ascent;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = b() + iB;
                    }
                    break;
                default:
                    hmg.a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return c();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}

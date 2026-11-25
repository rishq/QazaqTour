package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gny {
    public static final ThreadLocal a = new ThreadLocal();
    public static final long b = a(0, 0);

    public static final long a(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final Paint.FontMetricsInt b(bny bnyVar, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, ubi[] ubiVarArr) {
        boolean z;
        boolean z2;
        boolean z3;
        int i = bnyVar.g - 1;
        Layout layout = bnyVar.f;
        if (layout.getLineStart(i) != layout.getLineEnd(i) || ubiVarArr == null || ubiVarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        ubi ubiVar = (ubi) w52.w(ubiVarArr);
        int length = spannableString.length();
        if (i == 0 || !(z3 = ubiVar.e)) {
            z = ubiVar.e;
            z2 = z;
        } else {
            z2 = z3;
            z = false;
        }
        spannableString.setSpan(new ubi(ubiVar.b, length, z, z2, ubiVar.f, ubiVar.g), 0, spannableString.length(), 33);
        StaticLayout staticLayoutQ = vbh.q(spannableString, textPaint, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, fuh.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, bnyVar.c, 0, 0, 0, 0);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutQ.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutQ.getLineDescent(0);
        fontMetricsInt.top = staticLayoutQ.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutQ.getLineBottom(0);
        return fontMetricsInt;
    }

    public static final long c(ubi[] ubiVarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (ubi ubiVar : ubiVarArr) {
            int i = ubiVar.l;
            if (i < 0) {
                iMax = Math.max(iMax, Math.abs(i));
            }
            int i2 = ubiVar.m;
            if (i2 < 0) {
                iMax2 = Math.max(iMax, Math.abs(i2));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? b : a(iMax, iMax2);
    }

    public static final ubi[] d(bny bnyVar) {
        Layout layout = bnyVar.f;
        if (!(layout.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = layout.getText();
        text.getClass();
        if (!mbj.e0((Spanned) text, ubi.class) && layout.getText().length() > 0) {
            return null;
        }
        CharSequence text2 = layout.getText();
        text2.getClass();
        return (ubi[]) ((Spanned) text2).getSpans(0, layout.getText().length(), ubi.class);
    }

    public static final long e(bny bnyVar) {
        boolean zQ;
        boolean z = bnyVar.c;
        int i = bnyVar.g;
        Layout layout = bnyVar.f;
        if (!z) {
            if (bnyVar.l) {
                layout.getClass();
                zQ = Build.VERSION.SDK_INT >= 33 ? q6c.p((BoringLayout) layout) : false;
            } else {
                layout.getClass();
                zQ = Build.VERSION.SDK_INT >= 33 ? q6c.q((StaticLayout) layout) : true;
            }
            if (!zQ) {
                TextPaint paint = layout.getPaint();
                CharSequence text = layout.getText();
                Rect rectA = zti.A(paint, text, layout.getLineStart(0), layout.getLineEnd(0));
                int lineAscent = layout.getLineAscent(0);
                int i2 = rectA.top;
                int topPadding = i2 < lineAscent ? lineAscent - i2 : layout.getTopPadding();
                if (i != 1) {
                    int i3 = i - 1;
                    rectA = zti.A(paint, text, layout.getLineStart(i3), layout.getLineEnd(i3));
                }
                int lineDescent = layout.getLineDescent(i - 1);
                int i4 = rectA.bottom;
                int bottomPadding = i4 > lineDescent ? i4 - lineDescent : layout.getBottomPadding();
                if (topPadding != 0 || bottomPadding != 0) {
                    return a(topPadding, bottomPadding);
                }
            }
        }
        return b;
    }

    public static final /* synthetic */ long f() {
        return b;
    }

    public static final ThreadLocal g() {
        return a;
    }

    public static final TextDirectionHeuristic h(int i) {
        if (i == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i != 4) {
            return i != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }

    public static final boolean i(Layout layout, int i) {
        return layout.getEllipsisCount(i) > 0;
    }
}

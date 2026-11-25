package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.text.SpannableStringBuilder;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a050 {
    public static boolean b(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null && display.isHdr()) {
            for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void d(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public q460 a(x460 x460Var) {
        return (q460) n460.d.getAndSet(x460Var, q460.d);
    }

    public w460 c(x460 x460Var) {
        return (w460) n460.c.getAndSet(x460Var, w460.c);
    }

    public void e(w460 w460Var, w460 w460Var2) {
        n460.b.lazySet(w460Var, w460Var2);
    }

    public void f(w460 w460Var, Thread thread) {
        n460.a.lazySet(w460Var, thread);
    }

    public boolean g(x460 x460Var, q460 q460Var, q460 q460Var2) {
        return i150.b(n460.d, x460Var, q460Var, q460Var2);
    }

    public boolean h(x460 x460Var, Object obj, Object obj2) {
        return i150.b(n460.e, x460Var, obj, obj2);
    }

    public boolean i(x460 x460Var, w460 w460Var, w460 w460Var2) {
        return i150.b(n460.c, x460Var, w460Var, w460Var2);
    }
}

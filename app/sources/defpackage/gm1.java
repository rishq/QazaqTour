package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gm1 extends isg {
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ WeakReference m;
    public final /* synthetic */ lm1 n;

    public gm1(lm1 lm1Var, int i, int i2, WeakReference weakReference) {
        this.n = lm1Var;
        this.k = i;
        this.l = i2;
        this.m = weakReference;
    }

    @Override // defpackage.isg
    public final void R(Typeface typeface) {
        byte b = 0;
        int i = this.k;
        if (i != -1) {
            typeface = km1.a(typeface, i, (this.l & 2) != 0);
        }
        lm1 lm1Var = this.n;
        if (lm1Var.m) {
            lm1Var.l = typeface;
            TextView textView = (TextView) this.m.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = lm1Var.j;
                if (zIsAttachedToWindow) {
                    textView.post(new hm1(textView, typeface, i2, b));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }
}

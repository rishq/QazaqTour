package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cky {
    public float c;
    public final WeakReference e;
    public hiy f;
    public final TextPaint a = new TextPaint(1);
    public final al4 b = new al4(this, 1);
    public boolean d = true;

    public cky(bky bkyVar) {
        this.e = new WeakReference(null);
        this.e = new WeakReference(bkyVar);
    }

    public final hiy a() {
        return this.f;
    }

    public final TextPaint b() {
        return this.a;
    }

    public final float c(String str) {
        if (!this.d) {
            return this.c;
        }
        float fMeasureText = str == null ? 0.0f : this.a.measureText((CharSequence) str, 0, str.length());
        this.c = fMeasureText;
        this.d = false;
        return fMeasureText;
    }

    public final void d(hiy hiyVar, Context context) {
        if (this.f != hiyVar) {
            this.f = hiyVar;
            WeakReference weakReference = this.e;
            if (hiyVar != null) {
                TextPaint textPaint = this.a;
                al4 al4Var = this.b;
                hiyVar.f(context, textPaint, al4Var);
                bky bkyVar = (bky) weakReference.get();
                if (bkyVar != null) {
                    textPaint.drawableState = bkyVar.getState();
                }
                hiyVar.e(context, textPaint, al4Var);
                this.d = true;
            }
            bky bkyVar2 = (bky) weakReference.get();
            if (bkyVar2 != null) {
                bkyVar2.a();
                bkyVar2.onStateChange(bkyVar2.getState());
            }
        }
    }

    public final void e() {
        this.d = true;
    }
}

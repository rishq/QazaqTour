package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gxq implements ViewTreeObserver.OnPreDrawListener {
    public final Handler b = new Handler(Looper.getMainLooper());
    public final AtomicReference c;
    public final cp1 d;
    public final cp1 e;

    public gxq(View view, cp1 cp1Var, cp1 cp1Var2) {
        this.c = new AtomicReference(view);
        this.d = cp1Var;
        this.e = cp1Var2;
    }

    public static void a(View view, cp1 cp1Var, cp1 cp1Var2) {
        view.getViewTreeObserver().addOnPreDrawListener(new gxq(view, cp1Var, cp1Var2));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = (View) this.c.getAndSet(null);
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        cp1 cp1Var = this.d;
        Handler handler = this.b;
        handler.post(cp1Var);
        handler.postAtFrontOfQueue(this.e);
        return true;
    }
}

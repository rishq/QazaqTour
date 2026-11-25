package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u4d implements ViewTreeObserver.OnDrawListener {
    public final View b;
    public final zpc c;
    public final Handler d = new Handler(Looper.getMainLooper());
    public boolean e;

    public u4d(View view, zpc zpcVar) {
        this.b = view;
        this.c = zpcVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c.invoke();
        this.d.post(new ig5((Object) this, (byte) 28));
    }
}

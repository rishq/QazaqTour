package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f1r extends hw7 {
    public static final Handler d = new Handler(Looper.getMainLooper(), new f73((byte) 1));
    public final m7t c;

    public f1r(m7t m7tVar) {
        this.c = m7tVar;
    }

    @Override // defpackage.ydy
    public final void d(Object obj, np00 np00Var) {
        o6t o6tVar = this.b;
        if (o6tVar == null || !o6tVar.b()) {
            return;
        }
        d.obtainMessage(1, this).sendToTarget();
    }

    @Override // defpackage.ydy
    public final void e(Drawable drawable) {
    }
}

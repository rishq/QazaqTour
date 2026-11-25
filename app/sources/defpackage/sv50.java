package defpackage;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sv50 {
    public final Context a;
    public final Looper b;

    public sv50(Context context, Looper looper) {
        this.a = context;
        this.b = looper;
    }

    public final void a(String str) {
        wv50 wv50VarZ = xv50.z();
        String packageName = this.a.getPackageName();
        wv50VarZ.d();
        xv50.A((xv50) wv50VarZ.c, packageName);
        wv50VarZ.d();
        xv50.C((xv50) wv50VarZ.c);
        uv50 uv50VarZ = vv50.z();
        uv50VarZ.d();
        vv50.A((vv50) uv50VarZ.c, str);
        uv50VarZ.d();
        vv50.B((vv50) uv50VarZ.c);
        wv50VarZ.d();
        xv50.B((xv50) wv50VarZ.c, (vv50) uv50VarZ.c());
        mq20 mq20Var = new mq20(this.a, this.b, (xv50) wv50VarZ.c());
        synchronized (mq20Var.f) {
            try {
                if (!mq20Var.b) {
                    mq20Var.b = true;
                    ((bw50) mq20Var.d).checkAvailabilityAndConnect();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

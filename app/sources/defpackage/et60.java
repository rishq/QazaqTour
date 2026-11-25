package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class et60 {
    public final ct60 a;
    public byte b;
    public Object c;
    public final Looper d;
    public boolean e;

    public et60(gr60 gr60Var, gm60 gm60Var, Looper looper) {
        this.a = gm60Var;
        this.d = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }
}

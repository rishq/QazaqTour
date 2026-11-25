package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ba30 {
    public static final String e = tgj.f("WorkTimer");
    public final un8 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    public ba30(un8 un8Var) {
        this.a = un8Var;
    }

    public final void a(r830 r830Var) {
        synchronized (this.d) {
            try {
                if (((aa30) this.b.remove(r830Var)) != null) {
                    tgj.d().a(e, "Stopping timer for " + r830Var);
                    this.c.remove(r830Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

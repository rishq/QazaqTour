package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w4o {
    public static final w4o a = new w4o();
    public static final Set b = w52.a0(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    public static final boolean a() {
        boolean zBooleanValue;
        Set set = qp6.a;
        if (set.contains(w4o.class)) {
            return false;
        }
        try {
            if (y8c.f(y8c.a()) || bb20.Z()) {
                return false;
            }
            e0t e0tVar = e0t.b;
            if (set.contains(e0t.class)) {
                zBooleanValue = false;
            } else {
                try {
                    Boolean boolValueOf = e0t.c;
                    if (boolValueOf == null) {
                        boolValueOf = Boolean.valueOf(e0t.b.I(y8c.a()) != null);
                        e0t.c = boolValueOf;
                    }
                    zBooleanValue = boolValueOf.booleanValue();
                } catch (Throwable th) {
                    qp6.a(e0t.class, th);
                    zBooleanValue = false;
                }
            }
            return zBooleanValue;
        } catch (Throwable th2) {
            qp6.a(w4o.class, th2);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    public static final void b(String str, zm1 zm1Var) {
        boolean z;
        boolean z2 = zm1Var.c;
        Set set = qp6.a;
        if (set.contains(w4o.class)) {
            return;
        }
        try {
            w4o w4oVar = a;
            if (set.contains(w4oVar)) {
                return;
            }
            if (z2) {
                try {
                    if (b.contains(zm1Var.e)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th) {
                    qp6.a(w4oVar, th);
                    return;
                }
            } else {
                z = false;
            }
            if (z2 && !z) {
                return;
            }
            y8c.c().execute(new c9i(str, zm1Var, (byte) 18));
        } catch (Throwable th2) {
            qp6.a(w4o.class, th2);
        }
    }

    public static final void c(String str) {
        if (qp6.a.contains(w4o.class)) {
            return;
        }
        try {
            y8c.c().execute(new x8c(y8c.a(), str, (byte) 1));
        } catch (Throwable th) {
            qp6.a(w4o.class, th);
        }
    }
}

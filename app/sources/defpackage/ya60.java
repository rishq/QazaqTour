package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ya60 {
    public static final ya60 b;
    public final HashMap a = new HashMap();

    static {
        a860 a860Var = new a860((byte) 9);
        ya60 ya60Var = new ya60();
        try {
            ya60Var.a(a860Var, va60.class);
            b = ya60Var;
        } catch (GeneralSecurityException e) {
            i1f.n("unexpected error.", e);
        }
    }

    public final synchronized void a(a860 a860Var, Class cls) {
        try {
            a860 a860Var2 = (a860) this.a.get(cls);
            if (a860Var2 != null && !a860Var2.equals(a860Var)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls.toString() + " already inserted");
            }
            this.a.put(cls, a860Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ze50 b(d760 d760Var, Integer num) {
        a860 a860Var;
        a860Var = (a860) this.a.get(d760Var.getClass());
        if (a860Var == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + d760Var.toString() + ": no key creator for this class was registered.");
        }
        return a860Var.a(d760Var, num);
    }
}

package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iar {
    public static final iar b;
    public final m45 a;

    static {
        xs4 xs4Var;
        m45 m45Var = new m45();
        m45Var.b = new Object();
        m45Var.d = dfg.d;
        synchronized (xs4.j) {
            try {
                xs4Var = xs4.k;
                if (xs4Var == null) {
                    xs4Var = new xs4((byte) 1);
                    xs4.k = xs4Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m45Var.e = xs4Var;
        m45Var.h = new HashMap();
        m45Var.i = new HashSet();
        b = new iar(m45Var);
    }

    public iar(m45 m45Var) {
        this.a = m45Var;
    }
}

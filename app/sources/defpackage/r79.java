package defpackage;

import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r79 {
    public static final Set b = luv.b(blh.CLASS);
    public static final Set c = w52.a0(new blh[]{blh.FILE_FACADE, blh.MULTIFILE_CLASS_PART});
    public static final b3l d;
    public static final b3l e;
    public b79 a;

    static {
        new b3l(1, 1, 2);
        d = new b3l(1, 1, 11);
        e = new b3l(1, 1, 13);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public final y79 a(nro nroVar, jos josVar) {
        Pair pairI;
        josVar.getClass();
        k3g k3gVar = josVar.b;
        String[] strArr = (String[]) k3gVar.f;
        if (strArr == null) {
            strArr = (String[]) k3gVar.g;
        }
        if (strArr != null) {
            if (!c.contains((blh) k3gVar.d)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = (String[]) k3gVar.h;
            try {
                if (strArr2 != null) {
                    try {
                        pairI = odh.i(strArr, strArr2);
                        if (pairI != null) {
                            qch qchVar = (qch) pairI.b;
                            bmr bmrVar = (bmr) pairI.c;
                            d(josVar);
                            tch tchVar = new tch(josVar, bmrVar, qchVar, f(josVar), b(josVar));
                            return new y79(nroVar, bmrVar, qchVar, (b3l) k3gVar.e, tchVar, c(), "scope for " + tchVar + " in " + nroVar, bw2.k);
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        throw new IllegalStateException("Could not read data from ".concat(josVar.a()), e2);
                    }
                }
            } catch (Throwable th) {
                c().c.getClass();
                if (((b3l) k3gVar.e).b(e())) {
                    throw th;
                }
                pairI = null;
            }
        }
        return null;
    }

    public final o79 b(jos josVar) {
        c().c.getClass();
        int i = josVar.b.c;
        return ((i & 16) == 0 || (i & 32) != 0) ? o79.STABLE : o79.UNSTABLE;
    }

    public final b79 c() {
        b79 b79Var = this.a;
        if (b79Var != null) {
            return b79Var;
        }
        Intrinsics.l("components");
        throw null;
    }

    public final big d(jos josVar) {
        c().c.getClass();
        if (((b3l) josVar.b.e).b(e())) {
            return null;
        }
        b3l b3lVar = (b3l) josVar.b.e;
        return new big(b3lVar, b3l.g, e(), e().d(b3lVar.c()), josVar.a());
    }

    public final b3l e() {
        c().c.getClass();
        return b3l.g;
    }

    public final boolean f(jos josVar) {
        c().c.getClass();
        c().c.getClass();
        return (josVar.b.c & 2) != 0 && ((b3l) josVar.b.e).equals(d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public final an4 g(jos josVar) {
        String[] strArr;
        Pair pairF;
        k3g k3gVar = josVar.b;
        String[] strArr2 = (String[]) k3gVar.f;
        if (strArr2 == null) {
            strArr2 = (String[]) k3gVar.g;
        }
        if (strArr2 == null) {
            strArr2 = null;
        } else if (!b.contains((blh) k3gVar.d)) {
            strArr2 = null;
        }
        if (strArr2 != null && (strArr = (String[]) k3gVar.h) != null) {
            try {
                try {
                    pairF = odh.f(strArr2, strArr);
                } catch (InvalidProtocolBufferException e2) {
                    throw new IllegalStateException("Could not read data from ".concat(josVar.a()), e2);
                }
            } catch (Throwable th) {
                c().c.getClass();
                if (((b3l) k3gVar.e).b(e())) {
                    throw th;
                }
                pairF = null;
            }
            if (pairF != null) {
                qch qchVar = (qch) pairF.b;
                flr flrVar = (flr) pairF.c;
                d(josVar);
                return new an4(qchVar, flrVar, (b3l) k3gVar.e, new olh(josVar, new ixq(f(josVar)), b(josVar)));
            }
        }
        return null;
    }
}

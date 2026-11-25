package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class h310 {
    public static final bh1 a;
    public static final bh1 b;

    static {
        evd evdVar = bbh.q;
        evdVar.getClass();
        a = new bh1(evdVar);
        evd evdVar2 = bbh.r;
        evdVar2.getClass();
        b = new bh1(evdVar2);
    }

    public static final zg1 a(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? new bh1(CollectionsKt.M0(arrayList), (byte) 1) : (zg1) CollectionsKt.x0(arrayList);
        }
        k530.f("At least one Annotations object expected");
        return null;
    }

    public static final x9l b(do4 do4Var, c7h c7hVar, x210 x210Var) {
        if (x2j.f0(x210Var) && (do4Var instanceof x9l)) {
            if (c7hVar.b == agl.READ_ONLY && x210Var == x210.FLEXIBLE_LOWER) {
                x9l x9lVar = (x9l) do4Var;
                String str = v6h.a;
                fvd fvdVarF = w69.f(x9lVar);
                HashMap map = v6h.j;
                if (map.containsKey(fvdVarF)) {
                    evd evdVar = (evd) map.get(w69.f(x9lVar));
                    if (evdVar == null) {
                        i1f.w("Given class ", x9lVar, " is not a mutable collection");
                        return null;
                    }
                    x9l x9lVarJ = y69.i(x9lVar).d().j(evdVar);
                    x9lVarJ.getClass();
                    return x9lVarJ;
                }
            }
            if (c7hVar.b == agl.MUTABLE && x210Var == x210.FLEXIBLE_UPPER) {
                x9l x9lVar2 = (x9l) do4Var;
                String str2 = v6h.a;
                if (v6h.k.containsKey(w69.f(x9lVar2))) {
                    return ofj.w(x9lVar2);
                }
            }
        }
        return null;
    }

    public static final Boolean d(c7h c7hVar, x210 x210Var) {
        if (!x2j.f0(x210Var)) {
            return null;
        }
        uen uenVar = c7hVar.a;
        int i = uenVar == null ? -1 : g310.a[uenVar.ordinal()];
        if (i == 1) {
            return Boolean.TRUE;
        }
        if (i != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static final bh1 e() {
        return a;
    }
}

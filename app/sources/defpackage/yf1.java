package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yf1 {
    public static final Pair a;

    static {
        y9a y9aVar = y9a.b;
        a = new Pair(y9aVar, y9aVar);
    }

    public static final void a(vf1 vf1Var, List list, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1794596951);
        int i2 = (i & 6) == 0 ? (wceVar.h(vf1Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(list) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                uf1 uf1Var = (uf1) list.get(i3);
                y3e y3eVar = (y3e) uf1Var.a;
                int i4 = uf1Var.b;
                int i5 = uf1Var.c;
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = xx.f;
                    wceVar.R0(objO0);
                }
                mok mokVar = (mok) objO0;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, l7l.b);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVar, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                y3eVar.invoke(vf1Var.subSequence(i4, i5).c, wceVar, 0);
                wceVar.w(true);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(vf1Var, list, i, (byte) 4);
        }
    }

    public static final boolean b(vf1 vf1Var) {
        int length = vf1Var.c.length();
        List list = vf1Var.b;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                uf1 uf1Var = (uf1) list.get(i);
                if ((uf1Var.a instanceof zcx) && Intrinsics.f("androidx.compose.foundation.text.inlineContent", uf1Var.d) && wf1.b(0, length, uf1Var.b, uf1Var.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0 */
    public static final Pair c(vf1 vf1Var, Map map) {
        ?? arrayList;
        if (map == null || map.isEmpty()) {
            return a;
        }
        int length = vf1Var.c.length();
        List list = vf1Var.b;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                uf1 uf1Var = (uf1) list.get(i);
                Object obj = uf1Var.a;
                int i2 = uf1Var.c;
                int i3 = uf1Var.b;
                String str = uf1Var.d;
                if ((obj instanceof zcx) && "androidx.compose.foundation.text.inlineContent".equals(str) && wf1.b(0, length, i3, i2)) {
                    Object obj2 = uf1Var.a;
                    obj2.getClass();
                    arrayList.add(new uf1(i3, i2, ((zcx) obj2).a, str));
                }
            }
        } else {
            arrayList = y9a.b;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size2 = ((Collection) arrayList).size();
        for (int i4 = 0; i4 < size2; i4++) {
            uf1 uf1Var2 = (uf1) arrayList.get(i4);
            Object obj3 = uf1Var2.a;
            int i5 = uf1Var2.c;
            int i6 = uf1Var2.b;
            pmg pmgVar = (pmg) map.get(obj3);
            if (pmgVar != null) {
                arrayList2.add(new uf1(i6, i5, pmgVar.a));
                arrayList3.add(new uf1(i6, i5, tb20.d));
            }
        }
        return new Pair(arrayList2, arrayList3);
    }
}

package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nv00 implements a4e {
    public final /* synthetic */ List b;
    public final /* synthetic */ vt00 c;
    public final /* synthetic */ Set d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ Set f;
    public final /* synthetic */ qt00 g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ Function1 j;

    public nv00(List list, vt00 vt00Var, Set set, Map map, Set set2, qt00 qt00Var, Function1 function1, Function1 function2, Function1 function3) {
        this.b = list;
        this.c = vt00Var;
        this.d = set;
        this.e = map;
        this.f = set2;
        this.g = qt00Var;
        this.h = function1;
        this.i = function2;
        this.j = function3;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        exh exhVar = (exh) obj;
        int iIntValue = ((Number) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            gv00 gv00Var = (gv00) this.b.get(iIntValue);
            wceVar.F0(733356171);
            ghj.C(gv00Var, iIntValue == 0 && Intrinsics.f(this.c, rt00.a), this.d, this.e, this.f, this.g, this.h, this.i, this.j, wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}

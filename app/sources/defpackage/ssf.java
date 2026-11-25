package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ssf implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ b4e d;
    public final /* synthetic */ boolean e;

    public ssf(List list, boolean z, Function1 function1) {
        this.b = (byte) 0;
        this.c = list;
        this.e = z;
        this.d = function1;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        boolean z = this.e;
        b4e b4eVar = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                Function1 function1 = (Function1) b4eVar;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    rsf rsfVar = (rsf) list.get(iIntValue);
                    wceVar.F0(42419445);
                    boolean zH = wceVar.h(function1) | wceVar.h(rsfVar);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new x5(function1, rsfVar, (byte) 26);
                        wceVar.R0(objO0);
                    }
                    fos.k(rsfVar, this.e, (Function0) objO0, null, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                Function1 function2 = (Function1) b4eVar;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(exhVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    vyv vyvVar = (vyv) list.get(iIntValue3);
                    wceVar2.F0(-1418676971);
                    bpy bpyVar = vyvVar.b;
                    if (!z) {
                        bpyVar = null;
                    }
                    boolean zH2 = wceVar2.h(function2) | wceVar2.h(vyvVar);
                    Object objO1 = wceVar2.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new y5h(function2, vyvVar, (byte) 29);
                        wceVar2.R0(objO1);
                    }
                    u2j.q(vyvVar, bpyVar, (Function0) objO1, wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                exh exhVar3 = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((wce) rk5Var3).h(exhVar3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((wce) rk5Var3).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(i3 & 1, (i3 & 147) != 146)) {
                    n6z n6zVar = (n6z) list.get(iIntValue5);
                    wceVar3.F0(414222196);
                    si3.q(n6zVar.d, o2o.l, szr.K(-1448424434, wceVar3, new clp(n6zVar, (Function2) b4eVar, iIntValue5, z)), wceVar3, 432);
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ssf(List list, b4e b4eVar, boolean z, byte b) {
        this.b = b;
        this.c = list;
        this.d = b4eVar;
        this.e = z;
    }
}

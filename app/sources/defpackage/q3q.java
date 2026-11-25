package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q3q implements a4e {
    public final /* synthetic */ List b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ wyp d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ wyp f;

    public q3q(List list, Set set, wyp wypVar, boolean z, wyp wypVar2) {
        this.b = list;
        this.c = set;
        this.d = wypVar;
        this.e = z;
        this.f = wypVar2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        Function0 function0;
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
            o4q o4qVar = (o4q) this.b.get(iIntValue);
            wceVar.F0(1647904552);
            boolean zContains = this.c.contains(Long.valueOf(o4qVar.a));
            pk5 pk5Var = qk5.a;
            if (zContains) {
                wceVar.F0(1648097712);
                wyp wypVar = this.d;
                boolean zH = wceVar.h(wypVar) | wceVar.h(o4qVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new y5h(wypVar, o4qVar, (byte) 20);
                    wceVar.R0(objO0);
                }
                function0 = (Function0) objO0;
                wceVar.w(false);
            } else {
                wceVar.F0(1648124960);
                wceVar.w(false);
                function0 = null;
            }
            Function0 function1 = function0;
            wyp wypVar2 = this.f;
            boolean zH2 = wceVar.h(wypVar2) | wceVar.h(o4qVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new y5h(wypVar2, o4qVar, (byte) 21);
                wceVar.R0(objO1);
            }
            aij.d(o4qVar, function1, this.e, (Function0) objO1, null, wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class clp implements Function2 {
    public final /* synthetic */ n6z b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;

    public clp(n6z n6zVar, Function2 function2, int i, boolean z) {
        this.b = n6zVar;
        this.c = function2;
        this.d = i;
        this.e = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Number) obj2).intValue();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
            n6z n6zVar = this.b;
            String str = n6zVar.c;
            String str2 = n6zVar.d;
            Function2 function2 = this.c;
            boolean zH = wceVar.h(function2) | wceVar.j(n6zVar);
            int i = this.d;
            boolean zF = zH | wceVar.f(i);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                objO0 = new y5(function2, n6zVar, i, (byte) 4);
                wceVar.R0(objO0);
            }
            bti.y(0, wceVar, null, str, str2, (Function0) objO0, this.e);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}

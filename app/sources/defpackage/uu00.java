package defpackage;

import java.time.Month;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uu00 implements a4e {
    public final /* synthetic */ List b;
    public final /* synthetic */ euy c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ int e;

    public uu00(List list, euy euyVar, Function1 function1, int i) {
        this.b = list;
        this.c = euyVar;
        this.d = function1;
        this.e = i;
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
            Month month = (Month) this.b.get(iIntValue);
            wceVar.F0(-281936717);
            euy euyVar = this.c;
            boolean z = month == (euyVar != null ? euyVar.a : null);
            Function1 function1 = this.d;
            boolean zH = wceVar.h(function1) | wceVar.f(month.ordinal());
            int i2 = this.e;
            boolean zF = zH | wceVar.f(i2);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                objO0 = new y5(month, i2, function1, (byte) 6);
                wceVar.R0(objO0);
            }
            qej.g(month, z, (Function0) objO0, null, wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}

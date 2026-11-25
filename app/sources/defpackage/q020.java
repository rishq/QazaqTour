package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q020 implements a4e {
    public final /* synthetic */ List b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ Function2 d;
    public final /* synthetic */ float e;
    public final /* synthetic */ tfg f;
    public final /* synthetic */ Function2 g;

    public q020(List list, Function2 function2, Function2 function3, float f, tfg tfgVar, Function2 function4) {
        this.b = list;
        this.c = function2;
        this.d = function3;
        this.e = f;
        this.f = tfgVar;
        this.g = function4;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        exh exhVar = (exh) obj;
        int iIntValue = ((Number) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        byte b = 2;
        if ((iIntValue2 & 6) == 0) {
            i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        boolean z = true;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            nhi nhiVar = (nhi) this.b.get(iIntValue);
            wceVar.F0(1260521577);
            Function2 function2 = this.c;
            boolean zH = wceVar.h(function2) | wceVar.h(nhiVar);
            int i2 = (i & SyslogConstants.LOG_ALERT) ^ 48;
            boolean z2 = zH | ((i2 > 32 && wceVar.f(iIntValue)) || (i & 48) == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new p020(function2, nhiVar, iIntValue, (byte) 0);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            Function2 function3 = this.d;
            boolean zH2 = wceVar.h(function3) | wceVar.h(nhiVar) | ((i2 > 32 && wceVar.f(iIntValue)) || (i & 48) == 32);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new p020(function3, nhiVar, iIntValue, (byte) 1);
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            o7l o7lVarR = phw.r(l7l.b, this.e);
            Function2 function4 = this.g;
            boolean zH3 = wceVar.h(function4) | wceVar.h(nhiVar);
            if ((i2 <= 32 || !wceVar.f(iIntValue)) && (i & 48) != 32) {
                z = false;
            }
            boolean z3 = zH3 | z;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new p020(function4, nhiVar, iIntValue, (byte) 2);
                wceVar.R0(objO2);
            }
            Function0 function5 = (Function0) objO2;
            o7lVarR.getClass();
            function5.getClass();
            c5q.o(nhiVar, function0, function1, e78.p(o7lVarR, new l3h(100, this.f, new qk(function5, (byte) 20), true, new hpg(b))), wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}

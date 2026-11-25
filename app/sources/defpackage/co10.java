package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class co10 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ List c;
    public final /* synthetic */ vhi d;

    public /* synthetic */ co10(List list, vhi vhiVar) {
        this.c = list;
        this.d = vhiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        vhi vhiVar = this.d;
        List<t5b> list = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                jy9 jy9Var = jy9.t;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    p2j.A(new apy("Enable 1 Month Peak Trials"), dqr.FreeTrial1mPeakEnabled, null, wceVar, 48);
                    jy9Var.D(null, null, 0.0f, wceVar, 0, 7);
                    p2j.A(new apy("Show 2PV Debug Toast"), pj10.ShowUpsellDebugToast, null, wceVar, 48);
                    jy9Var.D(null, null, 0.0f, wceVar, 0, 7);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = isg.y(h.b, wceVar);
                        wceVar.R0(objO0);
                    }
                    to6 to6Var = (to6) objO0;
                    for (t5b t5bVar : list) {
                        boolean zJ = wceVar.j(to6Var) | wceVar.j(vhiVar) | wceVar.j(t5bVar);
                        Object objO1 = wceVar.o0();
                        if (zJ || objO1 == pk5Var) {
                            objO1 = new y5z(to6Var, vhiVar, t5bVar, (byte) 11);
                            wceVar.R0(objO1);
                        }
                        Function1 function1 = (Function1) objO1;
                        Object objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new ll10((byte) 6);
                            wceVar.R0(objO2);
                        }
                        Function0 function0 = (Function0) objO2;
                        Object objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new m710((byte) 16);
                            wceVar.R0(objO3);
                        }
                        wce wceVar2 = wceVar;
                        tb20.h(t5bVar, function1, function0, (Function1) objO3, null, wceVar2, 3456, 16);
                        wceVar = wceVar2;
                        jy9Var.D(null, null, 0.0f, wceVar, 0, 7);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                go10.b(list, vhiVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ co10(List list, vhi vhiVar, int i) {
        this.c = list;
        this.d = vhiVar;
    }
}

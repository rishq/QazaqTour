package defpackage;

import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kfm implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function1 f;

    public /* synthetic */ kfm(uhl uhlVar, Function0 function0, Function0 function1, Function1 function2) {
        this.c = uhlVar;
        this.d = function0;
        this.e = function1;
        this.f = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Function1 function1 = this.f;
        uhl uhlVar = this.c;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h7f h7fVar = (h7f) uhlVar.getValue();
                    if (h7fVar == null) {
                        wceVar.F0(-1298398863);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1298398862);
                        boolean zH = wceVar.h(h7fVar) | wceVar.h(function1);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == pk5Var) {
                            objO0 = new nam(h7fVar, function1, (byte) 4);
                            wceVar.R0(objO0);
                        }
                        WeakHashMap weakHashMap = p530.x;
                        k4q.h(h7fVar, this.d, (Function0) objO0, this.e, p45.j0(l7l.b, wsy.a(wceVar).e), wceVar, 0);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    kif kifVar = (kif) wceVar2.n(lm5.l);
                    Unit unit = Unit.a;
                    boolean zJ = wceVar2.j(kifVar);
                    Object objO1 = wceVar2.o0();
                    Continuation continuation = null;
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new q1d(kifVar, continuation, (byte) 26);
                        wceVar2.R0(objO1);
                    }
                    isg.k(wceVar2, unit, (Function2) objO1);
                    dhm dhmVar = (dhm) uhlVar.getValue();
                    if (dhmVar == null) {
                        wceVar2.F0(1097959489);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1097959490);
                        Function0 function0 = this.d;
                        boolean zH2 = wceVar2.h(function0);
                        Object objO2 = wceVar2.o0();
                        if (zH2 || objO2 == pk5Var) {
                            objO2 = new mc5(function0, null, (byte) 11);
                            wceVar2.R0(objO2);
                        }
                        isg.k(wceVar2, unit, (Function2) objO2);
                        boolean zH3 = wceVar2.h(function1);
                        Object objO3 = wceVar2.o0();
                        if (zH3 || objO3 == pk5Var) {
                            objO3 = new qhm(function1, (byte) 2);
                            wceVar2.R0(objO3);
                        }
                        f6j.e(dhmVar, this.e, (Function0) objO3, wceVar2, 0);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kfm(uhl uhlVar, Function0 function0, Function1 function1, Function0 function2) {
        this.c = uhlVar;
        this.d = function0;
        this.f = function1;
        this.e = function2;
    }
}

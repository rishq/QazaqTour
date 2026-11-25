package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ezm implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ e0n c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ ezm(e0n e0nVar, Function1 function1) {
        this.c = e0nVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        e0n e0nVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean z = e0nVar.b;
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new g5m(function1, (byte) 15);
                        wceVar.R0(objO0);
                    }
                    Function1 function2 = (Function1) objO0;
                    long j = e0nVar.c;
                    boolean zH2 = wceVar.h(function1);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new g5m(function1, (byte) 16);
                        wceVar.R0(objO1);
                    }
                    Function1 function3 = (Function1) objO1;
                    List list = e0nVar.d;
                    boolean zH3 = wceVar.h(function1);
                    Object objO2 = wceVar.o0();
                    if (zH3 || objO2 == pk5Var) {
                        objO2 = new g5m(function1, (byte) 17);
                        wceVar.R0(objO2);
                    }
                    Function1 function4 = (Function1) objO2;
                    boolean zH4 = wceVar.h(function1);
                    Object objO3 = wceVar.o0();
                    if (zH4 || objO3 == pk5Var) {
                        objO3 = new qhm(function1, (byte) 21);
                        wceVar.R0(objO3);
                    }
                    uf30.e(z, function2, j, function3, list, function4, (Function0) objO3, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                fzm.d(e0nVar, function1, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ezm(e0n e0nVar, Function1 function1, int i) {
        this.c = e0nVar;
        this.d = function1;
    }
}

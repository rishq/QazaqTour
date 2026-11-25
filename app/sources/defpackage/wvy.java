package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wvy implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ um10 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ wvy(um10 um10Var, Function1 function1) {
        this.c = um10Var;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        um10 um10Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    kl10 kl10Var = um10Var.e;
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new vlx(function1, (byte) 19);
                        wceVar.R0(objO0);
                    }
                    xvy.b(kl10Var, (Function0) objO0, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                xvy.c(um10Var, function1, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wvy(um10 um10Var, Function1 function1, int i) {
        this.c = um10Var;
        this.d = function1;
    }
}

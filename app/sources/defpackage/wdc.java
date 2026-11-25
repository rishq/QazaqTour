package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wdc implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ gh5 e;

    public /* synthetic */ wdc(Function1 function1, int i, gh5 gh5Var) {
        this.c = function1;
        this.d = i;
        this.e = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.e;
        int i = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hj30.C(function1, gh5Var, (rk5) obj, p45.i0(1 | i));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                        wceVar.F0(-1228818911);
                        nw4.e(null, false, 0.0f, 0L, 0L, wceVar, 0, 31);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1228752602);
                        wceVar.w(false);
                    }
                    gh5Var.invoke(Integer.valueOf(i), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wdc(Function1 function1, gh5 gh5Var, int i) {
        this.c = function1;
        this.e = gh5Var;
        this.d = i;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qow implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ gh5 d;

    public /* synthetic */ qow(gh5 gh5Var, Function2 function2, int i) {
        this.b = (byte) 2;
        this.d = gh5Var;
        this.c = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object[] objArr = 0;
        gh5 gh5Var = this.d;
        Function2 function2 = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (function2 == null) {
                    wceVar.F0(1845819398);
                    u2j.w(gh5Var, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1845823628);
                    u2j.g(gh5Var, function2, wceVar, 0);
                    wceVar.w(false);
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wmy.a(((q510) wceVar2.n(r510.b)).j, szr.K(1789628237, wceVar2, new qow(function2, gh5Var, (byte) (objArr == true ? 1 : 0))), wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                num.getClass();
                u2j.g(gh5Var, function2, rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue3 = num.intValue();
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bx9 bx9Var = ka6.a;
                    long j = ((vz4) wceVar3.n(wa6.a)).a;
                    isg.b(bx9Var.a(Float.valueOf((!((t05) wceVar3.n(u05.a)).g() ? ((double) uq50.R(j)) < 0.5d : ((double) uq50.R(j)) > 0.5d) ? 0.87f : 1.0f)), szr.K(1236486620, wceVar3, new qow(function2, gh5Var, b2)), wceVar3, 56);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ qow(Function2 function2, gh5 gh5Var, byte b) {
        this.b = b;
        this.c = function2;
        this.d = gh5Var;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hqc implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ hqc(Function0 function0, Function0 function1) {
        this.b = (byte) 1;
        this.c = function0;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.d;
        Function0 function1 = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                u84.n(function1, function0, rk5Var, p45.i0(1));
                break;
            case 1:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    s7j.q(((puq) function1.invoke()).a, ((puq) function1.invoke()).c, psh.Default.getId(), false, null, null, wceVar, 3072, 48);
                    s7j.q(((puq) function0.invoke()).a, ((puq) function0.invoke()).c, osh.Default.getId(), false, null, null, wceVar, 3072, 48);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                num.getClass();
                isi.a(function1, function0, rk5Var, p45.i0(1));
                break;
            case 3:
                num.getClass();
                zfj.g(function1, function0, rk5Var, p45.i0(1));
                break;
            case 4:
                num.getClass();
                wgj.j(function1, function0, rk5Var, p45.i0(1));
                break;
            case 5:
                num.getClass();
                wgj.i(function1, function0, rk5Var, p45.i0(1));
                break;
            case 6:
                num.getClass();
                x9j.o(function1, function0, rk5Var, p45.i0(1));
                break;
            case 7:
                num.getClass();
                mbj.c(function1, function0, rk5Var, p45.i0(49));
                break;
            case 8:
                num.getClass();
                mbj.d(function1, function0, rk5Var, p45.i0(7));
                break;
            case 9:
                num.getClass();
                mbj.g(function1, function0, rk5Var, p45.i0(49));
                break;
            case 10:
                num.getClass();
                aij.g(function1, function0, rk5Var, p45.i0(1));
                break;
            case 11:
                num.getClass();
                r9j.r(function1, function0, rk5Var, p45.i0(1));
                break;
            default:
                num.getClass();
                swi.q(function1, function0, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ hqc(Function0 function0, Function0 function1, int i, byte b) {
        this.b = b;
        this.c = function0;
        this.d = function1;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h37 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ m37 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ h37(m37 m37Var, Function1 function1) {
        this.c = m37Var;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        m37 m37Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                sao.l(m37Var, function1, rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    sao.l(m37Var, function1, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ h37(m37 m37Var, Function1 function1, int i) {
        this.c = m37Var;
        this.d = function1;
    }
}

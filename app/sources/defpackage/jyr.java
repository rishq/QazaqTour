package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jyr implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pr4 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jyr(pr4 pr4Var, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = pr4Var;
        this.d = function1;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.e;
        Function1 function1 = this.d;
        pr4 pr4Var = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                ghj.n(pr4Var, function1, rk5Var, p45.i0(b2 | 1));
                break;
            default:
                ghj.t(pr4Var, function1, rk5Var, p45.i0(b2 | 1));
                break;
        }
        return Unit.a;
    }
}

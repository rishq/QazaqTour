package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jum implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bs c;
    public final /* synthetic */ wr20 d;
    public final /* synthetic */ a9m e;
    public final /* synthetic */ int f;

    public /* synthetic */ jum(bs bsVar, wr20 wr20Var, a9m a9mVar, int i, byte b) {
        this.b = b;
        this.c = bsVar;
        this.d = wr20Var;
        this.e = a9mVar;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        a9m a9mVar = this.e;
        wr20 wr20Var = this.d;
        bs bsVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                thj.e(bsVar, wr20Var, a9mVar, rk5Var, p45.i0(i | 1));
                break;
            default:
                thj.f(bsVar, wr20Var, a9mVar, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}

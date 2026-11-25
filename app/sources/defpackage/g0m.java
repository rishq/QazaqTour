package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0m implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1m c;
    public final /* synthetic */ int d;

    public /* synthetic */ g0m(g1m g1mVar, int i, byte b) {
        this.b = b;
        this.c = g1mVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        g1m g1mVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                zti.j(g1mVar, rk5Var, p45.i0(i | 1));
                break;
            default:
                zti.l(g1mVar, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}

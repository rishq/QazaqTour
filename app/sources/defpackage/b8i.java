package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b8i implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ Function2 d;

    public /* synthetic */ b8i(ycd ycdVar, Function2 function2, int i, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                v5g.j(this.c, this.d, rk5Var, p45.i0(1));
                break;
            default:
                v5g.i(this.c, this.d, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}

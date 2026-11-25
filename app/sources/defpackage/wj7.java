package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wj7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uj7 c;
    public final /* synthetic */ f8x d;

    public /* synthetic */ wj7(uj7 uj7Var, f8x f8xVar, int i, byte b) {
        this.b = b;
        this.c = uj7Var;
        this.d = f8xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                gn1.t(this.c, this.d, rk5Var, p45.i0(1));
                break;
            default:
                gn1.u(this.c, this.d, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}

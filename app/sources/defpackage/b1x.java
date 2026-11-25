package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b1x implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ v1x d;

    public /* synthetic */ b1x(int i, v1x v1xVar, int i2, byte b) {
        this.b = b;
        this.c = i;
        this.d = v1xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                shj.x(this.c, this.d, rk5Var, p45.i0(7));
                break;
            default:
                shj.n(this.c, this.d, rk5Var, p45.i0(7));
                break;
        }
        return Unit.a;
    }
}

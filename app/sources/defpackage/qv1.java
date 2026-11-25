package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class qv1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sv1 c;
    public final /* synthetic */ int d;

    public /* synthetic */ qv1(sv1 sv1Var, int i, byte b) {
        this.b = b;
        this.c = sv1Var;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                si3.s(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 1:
                si3.u(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            default:
                si3.t(this.c, rk5Var, p45.i0(this.d | 1));
                break;
        }
        return Unit.a;
    }
}

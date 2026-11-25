package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f97 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t87 c;
    public final /* synthetic */ int d;

    public /* synthetic */ f97(t87 t87Var, int i, byte b) {
        this.b = b;
        this.c = t87Var;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        t87 t87Var = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                tb20.y(t87Var, rk5Var, p45.i0(i | 1));
                break;
            default:
                tb20.z(t87Var, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}

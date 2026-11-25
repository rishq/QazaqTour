package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g7f implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vie c;

    public /* synthetic */ g7f(vie vieVar, int i, byte b) {
        this.b = b;
        this.c = vieVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        vie vieVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                k4q.e(vieVar, rk5Var, p45.i0(1));
                break;
            case 1:
                iaj.i(vieVar, rk5Var, p45.i0(1));
                break;
            default:
                iaj.s(vieVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}

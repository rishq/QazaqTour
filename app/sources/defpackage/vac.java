package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vac implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ int d;

    public /* synthetic */ vac(int i, tfg tfgVar) {
        this.c = tfgVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        tfg tfgVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wac.a(tfgVar, i, rk5Var, p45.i0(1));
                break;
            default:
                rzi.q(tfgVar, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vac(tfg tfgVar, int i, int i2) {
        this.c = tfgVar;
        this.d = i;
    }
}

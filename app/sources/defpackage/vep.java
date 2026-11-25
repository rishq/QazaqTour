package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vep implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ o7l d;

    public /* synthetic */ vep(tfg tfgVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.d;
        tfg tfgVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                mbj.o(tfgVar, o7lVar, rk5Var, p45.i0(1));
                break;
            case 1:
                mbj.t(tfgVar, o7lVar, rk5Var, p45.i0(1));
                break;
            case 2:
                h1q.m(tfgVar, o7lVar, rk5Var, p45.i0(1));
                break;
            case 3:
                mcj.w(tfgVar, o7lVar, rk5Var, p45.i0(1));
                break;
            default:
                shj.I(tfgVar, o7lVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}

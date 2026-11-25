package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lb30 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ hai d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;

    public /* synthetic */ lb30(tfg tfgVar, hai haiVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = haiVar;
        this.e = o7lVar;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                iaj.O(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            case 1:
                iaj.O(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            case 2:
                qej.H(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            default:
                qej.H(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h90 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ o7l d;

    public /* synthetic */ h90(float f, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = f;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                nn1.n(this.c, p45.i0(1), rk5Var, this.d);
                break;
            case 1:
                p510.I(this.c, p45.i0(1), rk5Var, this.d);
                break;
            case 2:
                k48.b(this.c, p45.i0(49), rk5Var, this.d);
                break;
            case 3:
                mwr.w(this.c, p45.i0(1), rk5Var, this.d);
                break;
            case 4:
                s9j.q(this.c, p45.i0(7), rk5Var, this.d);
                break;
            default:
                k220.b(this.c, p45.i0(1), rk5Var, this.d);
                break;
        }
        return Unit.a;
    }
}

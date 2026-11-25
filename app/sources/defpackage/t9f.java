package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t9f implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;

    public /* synthetic */ t9f(Function0 function0, Function0 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = function0;
        this.d = function1;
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
                p510.C(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            case 1:
                hj30.v(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            case 2:
                hj30.w(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            case 3:
                zti.b(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            case 4:
                ghj.i(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            case 5:
                f6j.u(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
            default:
                f6j.t(this.c, this.d, this.e, rk5Var, p45.i0(this.f | 1));
                break;
        }
        return Unit.a;
    }
}

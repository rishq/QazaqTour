package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s91 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ gh5 d;
    public final /* synthetic */ int e;

    public /* synthetic */ s91(o7l o7lVar, gh5 gh5Var, int i, byte b) {
        this.b = b;
        this.c = o7lVar;
        this.d = gh5Var;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        gh5 gh5Var = this.d;
        o7l o7lVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                doj.t(p45.i0(i | 1), gh5Var, rk5Var, o7lVar);
                break;
            case 1:
                doj.u(p45.i0(i | 1), gh5Var, rk5Var, o7lVar);
                break;
            case 2:
                oy2.f(p45.i0(i | 1), gh5Var, rk5Var, o7lVar);
                break;
            case 3:
                lr8.d(p45.i0(i | 1), gh5Var, rk5Var, o7lVar);
                break;
            case 4:
                d8j.q(p45.i0(i | 1), gh5Var, rk5Var, o7lVar);
                break;
            default:
                d8j.p(p45.i0(i | 1), gh5Var, rk5Var, o7lVar);
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ku20 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pu20 c;
    public final /* synthetic */ hu20 d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ ku20(pu20 pu20Var, hu20 hu20Var, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = pu20Var;
        this.d = hu20Var;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        hu20 hu20Var = this.d;
        pu20 pu20Var = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                mu20.g(pu20Var, hu20Var, o7lVar, rk5Var, p45.i0(1));
                break;
            default:
                mu20.f(pu20Var, hu20Var, o7lVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}

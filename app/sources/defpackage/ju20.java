package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ju20 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ou20 c;
    public final /* synthetic */ hu20 d;
    public final /* synthetic */ int e;

    public /* synthetic */ ju20(ou20 ou20Var, hu20 hu20Var, int i, byte b) {
        this.b = b;
        this.c = ou20Var;
        this.d = hu20Var;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                mu20.b(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
            default:
                mu20.a(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
        }
        return Unit.a;
    }
}

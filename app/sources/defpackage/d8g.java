package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d8g implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e0t c;

    public /* synthetic */ d8g(e0t e0tVar, int i, byte b) {
        this.b = b;
        this.c = e0tVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        e0t e0tVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                e0tVar.p(rk5Var, p45.i0(7));
                break;
            default:
                e0tVar.C(rk5Var, p45.i0(7));
                break;
        }
        return Unit.a;
    }
}

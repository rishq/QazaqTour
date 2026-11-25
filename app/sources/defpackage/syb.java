package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class syb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uyb c;

    public /* synthetic */ syb(uyb uybVar, int i, byte b) {
        this.b = b;
        this.c = uybVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                iym.a(this.c, rk5Var, p45.i0(9));
                break;
            default:
                iym.o(this.c, rk5Var, p45.i0(9));
                break;
        }
        return Unit.a;
    }
}

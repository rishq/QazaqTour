package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e87 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ t77 c;

    public /* synthetic */ e87(t77 t77Var) {
        this.c = t77Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                nat.j(this.c, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj).getClass();
                this.c.E3();
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ e87(t77 t77Var, int i) {
        this.c = t77Var;
    }
}

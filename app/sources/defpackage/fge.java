package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fge implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ o7l d;

    public /* synthetic */ fge(List list, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = list;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                z0v.d(p45.i0(1), rk5Var, this.d, this.c);
                break;
            default:
                mcj.u(p45.i0(1), rk5Var, this.d, this.c);
                break;
        }
        return Unit.a;
    }
}

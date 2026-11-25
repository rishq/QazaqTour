package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v9e implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ i8e c;
    public final /* synthetic */ int d;

    public /* synthetic */ v9e(i8e i8eVar, int i, byte b) {
        this.b = b;
        this.c = i8eVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                u8o.p(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            default:
                hvo.l(this.c, rk5Var, p45.i0(this.d | 1));
                break;
        }
        return Unit.a;
    }
}

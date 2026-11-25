package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q2p implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;
    public final /* synthetic */ w5x d;

    public /* synthetic */ q2p(w5x w5xVar, w5x w5xVar2, byte b) {
        this.b = b;
        this.c = w5xVar;
        this.d = w5xVar2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        w5x w5xVar = this.d;
        w5x w5xVar2 = this.c;
        switch (b) {
            case 0:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.s(((Number) w5xVar2.getValue()).floatValue());
                rdtVar.v(((Number) w5xVar2.getValue()).floatValue());
                rdtVar.C(((Number) w5xVar.getValue()).floatValue());
                break;
            default:
                yr9 yr9Var = (yr9) obj;
                float fX0 = yr9Var.x0(2.0f);
                float f = fX0 / 2.0f;
                yr9.J0(yr9Var, ((vz4) w5xVar2.getValue()).a, yr9Var.x0(vwr.a) - f, 0L, 0.0f, new tdx(fX0, 0.0f, 0, 0, null, 30), 108);
                if (fp9.a(((fp9) w5xVar.getValue()).b, 0.0f) > 0) {
                    yr9.J0(yr9Var, ((vz4) w5xVar2.getValue()).a, yr9Var.x0(((fp9) w5xVar.getValue()).b) - f, 0L, 0.0f, cyc.g, 108);
                }
                break;
        }
        return Unit.a;
    }
}

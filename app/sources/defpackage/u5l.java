package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u5l implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ w5x d;

    public /* synthetic */ u5l(long j, w5x w5xVar, byte b) {
        this.b = b;
        this.c = j;
        this.d = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        w5x w5xVar = this.d;
        switch (b) {
            case 0:
                yr9.o0((yr9) obj, this.c, 0L, 0L, ixr.c(((Number) w5xVar.getValue()).floatValue(), 0.0f, 1.0f), null, null, 118);
                break;
            default:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                long j = this.c;
                yr9.o0(yr9Var, vz4.c(j, ((Number) w5xVar.getValue()).floatValue() * vz4.d(j)), 0L, 0L, 0.0f, null, null, 126);
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n9k extends unh implements Function1 {
    public final /* synthetic */ long h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9k(long j) {
        super(1);
        this.h = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        yr9 yr9Var = (yr9) obj;
        yr9Var.getClass();
        float fE = bhw.e(yr9Var.e());
        float fC = bhw.c(yr9Var.e());
        yr9.o0(yr9Var, this.h, 0L, yr9Var.e(), 0.0f, new tdx(yr9Var.x0(5.0f), 0.0f, 0, 0, null, 30), null, 106);
        yr9.O0(yr9Var, this.h, hzg.b(fE, 0.0f), hzg.b(0.0f, fC), yr9Var.x0(5.0f), 0, null, 496);
        yr9.O0(yr9Var, this.h, hzg.b(0.0f, 0.0f), hzg.b(fE, fC), yr9Var.x0(5.0f), 0, null, 496);
        return Unit.a;
    }
}

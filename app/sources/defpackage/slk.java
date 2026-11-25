package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class slk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ w5x d;
    public final /* synthetic */ w5x e;

    public /* synthetic */ slk(uhl uhlVar, ip00 ip00Var, ip00 ip00Var2, byte b) {
        this.b = b;
        this.c = uhlVar;
        this.d = ip00Var;
        this.e = ip00Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        w5x w5xVar = this.e;
        w5x w5xVar2 = this.d;
        uhl uhlVar = this.c;
        rdt rdtVar = (rdt) obj;
        switch (b) {
            case 0:
                rdtVar.getClass();
                rdtVar.s(((Number) w5xVar2.getValue()).floatValue());
                rdtVar.v(((Number) w5xVar2.getValue()).floatValue());
                rdtVar.c(((Number) w5xVar.getValue()).floatValue());
                rdtVar.A(((fo00) uhlVar.getValue()).a);
                break;
            default:
                rdtVar.s(((Number) w5xVar2.getValue()).floatValue());
                rdtVar.v(((Number) w5xVar2.getValue()).floatValue());
                rdtVar.c(((Number) w5xVar.getValue()).floatValue());
                rdtVar.A(((fo00) uhlVar.getValue()).a);
                break;
        }
        return Unit.a;
    }
}

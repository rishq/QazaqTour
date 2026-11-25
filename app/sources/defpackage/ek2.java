package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ek2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pk2 c;

    public /* synthetic */ ek2(pk2 pk2Var, byte b) {
        this.b = b;
        this.c = pk2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        pk2 pk2Var = this.c;
        switch (b) {
            case 0:
                rm2 rm2Var = (rm2) obj;
                rm2Var.getClass();
                pk2Var.B6(new te2(rm2Var));
                break;
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                pk2Var.B6(new se2(th));
                break;
        }
        return Unit.a;
    }
}

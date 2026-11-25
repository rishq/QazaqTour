package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rrk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gsk c;

    public /* synthetic */ rrk(gsk gskVar, byte b) {
        this.b = b;
        this.c = gskVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        km2 km2Var = km2.a;
        lm2 lm2Var = lm2.a;
        gsk gskVar = this.c;
        switch (b) {
            case 0:
                rm2 rm2Var = (rm2) obj;
                rm2Var.getClass();
                gskVar.a.V(km2Var, rm2Var);
                break;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                gskVar.a.U(null, km2Var, th);
                break;
            case 2:
                rm2 rm2Var2 = (rm2) obj;
                rm2Var2.getClass();
                gskVar.a.V(lm2Var, rm2Var2);
                break;
            default:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                gskVar.a.U(null, lm2Var, th2);
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wa5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ab5 c;
    public final /* synthetic */ ofu d;

    public /* synthetic */ wa5(ab5 ab5Var, ofu ofuVar, byte b) {
        this.b = b;
        this.c = ab5Var;
        this.d = ofuVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ofu ofuVar = this.d;
        ab5 ab5Var = this.c;
        qjj qjjVar = (qjj) obj;
        switch (b) {
            case 0:
                qjjVar.getClass();
                ab5Var.q(ofuVar, qjjVar);
                break;
            case 1:
                qjjVar.getClass();
                ab5Var.p(ofuVar, qjjVar);
                break;
            case 2:
                qjjVar.getClass();
                ab5Var.o(ofuVar, qjjVar);
                break;
            case 3:
                qjjVar.getClass();
                ab5Var.m(ofuVar, qjjVar);
                break;
            case 4:
                qjjVar.getClass();
                ab5Var.r(ofuVar, qjjVar);
                break;
            default:
                qjjVar.getClass();
                ab5Var.n(ofuVar, qjjVar);
                break;
        }
        return Unit.a;
    }
}

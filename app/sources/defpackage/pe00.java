package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pe00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qe00 c;
    public final /* synthetic */ xd00 d;

    public /* synthetic */ pe00(qe00 qe00Var, xd00 xd00Var, byte b) {
        this.b = b;
        this.c = qe00Var;
        this.d = xd00Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        xd00 xd00Var = this.d;
        qe00 qe00Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                qe00Var.c.F(ofuVar, xd00Var);
                return Unit.a;
            default:
                ofuVar.getClass();
                return Long.valueOf(qe00Var.b.G(ofuVar, xd00Var));
        }
    }
}

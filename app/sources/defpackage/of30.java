package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class of30 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ qf30 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ of30(qf30 qf30Var, byte b) {
        super(1);
        this.h = b;
        this.i = qf30Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                long j = ((z1o) obj).a;
                qf30 qf30Var = this.i;
                ln1.f0(qf30Var.Q0(), null, null, new uds(qf30Var, j, null, (byte) 15), 3);
                break;
            case 1:
                long j2 = ((z1o) obj).a;
                qf30 qf30Var2 = this.i;
                ln1.f0(qf30Var2.Q0(), null, null, new pf30(qf30Var2, null, (byte) 0), 3);
                break;
            default:
                long j3 = ((ge20) obj).a;
                qf30 qf30Var3 = this.i;
                if (qf30Var3.r.j()) {
                    ln1.f0(qf30Var3.Q0(), null, null, new z32((Object) qf30Var3, j3, (Continuation) null, (byte) 14), 3);
                }
                break;
        }
        return Unit.a;
    }
}

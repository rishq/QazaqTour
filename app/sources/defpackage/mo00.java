package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mo00 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ no00 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo00(no00 no00Var, byte b) {
        super(1);
        this.h = b;
        this.i = no00Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        no00 no00Var = this.i;
        switch (b) {
            case 0:
                z1o z1oVar = (z1o) obj;
                long j = z1oVar.a;
                return (Boolean) no00Var.s.invoke(z1oVar);
            default:
                ge20 ge20Var = (ge20) obj;
                long j2 = ge20Var.a;
                no00Var.u.invoke(ge20Var);
                return Unit.a;
        }
    }
}

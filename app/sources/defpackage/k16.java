package defpackage;

import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k16 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o16 c;

    public /* synthetic */ k16(o16 o16Var, byte b) {
        this.b = b;
        this.c = o16Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 1;
        o16 o16Var = this.c;
        switch (b) {
            case 0:
                ((Long) obj).getClass();
                ddw<y36> connectionIntegrations = o16Var.a.getConnectionIntegrations(o16Var.b());
                f84 f84Var = new f84(new oi5((byte) 17), (byte) 8);
                connectionIntegrations.getClass();
                return new bfw(connectionIntegrations, f84Var, b2);
            case 1:
                z36 z36Var = (z36) obj;
                z36Var.getClass();
                return z36Var.b() ? qgn.u(z36Var) : new shn(new min(new din(qgn.G(2L, TimeUnit.SECONDS), new f84(new k16(o16Var, (byte) 0), (byte) 9), b2), (byte) 1), new f84(new oi5((byte) 15), (byte) 10), (byte) 2).v(qgn.u(z36Var));
            default:
                o16Var.f.g((z36) obj);
                return Unit.a;
        }
    }
}

package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rl7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ yq7 c;
    public final /* synthetic */ qv20 d;

    public /* synthetic */ rl7(yq7 yq7Var, qv20 qv20Var, byte b) {
        this.b = b;
        this.c = yq7Var;
        this.d = qv20Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Continuation continuation = null;
        qv20 qv20Var = this.d;
        yq7 yq7Var = this.c;
        switch (b) {
            case 0:
                ln1.f0(a930.G(yq7Var), null, null, new gw(yq7Var, qv20Var, continuation, (byte) 20), 3);
                break;
            default:
                yq7Var.S4();
                ln1.f0(a930.G(yq7Var), null, null, new um7(yq7Var, qv20Var, continuation, (byte) 1), 3);
                break;
        }
        return Unit.a;
    }
}

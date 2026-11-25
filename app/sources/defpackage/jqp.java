package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jqp implements i26 {
    public final pfu b;
    public final String c;
    public final Function2 d;
    public final v2y e = myh.b(new qyn(this, 12));

    public jqp(pfu pfuVar, String str, Function2 function2) {
        this.b = pfuVar;
        this.c = str;
        this.d = function2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        v2y v2yVar = this.e;
        if (v2yVar.a()) {
            ((ofu) v2yVar.getValue()).close();
        }
    }

    @Override // defpackage.i26
    public final Object j0(boolean z, Function2 function2, yk6 yk6Var) {
        iqp iqpVar = (iqp) yk6Var.getContext().get(iqp.c);
        Continuation continuation = null;
        hqp hqpVar = iqpVar != null ? iqpVar.b : null;
        if (hqpVar != null) {
            return function2.invoke(hqpVar, yk6Var);
        }
        hqp hqpVar2 = new hqp(this.d, (ofu) this.e.getValue());
        return ln1.K0(new iqp(hqpVar2), new xko((Object) function2, (Object) hqpVar2, continuation, (byte) 23), yk6Var);
    }
}

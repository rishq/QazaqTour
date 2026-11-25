package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q7h extends d74 {
    public final u7h k;

    public q7h(u7h u7hVar, Continuation continuation) {
        super(1, continuation);
        this.k = u7hVar;
    }

    @Override // defpackage.d74
    public final Throwable n(u7h u7hVar) {
        Throwable thB;
        Object objM = this.k.M();
        if (!(objM instanceof s7h) || (thB = ((s7h) objM).b()) == null) {
            return objM instanceof gf5 ? ((gf5) objM).a : u7hVar.f();
        }
        return thB;
    }

    @Override // defpackage.d74
    public final String z() {
        return "AwaitContinuation";
    }
}

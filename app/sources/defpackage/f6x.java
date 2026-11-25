package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f6x extends w5 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.w5
    public final boolean a(v5 v5Var) {
        AtomicReference atomicReference = this.a;
        if (nie.A(atomicReference) != null) {
            return false;
        }
        nie.J(atomicReference, al6.s);
        return true;
    }

    @Override // defpackage.w5
    public final Continuation[] b(v5 v5Var) {
        nie.J(this.a, null);
        return cn1.a;
    }
}

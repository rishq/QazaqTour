package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w7i implements f8i, to6 {
    public final m7i b;
    public final CoroutineContext c;

    public w7i(m7i m7iVar, CoroutineContext coroutineContext) {
        m7iVar.getClass();
        coroutineContext.getClass();
        this.b = m7iVar;
        this.c = coroutineContext;
        if (m7iVar.b() == k7i.DESTROYED) {
            cn3.y(coroutineContext, null);
        }
    }

    public final void a(Function2 function2) {
        ln1.f0(this, null, null, new v7i(this, function2, null, (byte) 0), 3);
    }

    public final void b(Function2 function2) {
        ln1.f0(this, null, null, new v7i(this, function2, null, (byte) 1), 3);
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        m7i m7iVar = this.b;
        if (m7iVar.b().compareTo(k7i.DESTROYED) <= 0) {
            m7iVar.c(this);
            cn3.y(this.c, null);
        }
    }
}

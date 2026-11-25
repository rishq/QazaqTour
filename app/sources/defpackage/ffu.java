package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ffu extends j2 {
    public final qew f;

    public ffu(CoroutineContext coroutineContext, qew qewVar) {
        super(coroutineContext, false, true);
        this.f = qewVar;
    }

    @Override // defpackage.j2
    public final void f0(Throwable th, boolean z) {
        try {
            if (this.f.c(th)) {
                return;
            }
        } catch (Throwable th2) {
            lza.a(th, th2);
        }
        fti.P(this.e, th);
    }

    @Override // defpackage.j2
    public final void g0(Object obj) {
        try {
            this.f.b(obj);
        } catch (Throwable th) {
            fti.P(this.e, th);
        }
    }
}

package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class teu extends j2 {
    public final ee5 f;

    public teu(CoroutineContext coroutineContext, ee5 ee5Var) {
        super(coroutineContext, false, true);
        this.f = ee5Var;
    }

    @Override // defpackage.j2
    public final void f0(Throwable th, boolean z) {
        try {
            if (this.f.b(th)) {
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
            this.f.a();
        } catch (Throwable th) {
            fti.P(this.e, th);
        }
    }
}

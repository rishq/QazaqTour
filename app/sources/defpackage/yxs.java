package defpackage;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yxs implements to6, txs {
    public static final j74 f = new j74();
    public final CoroutineContext b;
    public final CoroutineContext c;
    public final yxs d = this;
    public volatile CoroutineContext e;

    public yxs(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        this.b = coroutineContext;
        this.c = coroutineContext2;
    }

    public final void a() {
        synchronized (this.d) {
            try {
                CoroutineContext coroutineContext = this.e;
                if (coroutineContext == null) {
                    this.e = f;
                } else {
                    cn3.y(coroutineContext, new hud());
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        CoroutineContext coroutineContextPlus;
        CoroutineContext coroutineContext = this.e;
        if (coroutineContext == null || coroutineContext == f) {
            am5 am5Var = (am5) this.b.get(am5.c);
            CoroutineContext xxsVar = am5Var != null ? new xxs(am5Var, this) : h.b;
            synchronized (this.d) {
                try {
                    CoroutineContext coroutineContext2 = this.e;
                    if (coroutineContext2 == null) {
                        CoroutineContext coroutineContext3 = this.b;
                        coroutineContextPlus = coroutineContext3.plus(new n7h((m7h) coroutineContext3.get(hct.j))).plus(this.c).plus(xxsVar);
                    } else if (coroutineContext2 == f) {
                        CoroutineContext coroutineContext4 = this.b;
                        n7h n7hVar = new n7h((m7h) coroutineContext4.get(hct.j));
                        n7hVar.t(new hud());
                        coroutineContextPlus = coroutineContext4.plus(n7hVar).plus(this.c).plus(xxsVar);
                    } else {
                        coroutineContextPlus = coroutineContext2;
                    }
                    this.e = coroutineContextPlus;
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            coroutineContext = coroutineContextPlus;
        }
        coroutineContext.getClass();
        return coroutineContext;
    }

    @Override // defpackage.txs
    public final void i() {
        a();
    }

    @Override // defpackage.txs
    public final void k() {
        a();
    }

    @Override // defpackage.txs
    public final void d() {
    }
}

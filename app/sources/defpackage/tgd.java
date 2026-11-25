package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tgd extends AtomicBoolean implements bix {
    public final xhx b;
    public final Object c;

    public tgd(Object obj, xhx xhxVar) {
        this.c = obj;
        this.b = xhxVar;
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (j <= 0 || !compareAndSet(false, true)) {
            return;
        }
        Object obj = this.c;
        xhx xhxVar = this.b;
        xhxVar.g(obj);
        xhxVar.a();
    }

    @Override // defpackage.bix
    public final void cancel() {
    }
}

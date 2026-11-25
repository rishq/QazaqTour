package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ivd extends yj {
    public final /* synthetic */ AtomicReference a;

    public ivd(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // defpackage.yj
    public final void a(Object obj, pxm pxmVar) {
        yj yjVar = (yj) this.a.get();
        if (yjVar != null) {
            yjVar.a(obj, pxmVar);
        } else {
            k530.f("Operation cannot be started before fragment is in created state");
        }
    }

    @Override // defpackage.yj
    public final void b() {
        yj yjVar = (yj) this.a.getAndSet(null);
        if (yjVar != null) {
            yjVar.b();
        }
    }
}

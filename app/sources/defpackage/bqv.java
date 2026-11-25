package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bqv implements cqv {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final cqv b;

    public bqv(cqv cqvVar) {
        this.b = cqvVar;
    }

    @Override // defpackage.cqv
    public final void a(gqv gqvVar, dqv dqvVar) {
        if (this.a.get()) {
            return;
        }
        this.b.a(gqvVar, dqvVar);
    }

    public final void b() {
        this.a.set(true);
    }
}

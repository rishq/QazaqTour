package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dt40 implements c060 {
    public final AtomicBoolean b;

    public dt40() {
        this.b = new AtomicBoolean(false);
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        return Boolean.valueOf(this.b.get());
    }
}

package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jdw extends vud {
    public final AtomicBoolean e;

    public jdw(icg icgVar) {
        super(icgVar);
        this.e = new AtomicBoolean(false);
    }

    @Override // defpackage.vud, java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.e.getAndSet(true)) {
            return;
        }
        super.close();
    }
}

package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q2o extends pbt {
    public final pbt b;
    public final j1s c;
    public IOException d;

    public q2o(pbt pbtVar) {
        this.b = pbtVar;
        this.c = new j1s(new lc3(this, pbtVar.source()));
    }

    @Override // defpackage.pbt, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // defpackage.pbt
    public final long contentLength() {
        return this.b.contentLength();
    }

    @Override // defpackage.pbt
    public final usk contentType() {
        return this.b.contentType();
    }

    @Override // defpackage.pbt
    public final ym3 source() {
        return this.c;
    }
}

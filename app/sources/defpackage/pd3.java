package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pd3 implements ygw {
    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) throws EOFException {
        fm3Var.getClass();
        fm3Var.skip(j);
    }

    @Override // defpackage.ygw
    public final evy timeout() {
        return evy.d;
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.ygw, java.io.Flushable
    public final void flush() {
    }
}

package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zud implements ygw {
    public final ygw b;

    public zud(ygw ygwVar) {
        ygwVar.getClass();
        this.b = ygwVar;
    }

    @Override // defpackage.ygw
    public void S(fm3 fm3Var, long j) {
        fm3Var.getClass();
        this.b.S(fm3Var, j);
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    @Override // defpackage.ygw, java.io.Flushable
    public void flush() {
        this.b.flush();
    }

    @Override // defpackage.ygw
    public final evy timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + CoreConstants.LEFT_PARENTHESIS_CHAR + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

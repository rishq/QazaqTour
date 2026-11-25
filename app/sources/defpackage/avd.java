package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class avd implements tsw {
    private final tsw delegate;

    public avd(tsw tswVar) {
        tswVar.getClass();
        this.delegate = tswVar;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final tsw m19deprecated_delegate() {
        return this.delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public final tsw delegate() {
        return this.delegate;
    }

    @Override // defpackage.tsw
    public long read(fm3 fm3Var, long j) {
        fm3Var.getClass();
        return this.delegate.read(fm3Var, j);
    }

    @Override // defpackage.tsw
    public evy timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + CoreConstants.LEFT_PARENTHESIS_CHAR + this.delegate + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

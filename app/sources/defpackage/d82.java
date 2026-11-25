package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d82 implements tsw {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;

    public d82(InputStream inputStream, evy evyVar) {
        inputStream.getClass();
        this.c = inputStream;
        this.d = evyVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                srw srwVar = (srw) obj;
                d82 d82Var = (d82) this.d;
                srwVar.i();
                try {
                    try {
                        d82Var.close();
                        Unit unit = Unit.a;
                        if (srwVar.j()) {
                            throw srwVar.l(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!srwVar.j()) {
                            throw e;
                        }
                        throw srwVar.l(e);
                    }
                } catch (Throwable th) {
                    srwVar.j();
                    throw th;
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws IOException {
        byte b = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        fm3Var.getClass();
        switch (b) {
            case 0:
                srw srwVar = (srw) obj;
                d82 d82Var = (d82) obj2;
                srwVar.i();
                try {
                    try {
                        long j2 = d82Var.read(fm3Var, j);
                        if (srwVar.j()) {
                            throw srwVar.l(null);
                        }
                        return j2;
                    } catch (IOException e) {
                        if (srwVar.j()) {
                            throw srwVar.l(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    srwVar.j();
                    throw th;
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    wg3.l(d6e.i(j, "byteCount < 0: "));
                    return 0L;
                }
                try {
                    ((evy) obj2).f();
                    pbv pbvVarE = fm3Var.E(1);
                    int i = ((InputStream) obj).read(pbvVarE.a, pbvVarE.c, (int) Math.min(j, 8192 - pbvVarE.c));
                    if (i == -1) {
                        if (pbvVarE.b == pbvVarE.c) {
                            fm3Var.b = pbvVarE.a();
                            vcv.a(pbvVarE);
                        }
                        return -1L;
                    }
                    pbvVarE.c += i;
                    long j3 = i;
                    fm3Var.c += j3;
                    return j3;
                } catch (AssertionError e2) {
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        if (message != null ? StringsKt.L(message, "getsockname failed", false) : false) {
                            throw new IOException(e2);
                        }
                    }
                    throw e2;
                }
        }
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        switch (this.b) {
            case 0:
                return (srw) this.c;
            default:
                return (evy) this.d;
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return "AsyncTimeout.source(" + ((d82) this.d) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            default:
                return "source(" + ((InputStream) this.c) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    public d82(srw srwVar, d82 d82Var) {
        this.c = srwVar;
        this.d = d82Var;
    }
}

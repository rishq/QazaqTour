package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c82 implements ygw {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;

    public c82(OutputStream outputStream, evy evyVar) {
        outputStream.getClass();
        this.c = outputStream;
        this.d = evyVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009f A[LOOP:1: B:12:0x0067->B:25:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1 A[SYNTHETIC] */
    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) throws IOException {
        long j2;
        srw srwVar;
        byte b = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        fm3Var.getClass();
        switch (b) {
            case 0:
                o41.h(fm3Var.c, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    pbv pbvVar = fm3Var.b;
                    pbvVar.getClass();
                    j2 = 0;
                    try {
                        try {
                            while (j2 < 65536) {
                                j2 += (long) (pbvVar.c - pbvVar.b);
                                if (j2 >= j3) {
                                    j2 = j3;
                                    srwVar = (srw) obj;
                                    c82 c82Var = (c82) obj2;
                                    srwVar.i();
                                    c82Var.S(fm3Var, j2);
                                    Unit unit = Unit.a;
                                    if (!srwVar.j()) {
                                        throw srwVar.l(null);
                                    }
                                } else {
                                    pbvVar = pbvVar.f;
                                    pbvVar.getClass();
                                }
                            }
                            c82Var.S(fm3Var, j2);
                            Unit unit2 = Unit.a;
                            if (!srwVar.j()) {
                                throw srwVar.l(null);
                            }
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
                    srwVar = (srw) obj;
                    c82 c82Var2 = (c82) obj2;
                    srwVar.i();
                }
                return;
            default:
                o41.h(fm3Var.c, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((evy) obj2).f();
                    pbv pbvVar2 = fm3Var.b;
                    pbvVar2.getClass();
                    int iMin = (int) Math.min(j4, pbvVar2.c - pbvVar2.b);
                    ((OutputStream) obj).write(pbvVar2.a, pbvVar2.b, iMin);
                    int i = pbvVar2.b + iMin;
                    pbvVar2.b = i;
                    long j5 = iMin;
                    j4 -= j5;
                    fm3Var.c -= j5;
                    if (i == pbvVar2.c) {
                        fm3Var.b = pbvVar2.a();
                        vcv.a(pbvVar2);
                    }
                }
                return;
        }
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                srw srwVar = (srw) obj;
                c82 c82Var = (c82) this.d;
                srwVar.i();
                try {
                    try {
                        c82Var.close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.ygw, java.io.Flushable
    public final void flush() throws IOException {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                srw srwVar = (srw) obj;
                c82 c82Var = (c82) this.d;
                srwVar.i();
                try {
                    try {
                        c82Var.flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // defpackage.ygw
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
                return "AsyncTimeout.sink(" + ((c82) this.d) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            default:
                return "sink(" + ((OutputStream) this.c) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    public c82(srw srwVar, c82 c82Var) {
        this.c = srwVar;
        this.d = c82Var;
    }
}

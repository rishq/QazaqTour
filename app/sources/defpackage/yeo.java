package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yeo implements mzr {
    public final OutputStream b;

    public yeo(OutputStream outputStream) {
        outputStream.getClass();
        this.b = outputStream;
    }

    @Override // defpackage.mzr, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // defpackage.mzr, java.io.Flushable
    public final void flush() throws IOException {
        this.b.flush();
    }

    public final String toString() {
        return "RawSink(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.mzr
    public final void write(em3 em3Var, long j) throws IOException {
        eg4.B(em3Var.d, 0L, j);
        while (j > 0) {
            if (em3Var.x0()) {
                k530.l("Buffer is empty");
                return;
            }
            obv obvVar = em3Var.b;
            obvVar.getClass();
            byte[] bArr = obvVar.a;
            int i = obvVar.b;
            int iMin = (int) Math.min(j, obvVar.c - i);
            this.b.write(bArr, i, iMin);
            if (iMin != 0) {
                if (iMin < 0) {
                    k530.f("Returned negative read bytes count");
                    return;
                } else {
                    if (iMin > obvVar.b()) {
                        k530.f("Returned too many bytes");
                        return;
                    }
                    em3Var.skip(iMin);
                }
            }
            j -= (long) iMin;
        }
    }
}

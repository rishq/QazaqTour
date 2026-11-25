package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ung implements nzr {
    public final InputStream b;

    public ung(InputStream inputStream) {
        inputStream.getClass();
        this.b = inputStream;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // defpackage.nzr
    public final long readAtMostTo(em3 em3Var, long j) {
        em3Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            wg3.l(d6e.j(j, "byteCount (", ") < 0"));
            return 0L;
        }
        obv obvVarF = em3Var.f(1);
        byte[] bArr = obvVarF.a;
        int i = obvVarF.c;
        long j2 = this.b.read(bArr, i, (int) Math.min(j, bArr.length - i));
        int i2 = j2 == -1 ? 0 : (int) j2;
        if (i2 == 1) {
            obvVarF.c += i2;
            em3Var.d += (long) i2;
            return j2;
        }
        if (i2 < 0 || i2 > obvVarF.a()) {
            vaz.k(obvVarF.a(), fbu.o(i2, "Invalid number of bytes written: ", ". Should be in 0.."));
            return 0L;
        }
        if (i2 != 0) {
            obvVarF.c += i2;
            em3Var.d += (long) i2;
            return j2;
        }
        if (waj.U(obvVarF)) {
            em3Var.c();
        }
        return j2;
    }

    public final String toString() {
        return "RawSource(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}

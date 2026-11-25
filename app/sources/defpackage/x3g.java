package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x3g implements tsw {
    public final ym3 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public x3g(ym3 ym3Var) {
        ym3Var.getClass();
        this.b = ym3Var;
    }

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws IOException {
        int i;
        int i2;
        fm3Var.getClass();
        do {
            int i3 = this.f;
            ym3 ym3Var = this.b;
            if (i3 == 0) {
                ym3Var.skip(this.g);
                this.g = 0;
                if ((this.d & 4) == 0) {
                    i = this.e;
                    int iT = ua20.t(ym3Var);
                    this.f = iT;
                    this.c = iT;
                    int i4 = ym3Var.readByte() & 255;
                    this.d = ym3Var.readByte() & 255;
                    Logger logger = y3g.e;
                    if (logger.isLoggable(Level.FINE)) {
                        cs3 cs3Var = j3g.a;
                        logger.fine(j3g.a(this.e, this.c, i4, this.d, true));
                    }
                    i2 = ym3Var.readInt() & Integer.MAX_VALUE;
                    this.e = i2;
                    if (i4 != 9) {
                        k530.n(rr4.h(i4, " != TYPE_CONTINUATION"));
                        return 0L;
                    }
                }
            } else {
                long j2 = ym3Var.read(fm3Var, Math.min(j, i3));
                if (j2 != -1) {
                    this.f -= (int) j2;
                    return j2;
                }
            }
            return -1L;
        } while (i2 == i);
        k530.n("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.b.timeout();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}

package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ikg implements tsw {
    public final j1s b;
    public final Inflater c;
    public int d;
    public boolean e;

    public ikg(j1s j1sVar, Inflater inflater) {
        this.b = j1sVar;
        this.c = inflater;
    }

    public final long a(fm3 fm3Var, long j) throws IOException {
        Inflater inflater = this.c;
        fm3Var.getClass();
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.e) {
            k530.f("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                pbv pbvVarE = fm3Var.E(1);
                int iMin = (int) Math.min(j, 8192 - pbvVarE.c);
                boolean zNeedsInput = inflater.needsInput();
                j1s j1sVar = this.b;
                if (zNeedsInput && !j1sVar.x0()) {
                    pbv pbvVar = j1sVar.c.b;
                    pbvVar.getClass();
                    int i = pbvVar.c;
                    int i2 = pbvVar.b;
                    int i3 = i - i2;
                    this.d = i3;
                    inflater.setInput(pbvVar.a, i2, i3);
                }
                int iInflate = inflater.inflate(pbvVarE.a, pbvVarE.c, iMin);
                int i4 = this.d;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.d -= remaining;
                    j1sVar.skip(remaining);
                }
                if (iInflate > 0) {
                    pbvVarE.c += iInflate;
                    long j2 = iInflate;
                    fm3Var.c += j2;
                    return j2;
                }
                if (pbvVarE.b == pbvVarE.c) {
                    fm3Var.b = pbvVarE.a();
                    vcv.a(pbvVarE);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.e) {
            return;
        }
        this.c.end();
        this.e = true;
        this.b.close();
    }

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws IOException {
        fm3Var.getClass();
        do {
            long jA = a(fm3Var, j);
            if (jA > 0) {
                return jA;
            }
            Inflater inflater = this.c;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.b.x0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.b.b.timeout();
    }
}

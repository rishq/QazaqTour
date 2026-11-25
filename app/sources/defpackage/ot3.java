package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ot3 implements tsw {
    public boolean b;
    public final /* synthetic */ ym3 c;
    public final /* synthetic */ xs3 d;
    public final /* synthetic */ i1s e;

    public ot3(ym3 ym3Var, xs3 xs3Var, i1s i1sVar) {
        this.c = ym3Var;
        this.d = xs3Var;
        this.e = i1sVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        boolean zU;
        if (!this.b) {
            byte[] bArr = ua20.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zU = ua20.u(this, 100);
            } catch (IOException unused) {
                zU = false;
            }
            if (!zU) {
                this.b = true;
                this.d.b();
            }
        }
        this.c.close();
    }

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws Throwable {
        fm3Var.getClass();
        try {
            long j2 = this.c.read(fm3Var, j);
            i1s i1sVar = this.e;
            if (j2 != -1) {
                fm3Var.e(i1sVar.c, fm3Var.c - j2, j2);
                i1sVar.a();
                return j2;
            }
            if (!this.b) {
                this.b = true;
                i1sVar.close();
            }
            return -1L;
        } catch (IOException e) {
            if (this.b) {
                throw e;
            }
            this.b = true;
            this.d.b();
            throw e;
        }
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.c.timeout();
    }
}

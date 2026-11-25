package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g3g extends d3g {
    public long e;
    public final /* synthetic */ i3g f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3g(i3g i3gVar, long j) {
        super(i3gVar);
        this.f = i3gVar;
        this.e = j;
        if (j == 0) {
            a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zU;
        if (this.c) {
            return;
        }
        if (this.e != 0) {
            byte[] bArr = ua20.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zU = ua20.u(this, 100);
            } catch (IOException unused) {
                zU = false;
            }
            if (!zU) {
                this.f.b.k();
                a();
            }
        }
        this.c = true;
    }

    @Override // defpackage.d3g, defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws ProtocolException {
        fm3Var.getClass();
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.c) {
            k530.f("closed");
            return 0L;
        }
        long j2 = this.e;
        if (j2 == 0) {
            return -1L;
        }
        long j3 = super.read(fm3Var, Math.min(j2, j));
        if (j3 == -1) {
            this.f.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        long j4 = this.e - j3;
        this.e = j4;
        if (j4 == 0) {
            a();
        }
        return j3;
    }
}

package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class e3g implements ygw {
    public final cvd b;
    public boolean c;
    public final /* synthetic */ i3g d;

    public e3g(i3g i3gVar) {
        this.d = i3gVar;
        this.b = new cvd(i3gVar.d.timeout());
    }

    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) {
        xm3 xm3Var = this.d.d;
        fm3Var.getClass();
        if (this.c) {
            k530.f("closed");
        } else {
            if (j == 0) {
                return;
            }
            xm3Var.P0(j);
            xm3Var.L(ServerSentEventKt.END_OF_LINE);
            xm3Var.S(fm3Var, j);
            xm3Var.L(ServerSentEventKt.END_OF_LINE);
        }
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.d.d.L("0\r\n\r\n");
        cvd cvdVar = this.b;
        evy evyVar = cvdVar.e;
        cvdVar.e = evy.d;
        evyVar.a();
        evyVar.b();
        this.d.e = (byte) 3;
    }

    @Override // defpackage.ygw, java.io.Flushable
    public final synchronized void flush() {
        if (this.c) {
            return;
        }
        this.d.d.flush();
    }

    @Override // defpackage.ygw
    public final evy timeout() {
        return this.b;
    }
}

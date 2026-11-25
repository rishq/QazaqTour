package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.net.SocketTimeoutException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b4g extends e82 {
    public final /* synthetic */ c4g m;

    public b4g(c4g c4gVar) {
        this.m = c4gVar;
    }

    @Override // defpackage.e82
    public final void k() {
        this.m.e(eta.CANCEL);
        v3g v3gVar = this.m.b;
        synchronized (v3gVar) {
            long j = v3gVar.p;
            long j2 = v3gVar.o;
            if (j < j2) {
                return;
            }
            v3gVar.o = j2 + 1;
            v3gVar.q = System.nanoTime() + 1000000000;
            Unit unit = Unit.a;
            v3gVar.i.c(new k2s((byte) 2, v3gVar, u.p(new StringBuilder(), v3gVar.d, " ping")), 0L);
        }
    }

    public final void l() throws SocketTimeoutException {
        if (j()) {
            throw new SocketTimeoutException(RtspHeaders.Values.TIMEOUT);
        }
    }
}

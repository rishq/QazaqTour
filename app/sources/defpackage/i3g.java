package defpackage;

import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i3g implements pza {
    public final OkHttpClient a;
    public final q1s b;
    public final ym3 c;
    public final xm3 d;
    public byte e;
    public final uk4 f;
    public vkf g;

    public i3g(OkHttpClient okHttpClient, q1s q1sVar, j1s j1sVar, i1s i1sVar) {
        j1sVar.getClass();
        i1sVar.getClass();
        this.a = okHttpClient;
        this.b = q1sVar;
        this.c = j1sVar;
        this.d = i1sVar;
        this.f = new uk4(j1sVar);
    }

    @Override // defpackage.pza
    public final void a(n6t n6tVar) {
        n6tVar.getClass();
        Proxy.Type type = this.b.b.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(n6tVar.b);
        sb.append(' ');
        n5g n5gVar = n6tVar.a;
        if (n5gVar.j || type != Proxy.Type.HTTP) {
            String strB = n5gVar.b();
            String strD = n5gVar.d();
            if (strD != null) {
                strB = d6e.e('?', strB, strD);
            }
            sb.append(strB);
        } else {
            sb.append(n5gVar);
        }
        sb.append(" HTTP/1.1");
        i(n6tVar.c, sb.toString());
    }

    @Override // defpackage.pza
    public final tsw b(kbt kbtVar) {
        if (!q4g.a(kbtVar)) {
            return h(0L);
        }
        String strF = kbtVar.g.f(HttpHeaders.Names.TRANSFER_ENCODING);
        if (strF == null) {
            strF = null;
        }
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(strF)) {
            n5g n5gVar = kbtVar.b.a;
            if (this.e == 4) {
                this.e = (byte) 5;
                return new f3g(this, n5gVar);
            }
            qfu.f(this.e, "state: ");
            return null;
        }
        long jK = ua20.k(kbtVar);
        if (jK != -1) {
            return h(jK);
        }
        if (this.e != 4) {
            qfu.f(this.e, "state: ");
            return null;
        }
        this.e = (byte) 5;
        this.b.k();
        return new h3g(this);
    }

    @Override // defpackage.pza
    public final void c() {
        this.d.flush();
    }

    @Override // defpackage.pza
    public final void cancel() {
        Socket socket = this.b.c;
        if (socket != null) {
            ua20.e(socket);
        }
    }

    @Override // defpackage.pza
    public final ygw d(n6t n6tVar, long j) throws ProtocolException {
        n6tVar.getClass();
        t6t t6tVar = n6tVar.d;
        if (t6tVar != null && t6tVar.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(n6tVar.c.f(HttpHeaders.Names.TRANSFER_ENCODING))) {
            if (this.e == 1) {
                this.e = (byte) 2;
                return new e3g(this);
            }
            qfu.f(this.e, "state: ");
            return null;
        }
        if (j == -1) {
            k530.f("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.e == 1) {
            this.e = (byte) 2;
            return new nt8(this);
        }
        qfu.f(this.e, "state: ");
        return null;
    }

    @Override // defpackage.pza
    public final long e(kbt kbtVar) {
        if (!q4g.a(kbtVar)) {
            return 0L;
        }
        String strF = kbtVar.g.f(HttpHeaders.Names.TRANSFER_ENCODING);
        if (strF == null) {
            strF = null;
        }
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(strF)) {
            return -1L;
        }
        return ua20.k(kbtVar);
    }

    @Override // defpackage.pza
    public final jbt f(boolean z) {
        uk4 uk4Var = this.f;
        ym3 ym3Var = (ym3) uk4Var.c;
        byte b = this.e;
        if (b != 1 && b != 2 && b != 3) {
            qfu.f(this.e, "state: ");
            return null;
        }
        try {
            String strJ = ym3Var.J(uk4Var.b);
            uk4Var.b -= (long) strJ.length();
            pl1 pl1VarH = szr.H(strJ);
            int i = pl1VarH.b;
            jbt jbtVar = new jbt();
            aor aorVar = (aor) pl1VarH.c;
            aorVar.getClass();
            jbtVar.b = aorVar;
            jbtVar.c = i;
            jbtVar.d = (String) pl1VarH.d;
            lb1 lb1Var = new lb1((byte) 4);
            while (true) {
                String strJ2 = ym3Var.J(uk4Var.b);
                uk4Var.b -= (long) strJ2.length();
                if (strJ2.length() == 0) {
                    break;
                }
                lb1Var.e(strJ2);
            }
            jbtVar.f = lb1Var.k().l();
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.e = (byte) 3;
                return jbtVar;
            }
            if (102 > i || i >= 200) {
                this.e = (byte) 4;
                return jbtVar;
            }
            this.e = (byte) 3;
            return jbtVar;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.b.a.i.h()), e);
        }
    }

    @Override // defpackage.pza
    public final void g() {
        this.d.flush();
    }

    @Override // defpackage.pza
    public final q1s getConnection() {
        return this.b;
    }

    public final g3g h(long j) {
        if (this.e == 4) {
            this.e = (byte) 5;
            return new g3g(this, j);
        }
        qfu.f(this.e, "state: ");
        return null;
    }

    public final void i(vkf vkfVar, String str) {
        if (this.e != 0) {
            qfu.f(this.e, "state: ");
            return;
        }
        xm3 xm3Var = this.d;
        xm3Var.L(str).L(ServerSentEventKt.END_OF_LINE);
        int size = vkfVar.size();
        for (int i = 0; i < size; i++) {
            xm3Var.L(vkfVar.k(i)).L(": ").L(vkfVar.p(i)).L(ServerSentEventKt.END_OF_LINE);
        }
        xm3Var.L(ServerSentEventKt.END_OF_LINE);
        this.e = (byte) 1;
    }
}

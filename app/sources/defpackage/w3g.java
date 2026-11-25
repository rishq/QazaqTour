package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w3g implements pza {
    public static final List g = ua20.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = ua20.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final q1s a;
    public final w1s b;
    public final v3g c;
    public volatile c4g d;
    public final aor e;
    public volatile boolean f;

    public w3g(OkHttpClient okHttpClient, q1s q1sVar, w1s w1sVar, v3g v3gVar) {
        v3gVar.getClass();
        this.a = q1sVar;
        this.b = w1sVar;
        this.c = v3gVar;
        List<aor> listProtocols = okHttpClient.protocols();
        aor aorVar = aor.H2_PRIOR_KNOWLEDGE;
        this.e = listProtocols.contains(aorVar) ? aorVar : aor.HTTP_2;
    }

    @Override // defpackage.pza
    public final void a(n6t n6tVar) throws IOException {
        int i;
        c4g c4gVar;
        boolean z;
        n6tVar.getClass();
        if (this.d != null) {
            return;
        }
        boolean z2 = n6tVar.d != null;
        vkf vkfVar = n6tVar.c;
        ArrayList arrayList = new ArrayList(vkfVar.size() + 4);
        arrayList.add(new rjf(rjf.f, n6tVar.b));
        cs3 cs3Var = rjf.g;
        n5g n5gVar = n6tVar.a;
        n5gVar.getClass();
        String strB = n5gVar.b();
        String strD = n5gVar.d();
        if (strD != null) {
            strB = d6e.e('?', strB, strD);
        }
        arrayList.add(new rjf(cs3Var, strB));
        String strF = n6tVar.c.f("Host");
        if (strF != null) {
            arrayList.add(new rjf(rjf.i, strF));
        }
        arrayList.add(new rjf(rjf.h, n5gVar.a));
        int size = vkfVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strK = vkfVar.k(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strK.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && Intrinsics.f(vkfVar.p(i2), HttpHeaders.Values.TRAILERS))) {
                arrayList.add(new rjf(lowerCase, vkfVar.p(i2)));
            }
        }
        v3g v3gVar = this.c;
        v3gVar.getClass();
        boolean z3 = !z2;
        synchronized (v3gVar.y) {
            synchronized (v3gVar) {
                try {
                    if (v3gVar.f > 1073741823) {
                        v3gVar.e(eta.REFUSED_STREAM);
                    }
                    if (v3gVar.g) {
                        throw new ConnectionShutdownException();
                    }
                    i = v3gVar.f;
                    v3gVar.f = i + 2;
                    c4gVar = new c4g(i, v3gVar, z3, false, null);
                    z = !z2 || v3gVar.v >= v3gVar.w || c4gVar.e >= c4gVar.f;
                    if (c4gVar.h()) {
                        v3gVar.c.put(Integer.valueOf(i), c4gVar);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            v3gVar.y.f(z3, i, arrayList);
        }
        if (z) {
            v3gVar.y.flush();
        }
        this.d = c4gVar;
        boolean z4 = this.f;
        c4g c4gVar2 = this.d;
        if (z4) {
            c4gVar2.getClass();
            c4gVar2.e(eta.CANCEL);
            k530.n("Canceled");
            return;
        }
        c4gVar2.getClass();
        b4g b4gVar = c4gVar2.k;
        long j = this.b.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        b4gVar.g(j, timeUnit);
        c4g c4gVar3 = this.d;
        c4gVar3.getClass();
        c4gVar3.l.g(this.b.h, timeUnit);
    }

    @Override // defpackage.pza
    public final tsw b(kbt kbtVar) {
        c4g c4gVar = this.d;
        c4gVar.getClass();
        return c4gVar.i;
    }

    @Override // defpackage.pza
    public final void c() throws SocketTimeoutException {
        c4g c4gVar = this.d;
        c4gVar.getClass();
        c4gVar.f().close();
    }

    @Override // defpackage.pza
    public final void cancel() {
        this.f = true;
        c4g c4gVar = this.d;
        if (c4gVar != null) {
            c4gVar.e(eta.CANCEL);
        }
    }

    @Override // defpackage.pza
    public final ygw d(n6t n6tVar, long j) {
        n6tVar.getClass();
        c4g c4gVar = this.d;
        c4gVar.getClass();
        return c4gVar.f();
    }

    @Override // defpackage.pza
    public final long e(kbt kbtVar) {
        if (q4g.a(kbtVar)) {
            return ua20.k(kbtVar);
        }
        return 0L;
    }

    @Override // defpackage.pza
    public final jbt f(boolean z) throws IOException {
        vkf vkfVar;
        c4g c4gVar = this.d;
        if (c4gVar == null) {
            k530.n("stream wasn't created");
            return null;
        }
        synchronized (c4gVar) {
            c4gVar.k.i();
            while (c4gVar.g.isEmpty() && c4gVar.m == null) {
                try {
                    try {
                        c4gVar.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    c4gVar.k.l();
                    throw th;
                }
            }
            c4gVar.k.l();
            if (c4gVar.g.isEmpty()) {
                IOException iOException = c4gVar.n;
                if (iOException != null) {
                    throw iOException;
                }
                eta etaVar = c4gVar.m;
                etaVar.getClass();
                throw new StreamResetException(etaVar);
            }
            Object objRemoveFirst = c4gVar.g.removeFirst();
            objRemoveFirst.getClass();
            vkfVar = (vkf) objRemoveFirst;
        }
        aor aorVar = this.e;
        aorVar.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = vkfVar.size();
        pl1 pl1VarH = null;
        for (int i = 0; i < size; i++) {
            String strK = vkfVar.k(i);
            String strP = vkfVar.p(i);
            if (Intrinsics.f(strK, ":status")) {
                pl1VarH = szr.H("HTTP/1.1 " + strP);
            } else if (!h.contains(strK)) {
                strK.getClass();
                strP.getClass();
                arrayList.add(strK);
                arrayList.add(StringsKt.r0(strP).toString());
            }
        }
        if (pl1VarH == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        jbt jbtVar = new jbt();
        jbtVar.b = aorVar;
        jbtVar.c = pl1VarH.b;
        jbtVar.d = (String) pl1VarH.d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        lb1 lb1Var = new lb1((byte) 4);
        oz4.x(lb1Var.b, strArr);
        jbtVar.f = lb1Var;
        if (z && jbtVar.c == 100) {
            return null;
        }
        return jbtVar;
    }

    @Override // defpackage.pza
    public final void g() {
        this.c.flush();
    }

    @Override // defpackage.pza
    public final q1s getConnection() {
        return this.a;
    }
}

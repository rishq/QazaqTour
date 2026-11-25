package defpackage;

import ch.qos.logback.core.util.FileSize;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OkHttpBytecodeEntrypoint;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t2o {
    public int A;
    public int B;
    public long C;
    public uyt D;
    public mi9 a = new mi9();
    public h26 b = new h26();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public oxa e = ua20.a(pxa.NONE);
    public boolean f = true;
    public fn2 g;
    public boolean h;
    public boolean i;
    public vl6 j;
    public ys3 k;
    public mk9 l;
    public Proxy m;
    public ProxySelector n;
    public fn2 o;
    public SocketFactory p;
    public SSLSocketFactory q;
    public X509TrustManager r;
    public List s;
    public List t;
    public HostnameVerifier u;
    public yc4 v;
    public wc4 w;
    public int x;
    public int y;
    public int z;

    public t2o() {
        vlf vlfVar = fn2.b0;
        this.g = vlfVar;
        this.h = true;
        this.i = true;
        this.j = vl6.l0;
        this.l = mk9.m0;
        this.o = vlfVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.p = socketFactory;
        OkHttpClient.Companion.getClass();
        this.s = OkHttpClient.DEFAULT_CONNECTION_SPECS;
        this.t = OkHttpClient.DEFAULT_PROTOCOLS;
        this.u = p2o.a;
        this.v = yc4.c;
        this.y = 10000;
        this.z = 10000;
        this.A = 10000;
        this.C = FileSize.KB_COEFFICIENT;
    }

    public final void a(nvg nvgVar) {
        nvgVar.getClass();
        this.c.add(nvgVar);
    }

    public final OkHttpClient b() {
        OkHttpBytecodeEntrypoint.build(this);
        return new OkHttpClient(this);
    }

    public final void c(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.x = ua20.c(RtspHeaders.Values.TIMEOUT, j, timeUnit);
    }

    public final void d(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.y = ua20.c(RtspHeaders.Values.TIMEOUT, j, timeUnit);
    }

    public final void e(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList(list);
        aor aorVar = aor.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(aorVar) && !arrayList.contains(aor.HTTP_1_1)) {
            bwm.s(arrayList, "protocols must contain h2_prior_knowledge or http/1.1: ");
            return;
        }
        if (arrayList.contains(aorVar) && arrayList.size() > 1) {
            bwm.s(arrayList, "protocols containing h2_prior_knowledge cannot use other protocols: ");
            return;
        }
        if (arrayList.contains(aor.HTTP_1_0)) {
            bwm.s(arrayList, "protocols must not contain http/1.0: ");
            return;
        }
        if (arrayList.contains(null)) {
            k530.l("protocols must not contain null");
            return;
        }
        arrayList.remove(aor.SPDY_3);
        if (!arrayList.equals(this.t)) {
            this.D = null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        this.t = listUnmodifiableList;
    }

    public final void f(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.z = ua20.c(RtspHeaders.Values.TIMEOUT, j, timeUnit);
    }
}

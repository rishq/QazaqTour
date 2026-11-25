package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;
import okhttp3.OkHttpClient;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class el3 implements nvg {
    public final /* synthetic */ byte a;
    public final Object b;

    public el3(vl6 vl6Var) {
        this.a = (byte) 0;
        vl6Var.getClass();
        this.b = vl6Var;
    }

    public static int c(kbt kbtVar, int i) {
        String strF = kbtVar.g.f("Retry-After");
        if (strF == null) {
            strF = null;
        }
        if (strF == null) {
            return i;
        }
        if (!new Regex("\\d+").f(strF)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strF);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x013b  */
    /* JADX WARN: Code duplicated, block: B:111:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0155  */
    /* JADX WARN: Code duplicated, block: B:118:0x0172  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    public n6t a(kbt kbtVar, oza ozaVar) throws ProtocolException {
        OkHttpClient okHttpClient;
        String strF;
        n6t n6tVar;
        m5g m5gVar;
        n5g n5gVarC;
        m6t m6tVarB;
        boolean z;
        t6t t6tVar;
        kbt kbtVar2;
        q1s q1sVar;
        wwt wwtVar = (ozaVar == null || (q1sVar = ozaVar.g) == null) ? null : q1sVar.b;
        int i = kbtVar.e;
        n6t n6tVar2 = kbtVar.b;
        String str = n6tVar2.b;
        if (i == 307 || i == 308) {
            okHttpClient = (OkHttpClient) this.b;
            if (okHttpClient.followRedirects()) {
                strF = kbtVar.g.f(HttpHeaders.Names.LOCATION);
                if (strF == null) {
                    strF = null;
                }
                n6tVar = kbtVar.b;
                if (strF != null) {
                    n5g n5gVar = n6tVar.a;
                    n5gVar.getClass();
                    try {
                        m5gVar = new m5g();
                        m5gVar.f(n5gVar, strF);
                    } catch (IllegalArgumentException unused) {
                        m5gVar = null;
                    }
                    if (m5gVar != null) {
                        n5gVarC = m5gVar.c();
                    } else {
                        n5gVarC = null;
                    }
                    if (n5gVarC != null && (Intrinsics.f(n5gVarC.a, n6tVar.a.a) || okHttpClient.followSslRedirects())) {
                        m6tVarB = n6tVar.b();
                        if (o41.P(str)) {
                            int i2 = kbtVar.e;
                            z = !str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                            if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                                m6tVarB.f(str, z ? n6tVar.d : null);
                            } else {
                                m6tVarB.f("GET", null);
                            }
                            if (!z) {
                                m6tVarB.c.o(HttpHeaders.Names.TRANSFER_ENCODING);
                                m6tVarB.c.o("Content-Length");
                                m6tVarB.c.o("Content-Type");
                            }
                        }
                        if (!ua20.b(n6tVar.a, n5gVarC)) {
                            m6tVarB.c.o("Authorization");
                        }
                        m6tVarB.a = n5gVarC;
                        return m6tVarB.b();
                    }
                }
            }
        } else {
            if (i == 401) {
                return ((OkHttpClient) this.b).authenticator().b(wwtVar, kbtVar);
            }
            if (i == 421) {
                t6t t6tVar2 = n6tVar2.d;
                if ((t6tVar2 == null || !t6tVar2.isOneShot()) && ozaVar != null && !Intrinsics.f(ozaVar.c.b.i.d, ozaVar.g.b.a.i.d)) {
                    q1s q1sVar2 = ozaVar.g;
                    synchronized (q1sVar2) {
                        q1sVar2.k = true;
                    }
                    return kbtVar.b;
                }
            } else if (i == 503) {
                kbt kbtVar3 = kbtVar.k;
                if ((kbtVar3 == null || kbtVar3.e != 503) && c(kbtVar, Integer.MAX_VALUE) == 0) {
                    return kbtVar.b;
                }
            } else {
                if (i == 407) {
                    wwtVar.getClass();
                    if (wwtVar.b.type() == Proxy.Type.HTTP) {
                        return ((OkHttpClient) this.b).proxyAuthenticator().b(wwtVar, kbtVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (i != 408) {
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            okHttpClient = (OkHttpClient) this.b;
                            if (okHttpClient.followRedirects()) {
                                strF = kbtVar.g.f(HttpHeaders.Names.LOCATION);
                                if (strF == null) {
                                    strF = null;
                                }
                                n6tVar = kbtVar.b;
                                if (strF != null) {
                                    n5g n5gVar2 = n6tVar.a;
                                    n5gVar2.getClass();
                                    m5gVar = new m5g();
                                    m5gVar.f(n5gVar2, strF);
                                    if (m5gVar != null) {
                                        n5gVarC = m5gVar.c();
                                    } else {
                                        n5gVarC = null;
                                    }
                                    if (n5gVarC != null) {
                                        m6tVarB = n6tVar.b();
                                        if (o41.P(str)) {
                                            int i3 = kbtVar.e;
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                m6tVarB.f(str, z ? n6tVar.d : null);
                                            } else {
                                                m6tVarB.f(str, z ? n6tVar.d : null);
                                            }
                                            if (!z) {
                                                m6tVarB.c.o(HttpHeaders.Names.TRANSFER_ENCODING);
                                                m6tVarB.c.o("Content-Length");
                                                m6tVarB.c.o("Content-Type");
                                            }
                                        }
                                        if (!ua20.b(n6tVar.a, n5gVarC)) {
                                            m6tVarB.c.o("Authorization");
                                        }
                                        m6tVarB.a = n5gVarC;
                                        return m6tVarB.b();
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (((OkHttpClient) this.b).retryOnConnectionFailure() && (((t6tVar = kbtVar.b.d) == null || !t6tVar.isOneShot()) && (((kbtVar2 = kbtVar.k) == null || kbtVar2.e != 408) && c(kbtVar, 0) <= 0))) {
                    return kbtVar.b;
                }
            }
        }
        return null;
    }

    public boolean b(IOException iOException, n1s n1sVar, n6t n6tVar, boolean z) {
        boolean zE;
        m5g m5gVar;
        q1s q1sVar;
        t6t t6tVar;
        if (((OkHttpClient) this.b).retryOnConnectionFailure() && ((!z || (((t6tVar = n6tVar.d) == null || !t6tVar.isOneShot()) && !(iOException instanceof FileNotFoundException))) && !(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) : (iOException instanceof SocketTimeoutException) && !z))) {
            qza qzaVar = n1sVar.j;
            qzaVar.getClass();
            int i = qzaVar.g;
            if (i == 0 && qzaVar.h == 0 && qzaVar.i == 0) {
                zE = false;
            } else if (qzaVar.j != null) {
                zE = true;
            } else {
                wwt wwtVar = null;
                if (i <= 1 && qzaVar.h <= 1 && qzaVar.i <= 0 && (q1sVar = qzaVar.c.k) != null) {
                    synchronized (q1sVar) {
                        if (q1sVar.l == 0 && ua20.b(q1sVar.b.a.i, qzaVar.b.i)) {
                            wwtVar = q1sVar.b;
                        }
                    }
                }
                if (wwtVar != null) {
                    qzaVar.j = wwtVar;
                } else {
                    ih3 ih3Var = qzaVar.e;
                    if ((ih3Var == null || !ih3Var.h()) && (m5gVar = qzaVar.f) != null) {
                        zE = m5gVar.e();
                    }
                }
                zE = true;
            }
            if (zE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:190:0x0409  */
    /* JADX WARN: Code duplicated, block: B:191:0x040f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0422  */
    /* JADX WARN: Code duplicated, block: B:200:0x042a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0431  */
    /* JADX WARN: Code duplicated, block: B:204:0x0439  */
    /* JADX WARN: Code duplicated, block: B:212:0x046b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x046d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0472 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x0474  */
    /* JADX WARN: Code duplicated, block: B:216:0x0478 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x047a  */
    /* JADX WARN: Code duplicated, block: B:219:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:321:0x0714  */
    /* JADX WARN: Code duplicated, block: B:338:0x0767  */
    /* JADX WARN: Code duplicated, block: B:340:0x0787  */
    /* JADX WARN: Code duplicated, block: B:341:0x0789  */
    /* JADX WARN: Code duplicated, block: B:344:0x07a7  */
    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) {
        int i;
        int i2;
        String str;
        pbt pbtVar;
        kbt kbtVar;
        long j;
        int i3;
        Date dateA;
        long time;
        long j2;
        Date dateA2;
        Date dateA3;
        String str2;
        String str3;
        String str4;
        byte b;
        Object obj;
        n6t n6tVar;
        fzq fzqVar;
        long j3;
        long time2;
        int i4;
        int i5;
        long millis;
        long millis2;
        String str5;
        String str6;
        long j4;
        jbt jbtVarC;
        int i6;
        pbt pbtVar2;
        kbt kbtVarA;
        xs3 xs3Var;
        String strF;
        String str7;
        oh9 oh9VarC;
        oh9 oh9VarC2;
        pbt pbtVar3;
        kbt kbtVarB;
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        yc4 yc4VarCertificatePinner;
        switch (this.a) {
            case 0:
                vl6 vl6Var = (vl6) this.b;
                mvgVar.getClass();
                w1s w1sVar = (w1s) mvgVar;
                n6t n6tVar2 = w1sVar.e;
                m6t m6tVarB = n6tVar2.b();
                n5g n5gVar = n6tVar2.a;
                vkf vkfVar = n6tVar2.c;
                t6t t6tVar = n6tVar2.d;
                long j5 = -1;
                if (t6tVar != null) {
                    usk uskVarContentType = t6tVar.getContentType();
                    if (uskVarContentType != null) {
                        m6tVarB.e("Content-Type", uskVarContentType.a);
                    }
                    long jContentLength = t6tVar.contentLength();
                    if (jContentLength != -1) {
                        m6tVarB.e("Content-Length", String.valueOf(jContentLength));
                        m6tVarB.c.o(HttpHeaders.Names.TRANSFER_ENCODING);
                    } else {
                        m6tVarB.e(HttpHeaders.Names.TRANSFER_ENCODING, HttpHeaders.Values.CHUNKED);
                        m6tVarB.c.o("Content-Length");
                    }
                }
                if (vkfVar.f("Host") == null) {
                    i = 0;
                    m6tVarB.e("Host", ua20.w(n5gVar, false));
                } else {
                    i = 0;
                }
                if (vkfVar.f("Connection") == null) {
                    m6tVarB.e("Connection", "Keep-Alive");
                }
                if (vkfVar.f("Accept-Encoding") == null && vkfVar.f("Range") == null) {
                    m6tVarB.e("Accept-Encoding", "gzip");
                    i2 = 1;
                } else {
                    i2 = i;
                }
                List listK = vl6Var.k(n5gVar);
                if (listK.isEmpty()) {
                    str = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Object obj2 : listK) {
                        int i7 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        ul6 ul6Var = (ul6) obj2;
                        if (i > 0) {
                            sb.append("; ");
                        }
                        sb.append(ul6Var.a());
                        sb.append('=');
                        sb.append(ul6Var.b());
                        i = i7;
                    }
                    str = null;
                    m6tVarB.e(HttpHeaders.Names.COOKIE, sb.toString());
                }
                if (vkfVar.f("User-Agent") == null) {
                    m6tVarB.e("User-Agent", "okhttp/4.12.1");
                }
                kbt kbtVarB2 = w1sVar.b(m6tVarB.b());
                vkf vkfVar2 = kbtVarB2.g;
                q4g.b(vl6Var, n5gVar, vkfVar2);
                jbt jbtVarC2 = kbtVarB2.c();
                jbtVarC2.a = n6tVar2;
                if (i2 != 0) {
                    String strF2 = vkfVar2.f("Content-Encoding");
                    if (strF2 == null) {
                        strF2 = str;
                    }
                    if ("gzip".equalsIgnoreCase(strF2) && q4g.a(kbtVarB2) && (pbtVar = kbtVarB2.h) != null) {
                        rgf rgfVar = new rgf(pbtVar.source());
                        lb1 lb1VarL = vkfVar2.l();
                        lb1VarL.o("Content-Encoding");
                        lb1VarL.o("Content-Length");
                        jbtVarC2.f = lb1VarL.k().l();
                        String strF3 = vkfVar2.f("Content-Type");
                        jbtVarC2.g = new z1s(strF3 == null ? str : strF3, j5, new j1s(rgfVar), (byte) 0);
                    }
                }
                return jbtVarC2.a();
            case 1:
                mvgVar.getClass();
                w1s w1sVar2 = (w1s) mvgVar;
                n1s n1sVar = w1sVar2.a;
                ys3 ys3Var = (ys3) this.b;
                if (ys3Var != null) {
                    n6t n6tVar3 = w1sVar2.e;
                    n6tVar3.getClass();
                    try {
                        th9 th9VarE = ys3Var.b.e(e78.D(n6tVar3.a));
                        if (th9VarE == null) {
                            kbtVar = null;
                        } else {
                            try {
                                vs3 vs3Var = new vs3((tsw) th9VarE.d.get(0));
                                vkf vkfVar3 = vs3Var.b;
                                String str8 = vs3Var.c;
                                n5g n5gVar2 = vs3Var.a;
                                vkf vkfVar4 = vs3Var.g;
                                String strF4 = vkfVar4.f("Content-Type");
                                String strF5 = vkfVar4.f("Content-Length");
                                m6t m6tVar = new m6t();
                                n5gVar2.getClass();
                                m6tVar.a = n5gVar2;
                                m6tVar.f(str8, null);
                                vkfVar3.getClass();
                                m6tVar.c = vkfVar3.l();
                                n6t n6tVarB = m6tVar.b();
                                new ArrayList(20);
                                aor aorVar = vs3Var.d;
                                aorVar.getClass();
                                int i8 = vs3Var.e;
                                String str9 = vs3Var.f;
                                str9.getClass();
                                lb1 lb1VarL2 = vkfVar4.l();
                                us3 us3Var = new us3(th9VarE, strF4, strF5);
                                iif iifVar = vs3Var.h;
                                long j6 = vs3Var.i;
                                long j7 = vs3Var.j;
                                if (i8 < 0) {
                                    k530.d(fbu.f(i8, "code < 0: "));
                                    return null;
                                }
                                vkf vkfVarK = lb1VarL2.k();
                                kbtVar = new kbt(n6tVarB, aorVar, str9, i8, iifVar, vkfVarK, us3Var, null, null, null, j6, j7, null);
                                if (n5gVar2.equals(n6tVar3.a) && str8.equals(n6tVar3.b)) {
                                    Set setZ = e78.Z(vkfVarK);
                                    if (!(setZ instanceof Collection) || !setZ.isEmpty()) {
                                        Iterator it = setZ.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                String str10 = (String) it.next();
                                                if (!Intrinsics.f(vkfVar3.q(str10), n6tVar3.c.q(str10))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                pbt pbtVar4 = kbtVar.h;
                                if (pbtVar4 != null) {
                                    ua20.d(pbtVar4);
                                }
                                kbtVar = null;
                            } catch (IOException unused) {
                                ua20.d(th9VarE);
                            }
                        }
                    } catch (IOException unused2) {
                    }
                } else {
                    kbtVar = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                n6t n6tVar4 = w1sVar2.e;
                n6tVar4.getClass();
                if (kbtVar != null) {
                    time = kbtVar.l;
                    j2 = kbtVar.m;
                    vkf vkfVar5 = kbtVar.g;
                    int size = vkfVar5.size();
                    int i9 = 0;
                    dateA = null;
                    dateA2 = null;
                    dateA3 = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    int iY = -1;
                    while (i9 < size) {
                        String strK = vkfVar5.k(i9);
                        long j8 = jCurrentTimeMillis;
                        String strP = vkfVar5.p(i9);
                        int i10 = i9;
                        if (c.n(strK, "Date", true)) {
                            str4 = strP;
                            dateA3 = de8.a(strP);
                        } else if (c.n(strK, "Expires", true)) {
                            dateA = de8.a(strP);
                        } else if (c.n(strK, "Last-Modified", true)) {
                            str3 = strP;
                            dateA2 = de8.a(strP);
                        } else if (c.n(strK, HttpHeaders.Names.ETAG, true)) {
                            str2 = strP;
                        } else if (c.n(strK, HttpHeaders.Names.AGE, true)) {
                            iY = ua20.y(-1, strP);
                        }
                        i9 = i10 + 1;
                        jCurrentTimeMillis = j8;
                    }
                    j = jCurrentTimeMillis;
                    i3 = iY;
                } else {
                    j = jCurrentTimeMillis;
                    i3 = -1;
                    dateA = null;
                    time = 0;
                    j2 = 0;
                    dateA2 = null;
                    dateA3 = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                TimeUnit timeUnit = TimeUnit.SECONDS;
                byte b2 = 3;
                if (kbtVar == null) {
                    fzqVar = new fzq(n6tVar4, null, b2);
                    n6tVar = n6tVar4;
                    b = 3;
                    obj = null;
                } else {
                    n5g n5gVar3 = n6tVar4.a;
                    vkf vkfVar6 = n6tVar4.c;
                    if (n5gVar3.j && kbtVar.f == null) {
                        obj = null;
                        fzqVar = new fzq(n6tVar4, obj, (byte) 3);
                        b = 3;
                    } else {
                        Date date = dateA;
                        b = 3;
                        obj = null;
                        if (vbh.R(n6tVar4, kbtVar)) {
                            at3 at3VarA = n6tVar4.a();
                            if (!at3VarA.a && vkfVar6.f("If-Modified-Since") == null && vkfVar6.f(HttpHeaders.Names.IF_NONE_MATCH) == null) {
                                at3 at3VarA2 = kbtVar.a();
                                long jMax = dateA3 != null ? Math.max(0L, j2 - dateA3.getTime()) : 0L;
                                if (i3 != -1) {
                                    jMax = Math.max(jMax, timeUnit.toMillis(i3));
                                }
                                long j9 = jMax + (j2 - time) + (j - j2);
                                int i11 = kbtVar.a().c;
                                if (i11 != -1) {
                                    time2 = timeUnit.toMillis(i11);
                                } else {
                                    if (date != null) {
                                        time2 = date.getTime() - (dateA3 != null ? dateA3.getTime() : j2);
                                        if (time2 <= 0) {
                                            time2 = 0;
                                        }
                                    } else {
                                        if (dateA2 == null || kbtVar.b.a.g() != null) {
                                            j3 = 0;
                                        } else {
                                            if (dateA3 != null) {
                                                time = dateA3.getTime();
                                            }
                                            long time3 = time - dateA2.getTime();
                                            j3 = 0;
                                            if (time3 > 0) {
                                                time2 = time3 / 10;
                                            }
                                        }
                                        time2 = j3;
                                    }
                                    i4 = at3VarA.c;
                                    if (i4 != -1) {
                                        time2 = Math.min(time2, timeUnit.toMillis(i4));
                                    }
                                    i5 = at3VarA.i;
                                    if (i5 != -1) {
                                        millis = timeUnit.toMillis(i5);
                                    } else {
                                        millis = j3;
                                    }
                                    if (!at3VarA2.g || (i6 = at3VarA.h) == -1) {
                                        millis2 = j3;
                                    } else {
                                        millis2 = timeUnit.toMillis(i6);
                                    }
                                    if (at3VarA2.a) {
                                        if (str2 != null) {
                                            str6 = str2;
                                            str5 = HttpHeaders.Names.IF_NONE_MATCH;
                                        } else if (dateA2 != null) {
                                            str5 = "If-Modified-Since";
                                            str6 = str3;
                                        } else if (dateA3 != null) {
                                            str5 = "If-Modified-Since";
                                            str6 = str4;
                                        } else {
                                            b = 3;
                                            n6tVar = n6tVar4;
                                            obj = null;
                                            fzqVar = new fzq(n6tVar, obj, b);
                                        }
                                        lb1 lb1VarL3 = vkfVar6.l();
                                        str6.getClass();
                                        lb1VarL3.f(str5, str6);
                                        m6t m6tVarB2 = n6tVar4.b();
                                        m6tVarB2.c = lb1VarL3.k().l();
                                        b = 3;
                                        fzqVar = new fzq(m6tVarB2.b(), kbtVar, b);
                                        n6tVar = n6tVar4;
                                        obj = null;
                                    } else {
                                        j4 = j9 + millis;
                                        if (j4 < millis2 + time2) {
                                            jbtVarC = kbtVar.c();
                                            if (j4 >= time2) {
                                                jbtVarC.f.d(HttpHeaders.Names.WARNING, "110 HttpURLConnection \"Response is stale\"");
                                            }
                                            if (j9 > CoreConstants.MILLIS_IN_ONE_DAY && kbtVar.a().c == -1 && date == null) {
                                                jbtVarC.f.d(HttpHeaders.Names.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                                            }
                                            b = 3;
                                            obj = null;
                                            fzqVar = new fzq(obj, jbtVarC.a(), b);
                                            n6tVar = n6tVar4;
                                        } else {
                                            if (str2 != null) {
                                                str6 = str2;
                                                str5 = HttpHeaders.Names.IF_NONE_MATCH;
                                            } else if (dateA2 != null) {
                                                str5 = "If-Modified-Since";
                                                str6 = str3;
                                            } else if (dateA3 != null) {
                                                str5 = "If-Modified-Since";
                                                str6 = str4;
                                            } else {
                                                b = 3;
                                                n6tVar = n6tVar4;
                                                obj = null;
                                                fzqVar = new fzq(n6tVar, obj, b);
                                            }
                                            lb1 lb1VarL4 = vkfVar6.l();
                                            str6.getClass();
                                            lb1VarL4.f(str5, str6);
                                            m6t m6tVarB3 = n6tVar4.b();
                                            m6tVarB3.c = lb1VarL4.k().l();
                                            b = 3;
                                            fzqVar = new fzq(m6tVarB3.b(), kbtVar, b);
                                            n6tVar = n6tVar4;
                                            obj = null;
                                        }
                                    }
                                }
                                j3 = 0;
                                i4 = at3VarA.c;
                                if (i4 != -1) {
                                    time2 = Math.min(time2, timeUnit.toMillis(i4));
                                }
                                i5 = at3VarA.i;
                                if (i5 != -1) {
                                    millis = timeUnit.toMillis(i5);
                                } else {
                                    millis = j3;
                                }
                                if (at3VarA2.g) {
                                    millis2 = j3;
                                } else {
                                    millis2 = j3;
                                }
                                if (at3VarA2.a) {
                                    j4 = j9 + millis;
                                    if (j4 < millis2 + time2) {
                                        jbtVarC = kbtVar.c();
                                        if (j4 >= time2) {
                                            jbtVarC.f.d(HttpHeaders.Names.WARNING, "110 HttpURLConnection \"Response is stale\"");
                                        }
                                        if (j9 > CoreConstants.MILLIS_IN_ONE_DAY) {
                                            jbtVarC.f.d(HttpHeaders.Names.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                                        }
                                        b = 3;
                                        obj = null;
                                        fzqVar = new fzq(obj, jbtVarC.a(), b);
                                        n6tVar = n6tVar4;
                                    } else {
                                        if (str2 != null) {
                                            str6 = str2;
                                            str5 = HttpHeaders.Names.IF_NONE_MATCH;
                                        } else if (dateA2 != null) {
                                            str5 = "If-Modified-Since";
                                            str6 = str3;
                                        } else if (dateA3 != null) {
                                            str5 = "If-Modified-Since";
                                            str6 = str4;
                                        } else {
                                            b = 3;
                                            n6tVar = n6tVar4;
                                            obj = null;
                                            fzqVar = new fzq(n6tVar, obj, b);
                                        }
                                        lb1 lb1VarL5 = vkfVar6.l();
                                        str6.getClass();
                                        lb1VarL5.f(str5, str6);
                                        m6t m6tVarB4 = n6tVar4.b();
                                        m6tVarB4.c = lb1VarL5.k().l();
                                        b = 3;
                                        fzqVar = new fzq(m6tVarB4.b(), kbtVar, b);
                                        n6tVar = n6tVar4;
                                        obj = null;
                                    }
                                } else {
                                    if (str2 != null) {
                                        str6 = str2;
                                        str5 = HttpHeaders.Names.IF_NONE_MATCH;
                                    } else if (dateA2 != null) {
                                        str5 = "If-Modified-Since";
                                        str6 = str3;
                                    } else if (dateA3 != null) {
                                        str5 = "If-Modified-Since";
                                        str6 = str4;
                                    } else {
                                        b = 3;
                                        n6tVar = n6tVar4;
                                        obj = null;
                                        fzqVar = new fzq(n6tVar, obj, b);
                                    }
                                    lb1 lb1VarL6 = vkfVar6.l();
                                    str6.getClass();
                                    lb1VarL6.f(str5, str6);
                                    m6t m6tVarB5 = n6tVar4.b();
                                    m6tVarB5.c = lb1VarL6.k().l();
                                    b = 3;
                                    fzqVar = new fzq(m6tVarB5.b(), kbtVar, b);
                                    n6tVar = n6tVar4;
                                    obj = null;
                                }
                            } else {
                                n6tVar = n6tVar4;
                                b = 3;
                                obj = null;
                                fzqVar = new fzq(n6tVar, obj, b);
                            }
                        } else {
                            fzqVar = new fzq(n6tVar4, obj, b);
                        }
                    }
                    n6tVar = n6tVar4;
                }
                if (((n6t) fzqVar.c) != null && n6tVar.a().j) {
                    fzqVar = new fzq(obj, obj, b);
                }
                n6t n6tVar5 = (n6t) fzqVar.c;
                kbt kbtVar2 = (kbt) fzqVar.d;
                ys3 ys3Var2 = (ys3) this.b;
                if (ys3Var2 != null) {
                    synchronized (ys3Var2) {
                    }
                }
                pxa pxaVar = n1sVar.f;
                if (pxaVar == null) {
                    pxaVar = pxa.NONE;
                }
                if (kbtVar != null && kbtVar2 == null && (pbtVar3 = kbtVar.h) != null) {
                    ua20.d(pbtVar3);
                }
                if (n6tVar5 == null && kbtVar2 == null) {
                    ArrayList arrayList = new ArrayList(20);
                    n6t n6tVar6 = w1sVar2.e;
                    n6tVar6.getClass();
                    aor aorVar2 = aor.HTTP_1_1;
                    aorVar2.getClass();
                    kbtVarA = new kbt(n6tVar6, aorVar2, "Unsatisfiable Request (only-if-cached)", 504, null, new vkf((String[]) arrayList.toArray(new String[0])), ua20.c, null, null, null, -1L, System.currentTimeMillis(), null);
                    pxaVar.satisfactionFailure(n1sVar, kbtVarA);
                } else if (n6tVar5 == null) {
                    kbtVar2.getClass();
                    jbt jbtVarC3 = kbtVar2.c();
                    kbt kbtVarV = hzg.V(kbtVar2);
                    jbt.b("cacheResponse", kbtVarV);
                    jbtVarC3.i = kbtVarV;
                    kbtVarA = jbtVarC3.a();
                    pxaVar.cacheHit(n1sVar, kbtVarA);
                } else {
                    if (kbtVar2 != null) {
                        pxaVar.cacheConditionalHit(n1sVar, kbtVar2);
                    } else if (((ys3) this.b) != null) {
                        pxaVar.cacheMiss(n1sVar);
                    }
                    try {
                        kbt kbtVarB3 = ((w1s) mvgVar).b(n6tVar5);
                        if (kbtVar2 != null) {
                            if (kbtVarB3.e == 304) {
                                jbt jbtVarC4 = kbtVar2.c();
                                vkf vkfVar7 = kbtVar2.g;
                                vkf vkfVar8 = kbtVarB3.g;
                                ArrayList arrayList2 = new ArrayList(20);
                                int size2 = vkfVar7.size();
                                for (int i12 = 0; i12 < size2; i12++) {
                                    String strK2 = vkfVar7.k(i12);
                                    String strP2 = vkfVar7.p(i12);
                                    if ((!HttpHeaders.Names.WARNING.equalsIgnoreCase(strK2) || !c.t(strP2, "1", false)) && ("Content-Length".equalsIgnoreCase(strK2) || "Content-Encoding".equalsIgnoreCase(strK2) || "Content-Type".equalsIgnoreCase(strK2) || !hzg.C(strK2) || vkfVar8.f(strK2) == null)) {
                                        strK2.getClass();
                                        strP2.getClass();
                                        arrayList2.add(strK2);
                                        arrayList2.add(StringsKt.r0(strP2).toString());
                                    }
                                }
                                int size3 = vkfVar8.size();
                                for (int i13 = 0; i13 < size3; i13++) {
                                    String strK3 = vkfVar8.k(i13);
                                    if (!"Content-Length".equalsIgnoreCase(strK3) && !"Content-Encoding".equalsIgnoreCase(strK3) && !"Content-Type".equalsIgnoreCase(strK3) && hzg.C(strK3)) {
                                        String strP3 = vkfVar8.p(i13);
                                        strK3.getClass();
                                        strP3.getClass();
                                        arrayList2.add(strK3);
                                        arrayList2.add(StringsKt.r0(strP3).toString());
                                    }
                                }
                                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                                lb1 lb1Var = new lb1((byte) 4);
                                oz4.x(lb1Var.b, strArr);
                                jbtVarC4.f = lb1Var;
                                jbtVarC4.k = kbtVarB3.l;
                                jbtVarC4.l = kbtVarB3.m;
                                kbt kbtVarV2 = hzg.V(kbtVar2);
                                jbt.b("cacheResponse", kbtVarV2);
                                jbtVarC4.i = kbtVarV2;
                                kbt kbtVarV3 = hzg.V(kbtVarB3);
                                jbt.b("networkResponse", kbtVarV3);
                                jbtVarC4.h = kbtVarV3;
                                kbt kbtVarA2 = jbtVarC4.a();
                                pbt pbtVar5 = kbtVarB3.h;
                                pbtVar5.getClass();
                                pbtVar5.close();
                                ys3 ys3Var3 = (ys3) this.b;
                                ys3Var3.getClass();
                                synchronized (ys3Var3) {
                                }
                                ((ys3) this.b).getClass();
                                vs3 vs3Var2 = new vs3(kbtVarA2);
                                pbt pbtVar6 = kbtVar2.h;
                                pbtVar6.getClass();
                                th9 th9Var = ((us3) pbtVar6).b;
                                try {
                                    oh9VarC2 = th9Var.e.c(th9Var.c, th9Var.b);
                                    if (oh9VarC2 != null) {
                                        try {
                                            vs3Var2.c(oh9VarC2);
                                            oh9VarC2.c();
                                            break;
                                        } catch (IOException unused3) {
                                            if (oh9VarC2 != null) {
                                                try {
                                                    oh9VarC2.a();
                                                    break;
                                                } catch (IOException unused4) {
                                                }
                                            }
                                        }
                                    }
                                } catch (IOException unused5) {
                                    oh9VarC2 = null;
                                }
                                pxaVar.cacheHit(n1sVar, kbtVarA2);
                                return kbtVarA2;
                            }
                            pbt pbtVar7 = kbtVar2.h;
                            if (pbtVar7 != null) {
                                ua20.d(pbtVar7);
                            }
                        }
                        jbt jbtVarC5 = kbtVarB3.c();
                        kbt kbtVarV4 = hzg.V(kbtVar2);
                        jbt.b("cacheResponse", kbtVarV4);
                        jbtVarC5.i = kbtVarV4;
                        kbt kbtVarV5 = hzg.V(kbtVarB3);
                        jbt.b("networkResponse", kbtVarV5);
                        jbtVarC5.h = kbtVarV5;
                        kbtVarA = jbtVarC5.a();
                        if (((ys3) this.b) != null) {
                            if (q4g.a(kbtVarA) && vbh.R(n6tVar5, kbtVarA)) {
                                ys3 ys3Var4 = (ys3) this.b;
                                ys3Var4.getClass();
                                n6t n6tVar7 = kbtVarA.b;
                                String str11 = n6tVar7.b;
                                str11.getClass();
                                try {
                                    if (str11.equals("POST") || str11.equals("PATCH") || str11.equals("PUT") || str11.equals("DELETE") || str11.equals("MOVE")) {
                                        ys3Var4.a(n6tVar7);
                                    } else {
                                        if (str11.equals("GET") && !e78.Z(kbtVarA.g).contains("*")) {
                                            vs3 vs3Var3 = new vs3(kbtVarA);
                                            try {
                                                yh9 yh9Var = ys3Var4.b;
                                                String strD = e78.D(n6tVar7.a);
                                                Regex regex = yh9.t;
                                                oh9VarC = yh9Var.c(-1L, strD);
                                                if (oh9VarC == null) {
                                                    xs3Var = null;
                                                } else {
                                                    try {
                                                        vs3Var3.c(oh9VarC);
                                                        xs3 xs3Var2 = new xs3();
                                                        xs3Var2.f = ys3Var4;
                                                        xs3Var2.c = oh9VarC;
                                                        ygw ygwVarG = oh9VarC.g(1);
                                                        xs3Var2.d = ygwVarG;
                                                        xs3Var2.e = new ws3(ys3Var4, xs3Var2, ygwVarG);
                                                        xs3Var = xs3Var2;
                                                    } catch (IOException unused6) {
                                                        if (oh9VarC != null) {
                                                            oh9VarC.a();
                                                        }
                                                        xs3Var = null;
                                                    }
                                                }
                                            } catch (IOException unused7) {
                                                oh9VarC = null;
                                            }
                                        } else {
                                            xs3Var = null;
                                        }
                                        if (xs3Var != null) {
                                            ws3 ws3Var = (ws3) xs3Var.e;
                                            pbt pbtVar8 = kbtVarA.h;
                                            pbtVar8.getClass();
                                            ot3 ot3Var = new ot3(pbtVar8.source(), xs3Var, vbh.i(ws3Var));
                                            strF = kbtVarA.g.f("Content-Type");
                                            if (strF == null) {
                                                str7 = null;
                                            } else {
                                                str7 = strF;
                                            }
                                            long jContentLength2 = kbtVarA.h.contentLength();
                                            jbt jbtVarC6 = kbtVarA.c();
                                            jbtVarC6.g = new z1s(str7, jContentLength2, new j1s(ot3Var), (byte) 0);
                                            kbtVarA = jbtVarC6.a();
                                        }
                                        if (kbtVar2 != null) {
                                            pxaVar.cacheMiss(n1sVar);
                                        }
                                    }
                                    break;
                                } catch (IOException unused8) {
                                }
                                xs3Var = null;
                                if (xs3Var != null) {
                                    ws3 ws3Var2 = (ws3) xs3Var.e;
                                    pbt pbtVar9 = kbtVarA.h;
                                    pbtVar9.getClass();
                                    ot3 ot3Var2 = new ot3(pbtVar9.source(), xs3Var, vbh.i(ws3Var2));
                                    strF = kbtVarA.g.f("Content-Type");
                                    if (strF == null) {
                                        str7 = null;
                                    } else {
                                        str7 = strF;
                                    }
                                    long jContentLength3 = kbtVarA.h.contentLength();
                                    jbt jbtVarC7 = kbtVarA.c();
                                    jbtVarC7.g = new z1s(str7, jContentLength3, new j1s(ot3Var2), (byte) 0);
                                    kbtVarA = jbtVarC7.a();
                                }
                                if (kbtVar2 != null) {
                                    pxaVar.cacheMiss(n1sVar);
                                }
                            } else {
                                String str12 = n6tVar5.b;
                                str12.getClass();
                                if (str12.equals("POST") || str12.equals("PATCH") || str12.equals("PUT") || str12.equals("DELETE") || str12.equals("MOVE")) {
                                    try {
                                        ((ys3) this.b).a(n6tVar5);
                                        break;
                                    } catch (IOException unused9) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        if (kbtVar != null && (pbtVar2 = kbtVar.h) != null) {
                            ua20.d(pbtVar2);
                        }
                        throw th;
                    }
                }
                return kbtVarA;
            default:
                mvgVar.getClass();
                w1s w1sVar3 = (w1s) mvgVar;
                n6t n6tVar8 = w1sVar3.e;
                n1s n1sVar2 = w1sVar3.a;
                int i14 = 0;
                kbt kbtVar3 = null;
                List listT0 = y9a.b;
                n6t n6tVarA = n6tVar8;
                while (true) {
                    boolean z = true;
                    while (true) {
                        n6tVarA.getClass();
                        if (n1sVar2.m != null) {
                            k530.f("Check failed.");
                            return null;
                        }
                        synchronized (n1sVar2) {
                            if (n1sVar2.o) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                            }
                            if (n1sVar2.n) {
                                throw new IllegalStateException("Check failed.");
                            }
                            Unit unit = Unit.a;
                        }
                        if (z) {
                            e0a e0aVar = n1sVar2.e;
                            n5g n5gVar4 = n6tVarA.a;
                            OkHttpClient okHttpClient = n1sVar2.b;
                            if (n5gVar4.j) {
                                sslSocketFactory = okHttpClient.sslSocketFactory();
                                hostnameVerifier = okHttpClient.hostnameVerifier();
                                yc4VarCertificatePinner = okHttpClient.certificatePinner();
                            } else {
                                sslSocketFactory = null;
                                hostnameVerifier = null;
                                yc4VarCertificatePinner = null;
                            }
                            n1sVar2.j = new qza(e0aVar, new uu(n5gVar4.d, n5gVar4.e, okHttpClient.dns(), okHttpClient.socketFactory(), sslSocketFactory, hostnameVerifier, yc4VarCertificatePinner, okHttpClient.proxyAuthenticator(), okHttpClient.proxy(), okHttpClient.protocols(), okHttpClient.connectionSpecs(), okHttpClient.proxySelector()), n1sVar2, n1sVar2.f);
                        }
                        try {
                            if (n1sVar2.q) {
                                throw new IOException("Canceled");
                            }
                            try {
                                try {
                                    kbtVarB = w1sVar3.b(n6tVarA);
                                } catch (RouteException e) {
                                    if (!b(e.c, n1sVar2, n6tVarA, false)) {
                                        IOException iOException = e.b;
                                        listT0.getClass();
                                        Iterator it2 = listT0.iterator();
                                        while (it2.hasNext()) {
                                            lza.a(iOException, (Exception) it2.next());
                                        }
                                        throw iOException;
                                    }
                                    listT0 = CollectionsKt.t0(listT0, e.b);
                                    n1sVar2.e(true);
                                    z = false;
                                }
                            } catch (IOException e2) {
                                if (!b(e2, n1sVar2, n6tVarA, !(e2 instanceof ConnectionShutdownException))) {
                                    listT0.getClass();
                                    Iterator it3 = listT0.iterator();
                                    while (it3.hasNext()) {
                                        lza.a(e2, (Exception) it3.next());
                                    }
                                    throw e2;
                                }
                                listT0 = CollectionsKt.t0(listT0, e2);
                                n1sVar2.e(true);
                                z = false;
                            }
                        } catch (Throwable th2) {
                            n1sVar2.e(true);
                            throw th2;
                        }
                        break;
                        n1sVar2.e(true);
                        z = false;
                    }
                    if (kbtVar3 != null) {
                        jbt jbtVarC8 = kbtVarB.c();
                        jbt jbtVarC9 = kbtVar3.c();
                        jbtVarC9.g = null;
                        kbt kbtVarA3 = jbtVarC9.a();
                        if (kbtVarA3.h != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        jbtVarC8.j = kbtVarA3;
                        kbtVarB = jbtVarC8.a();
                    }
                    kbtVar3 = kbtVarB;
                    oza ozaVar = n1sVar2.m;
                    n6tVarA = a(kbtVar3, ozaVar);
                    if (n6tVarA != null) {
                        t6t t6tVar2 = n6tVarA.d;
                        if (t6tVar2 == null || !t6tVar2.isOneShot()) {
                            pbt pbtVar10 = kbtVar3.h;
                            if (pbtVar10 != null) {
                                ua20.d(pbtVar10);
                            }
                            i14++;
                            if (i14 > 20) {
                                throw new ProtocolException("Too many follow-up requests: " + i14);
                            }
                            n1sVar2.e(true);
                        }
                    } else if (ozaVar != null && ozaVar.e) {
                        n1sVar2.j();
                    }
                    n1sVar2.e(false);
                    return kbtVar3;
                }
        }
    }

    public /* synthetic */ el3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

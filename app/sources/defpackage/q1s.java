package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.internal.connection.RouteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q1s extends m3g implements vz5 {
    public final wwt b;
    public Socket c;
    public Socket d;
    public iif e;
    public aor f;
    public v3g g;
    public j1s h;
    public i1s i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public q1s(e0a e0aVar, wwt wwtVar) {
        e0aVar.getClass();
        wwtVar.getClass();
        this.b = wwtVar;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(OkHttpClient okHttpClient, wwt wwtVar, IOException iOException) {
        wwtVar.getClass();
        iOException.getClass();
        if (wwtVar.b.type() != Proxy.Type.DIRECT) {
            uu uuVar = wwtVar.a;
            uuVar.h.connectFailed(uuVar.i.i(), wwtVar.b.address(), iOException);
        }
        uyt routeDatabase = okHttpClient.getRouteDatabase();
        synchronized (routeDatabase) {
            routeDatabase.a.add(wwtVar);
        }
    }

    @Override // defpackage.m3g
    public final synchronized void a(v3g v3gVar, suv suvVar) {
        suvVar.getClass();
        this.o = (suvVar.a & 16) != 0 ? suvVar.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.m3g
    public final void b(c4g c4gVar) {
        c4gVar.c(eta.REFUSED_STREAM, null);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[LOOP:0: B:18:0x0061->B:116:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x012d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0133  */
    /* JADX WARN: Code duplicated, block: B:79:0x0137  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    /* JADX WARN: Code duplicated, block: B:87:0x014b  */
    public final void c(int i, int i2, int i3, int i4, boolean z, xv3 xv3Var, pxa pxaVar) throws Throwable {
        xv3 xv3Var2;
        pxa pxaVar2;
        IOException iOException;
        Socket socket;
        Socket socket2;
        pxaVar.getClass();
        if (this.f != null) {
            k530.f("already connected");
            return;
        }
        List list = this.b.a.k;
        t26 t26Var = new t26(list);
        uu uuVar = this.b.a;
        if (uuVar.c == null) {
            if (!list.contains(s26.f)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.i.d;
            yeq yeqVar = yeq.a;
            if (!yeq.a.h(str)) {
                throw new RouteException(new UnknownServiceException(d6e.B("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (uuVar.j.contains(aor.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                wwt wwtVar = this.b;
                try {
                    if (wwtVar.a.c != null && wwtVar.b.type() == Proxy.Type.HTTP) {
                        try {
                            f(i, i2, i3, xv3Var, pxaVar);
                            xv3Var2 = xv3Var;
                            pxaVar2 = pxaVar;
                            try {
                                if (this.c == null) {
                                    break;
                                }
                                try {
                                    g(t26Var, i4, xv3Var2, pxaVar2);
                                    wwt wwtVar2 = this.b;
                                    pxaVar2.connectEnd(xv3Var2, wwtVar2.c, wwtVar2.b, this.f);
                                    break;
                                } catch (IOException e) {
                                    e = e;
                                    iOException = e;
                                    socket = this.d;
                                    if (socket != null) {
                                        ua20.e(socket);
                                    }
                                    socket2 = this.c;
                                    if (socket2 != null) {
                                        ua20.e(socket2);
                                    }
                                    this.d = null;
                                    this.c = null;
                                    this.h = null;
                                    this.i = null;
                                    this.e = null;
                                    this.f = null;
                                    this.g = null;
                                    this.o = 1;
                                    wwt wwtVar3 = this.b;
                                    pxaVar2.connectFailed(xv3Var2, wwtVar3.c, wwtVar3.b, null, iOException);
                                    if (routeException == null) {
                                        routeException = new RouteException(iOException);
                                    } else {
                                        lza.a(routeException.b, iOException);
                                        routeException.c = iOException;
                                    }
                                    if (z) {
                                        throw routeException;
                                    }
                                    t26Var.d = true;
                                    if (t26Var.c) {
                                        throw routeException;
                                    }
                                    if (!(iOException instanceof ProtocolException)) {
                                        throw routeException;
                                    }
                                    if (!(iOException instanceof InterruptedIOException)) {
                                        throw routeException;
                                    }
                                    if (!(iOException instanceof SSLHandshakeException)) {
                                    }
                                    if (!(iOException instanceof SSLPeerUnverifiedException)) {
                                        throw routeException;
                                    }
                                    if (iOException instanceof SSLException) {
                                        throw routeException;
                                    }
                                }
                            } catch (IOException e2) {
                                e = e2;
                                iOException = e;
                                socket = this.d;
                                if (socket != null) {
                                    ua20.e(socket);
                                }
                                socket2 = this.c;
                                if (socket2 != null) {
                                    ua20.e(socket2);
                                }
                                this.d = null;
                                this.c = null;
                                this.h = null;
                                this.i = null;
                                this.e = null;
                                this.f = null;
                                this.g = null;
                                this.o = 1;
                                wwt wwtVar4 = this.b;
                                pxaVar2.connectFailed(xv3Var2, wwtVar4.c, wwtVar4.b, null, iOException);
                                if (routeException == null) {
                                    routeException = new RouteException(iOException);
                                } else {
                                    lza.a(routeException.b, iOException);
                                    routeException.c = iOException;
                                }
                                if (z) {
                                    throw routeException;
                                }
                                t26Var.d = true;
                                if (t26Var.c) {
                                    throw routeException;
                                }
                                if (!(iOException instanceof ProtocolException)) {
                                    throw routeException;
                                }
                                if (!(iOException instanceof InterruptedIOException)) {
                                    throw routeException;
                                }
                                if (!(iOException instanceof SSLHandshakeException)) {
                                }
                                if (!(iOException instanceof SSLPeerUnverifiedException)) {
                                    throw routeException;
                                }
                                if (iOException instanceof SSLException) {
                                    throw routeException;
                                }
                            }
                        } catch (IOException e3) {
                            e = e3;
                            xv3Var2 = xv3Var;
                            pxaVar2 = pxaVar;
                        }
                    } else {
                        xv3Var2 = xv3Var;
                        pxaVar2 = pxaVar;
                        try {
                            e(i, i2, xv3Var2, pxaVar2);
                            g(t26Var, i4, xv3Var2, pxaVar2);
                            wwt wwtVar5 = this.b;
                            pxaVar2.connectEnd(xv3Var2, wwtVar5.c, wwtVar5.b, this.f);
                            break;
                            break;
                        } catch (IOException e4) {
                            e = e4;
                            iOException = e;
                            socket = this.d;
                            if (socket != null) {
                                ua20.e(socket);
                            }
                            socket2 = this.c;
                            if (socket2 != null) {
                                ua20.e(socket2);
                            }
                            this.d = null;
                            this.c = null;
                            this.h = null;
                            this.i = null;
                            this.e = null;
                            this.f = null;
                            this.g = null;
                            this.o = 1;
                            wwt wwtVar6 = this.b;
                            pxaVar2.connectFailed(xv3Var2, wwtVar6.c, wwtVar6.b, null, iOException);
                            if (routeException == null) {
                                routeException = new RouteException(iOException);
                            } else {
                                lza.a(routeException.b, iOException);
                                routeException.c = iOException;
                            }
                            if (z) {
                                throw routeException;
                            }
                            t26Var.d = true;
                            if (t26Var.c) {
                                throw routeException;
                            }
                            if (!(iOException instanceof ProtocolException)) {
                                throw routeException;
                            }
                            if (!(iOException instanceof InterruptedIOException)) {
                                throw routeException;
                            }
                            if (!(iOException instanceof SSLHandshakeException)) {
                            }
                            if (!(iOException instanceof SSLPeerUnverifiedException)) {
                                throw routeException;
                            }
                            if (iOException instanceof SSLException) {
                                throw routeException;
                            }
                        }
                    }
                } catch (IOException e5) {
                    e = e5;
                    xv3Var2 = xv3Var;
                    pxaVar2 = pxaVar;
                    iOException = e;
                    socket = this.d;
                    if (socket != null) {
                        ua20.e(socket);
                    }
                    socket2 = this.c;
                    if (socket2 != null) {
                        ua20.e(socket2);
                    }
                    this.d = null;
                    this.c = null;
                    this.h = null;
                    this.i = null;
                    this.e = null;
                    this.f = null;
                    this.g = null;
                    this.o = 1;
                    wwt wwtVar7 = this.b;
                    pxaVar2.connectFailed(xv3Var2, wwtVar7.c, wwtVar7.b, null, iOException);
                    if (routeException == null) {
                        routeException = new RouteException(iOException);
                    } else {
                        lza.a(routeException.b, iOException);
                        routeException.c = iOException;
                    }
                    if (z) {
                        throw routeException;
                    }
                    t26Var.d = true;
                    if (t26Var.c) {
                        throw routeException;
                    }
                    if (!(iOException instanceof ProtocolException)) {
                        throw routeException;
                    }
                    if (!(iOException instanceof InterruptedIOException)) {
                        throw routeException;
                    }
                    if (!(iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) {
                        throw routeException;
                    }
                    if (!(iOException instanceof SSLPeerUnverifiedException)) {
                        throw routeException;
                    }
                    if (iOException instanceof SSLException) {
                        throw routeException;
                    }
                }
            } catch (IOException e6) {
                e = e6;
            }
        }
        wwt wwtVar8 = this.b;
        if (wwtVar8.a.c != null && wwtVar8.b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void e(int i, int i2, xv3 xv3Var, pxa pxaVar) throws IOException {
        Socket socketCreateSocket;
        wwt wwtVar = this.b;
        Proxy proxy = wwtVar.b;
        uu uuVar = wwtVar.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : o1s.a[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = uuVar.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        pxaVar.connectStart(xv3Var, this.b.c, proxy);
        socketCreateSocket.setSoTimeout(i2);
        try {
            yeq yeqVar = yeq.a;
            yeq.a.e(socketCreateSocket, this.b.c, i);
            try {
                Logger logger = t3o.a;
                srw srwVar = new srw(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                this.h = new j1s(new d82(srwVar, new d82(inputStream, srwVar)));
                srw srwVar2 = new srw(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                this.i = new i1s(new c82(srwVar2, new c82(outputStream, srwVar2)));
            } catch (NullPointerException e) {
                if (Intrinsics.f(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, xv3 xv3Var, pxa pxaVar) throws IOException {
        int i4;
        xv3 xv3Var2 = xv3Var;
        m6t m6tVar = new m6t();
        wwt wwtVar = this.b;
        m6tVar.a = wwtVar.a.i;
        OkHttpClient okHttpClient = null;
        m6tVar.f("CONNECT", null);
        uu uuVar = wwtVar.a;
        boolean z = true;
        m6tVar.e("Host", ua20.w(uuVar.i, true));
        m6tVar.e("Proxy-Connection", "Keep-Alive");
        m6tVar.e("User-Agent", "okhttp/4.12.1");
        n6t n6tVarB = m6tVar.b();
        lb1 lb1Var = new lb1((byte) 4);
        aor aorVar = aor.HTTP_1_1;
        aorVar.getClass();
        z1s z1sVar = ua20.c;
        vbh.l("Proxy-Authenticate");
        vbh.n("OkHttp-Preemptive", "Proxy-Authenticate");
        lb1Var.o("Proxy-Authenticate");
        lb1Var.f("Proxy-Authenticate", "OkHttp-Preemptive");
        n6t n6tVarB2 = uuVar.f.b(wwtVar, new kbt(n6tVarB, aorVar, "Preemptive Authenticate", 407, null, lb1Var.k(), z1sVar, null, null, null, -1L, -1L, null));
        if (n6tVarB2 != null) {
            n6tVarB = n6tVarB2;
        }
        n5g n5gVar = n6tVarB.a;
        int i5 = 0;
        while (i5 < 21) {
            e(i, i2, xv3Var2, pxaVar);
            String str = "CONNECT " + ua20.w(n5gVar, z) + " HTTP/1.1";
            while (true) {
                j1s j1sVar = this.h;
                j1sVar.getClass();
                i1s i1sVar = this.i;
                i1sVar.getClass();
                i3g i3gVar = new i3g(okHttpClient, this, j1sVar, i1sVar);
                evy evyVarTimeout = j1sVar.b.timeout();
                long j = i2;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                evyVarTimeout.g(j, timeUnit);
                i4 = i5;
                i1sVar.b.timeout().g(i3, timeUnit);
                i3gVar.i(n6tVarB.c, str);
                i3gVar.c();
                jbt jbtVarF = i3gVar.f(false);
                jbtVarF.getClass();
                jbtVarF.a = n6tVarB;
                kbt kbtVarA = jbtVarF.a();
                int i6 = kbtVarA.e;
                long jK = ua20.k(kbtVarA);
                if (jK != -1) {
                    g3g g3gVarH = i3gVar.h(jK);
                    ua20.u(g3gVarH, Integer.MAX_VALUE);
                    g3gVarH.close();
                }
                if (i6 == 200) {
                    if (j1sVar.c.x0() && i1sVar.c.x0()) {
                        n6tVarB = null;
                        break;
                    } else {
                        k530.n("TLS tunnel buffered too many bytes!");
                        return;
                    }
                }
                if (i6 != 407) {
                    k530.n(fbu.f(i6, "Unexpected response code for CONNECT: "));
                    return;
                }
                n6tVarB = uuVar.f.b(wwtVar, kbtVarA);
                if (n6tVarB == null) {
                    k530.n("Failed to authenticate with proxy");
                    return;
                }
                String strF = kbtVarA.g.f("Connection");
                if (strF == null) {
                    strF = null;
                }
                if ("close".equalsIgnoreCase(strF)) {
                    break;
                }
                i2 = i2;
                i5 = i4;
                okHttpClient = null;
            }
            if (n6tVarB == null) {
                return;
            }
            Socket socket = this.c;
            if (socket != null) {
                ua20.e(socket);
            }
            this.c = null;
            this.i = null;
            this.h = null;
            pxaVar.connectEnd(xv3Var, wwtVar.c, wwtVar.b, null);
            i5 = i4 + 1;
            okHttpClient = null;
            xv3Var2 = xv3Var;
            z = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(t26 t26Var, int i, xv3 xv3Var, pxa pxaVar) throws Throwable {
        aor aorVarA;
        uu uuVar = this.b.a;
        if (uuVar.c == null) {
            List list = uuVar.j;
            aor aorVar = aor.H2_PRIOR_KNOWLEDGE;
            boolean zContains = list.contains(aorVar);
            Socket socket = this.c;
            if (!zContains) {
                this.d = socket;
                this.f = aor.HTTP_1_1;
                return;
            } else {
                this.d = socket;
                this.f = aorVar;
                l(i);
                return;
            }
        }
        pxaVar.secureConnectStart(xv3Var);
        uu uuVar2 = this.b.a;
        SSLSocketFactory sSLSocketFactory = uuVar2.c;
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.c;
            n5g n5gVar = uuVar2.i;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket2, n5gVar.d, n5gVar.e, true);
            socketCreateSocket.getClass();
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                s26 s26VarA = t26Var.a(sSLSocket2);
                if (s26VarA.b) {
                    yeq yeqVar = yeq.a;
                    yeq.a.d(sSLSocket2, uuVar2.i.d, uuVar2.j);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                iif iifVarC = isg.C(session);
                HostnameVerifier hostnameVerifier = uuVar2.d;
                hostnameVerifier.getClass();
                boolean zVerify = hostnameVerifier.verify(uuVar2.i.d, session);
                byte b = 2;
                if (!zVerify) {
                    List listA = iifVarC.a();
                    if (listA.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + uuVar2.i.d + " not verified (no certificates)");
                    }
                    Object obj = listA.get(0);
                    obj.getClass();
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(uuVar2.i.d);
                    sb.append(" not verified:\n              |    certificate: ");
                    yc4 yc4Var = yc4.c;
                    StringBuilder sb2 = new StringBuilder("sha256/");
                    cs3 cs3Var = cs3.e;
                    byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                    encoded.getClass();
                    sb2.append(hct.B(-1234567890, encoded).c("SHA-256").a());
                    sb.append(sb2.toString());
                    sb.append("\n              |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(CollectionsKt.s0(p2o.a(x509Certificate, 7), p2o.a(x509Certificate, 2)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(ndx.d(sb.toString()));
                }
                if (vc4.a(iifVarC)) {
                    throw new SSLPeerUnverifiedException("Hostname " + uuVar2.i.d + " not verified (blocklisted by OkHttp)");
                }
                yc4 yc4Var2 = uuVar2.e;
                yc4Var2.getClass();
                this.e = new iif(iifVarC.a, iifVarC.b, iifVarC.c, new xc4(yc4Var2, iifVarC, uuVar2, b));
                yc4Var2.a(uuVar2.i.d, new v91(this, (byte) 15));
                if (s26VarA.b) {
                    yeq yeqVar2 = yeq.a;
                    strF = yeq.a.f(sSLSocket2);
                }
                this.d = sSLSocket2;
                Logger logger = t3o.a;
                srw srwVar = new srw(sSLSocket2);
                InputStream inputStream = sSLSocket2.getInputStream();
                inputStream.getClass();
                this.h = new j1s(new d82(srwVar, new d82(inputStream, srwVar)));
                srw srwVar2 = new srw(sSLSocket2);
                OutputStream outputStream = sSLSocket2.getOutputStream();
                outputStream.getClass();
                this.i = new i1s(new c82(srwVar2, new c82(outputStream, srwVar2)));
                if (strF != null) {
                    aor.Companion.getClass();
                    aorVarA = znr.a(strF);
                } else {
                    aorVarA = aor.HTTP_1_1;
                }
                this.f = aorVarA;
                yeq yeqVar3 = yeq.a;
                yeq.a.a(sSLSocket2);
                pxaVar.secureConnectEnd(xv3Var, this.e);
                if (this.f == aor.HTTP_2) {
                    l(i);
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    yeq yeqVar4 = yeq.a;
                    yeq.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    ua20.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean h(uu uuVar, List list) {
        iif iifVar;
        byte[] bArr = ua20.a;
        byte b = 0;
        if (this.p.size() < this.o && !this.j) {
            wwt wwtVar = this.b;
            uu uuVar2 = wwtVar.a;
            uu uuVar3 = wwtVar.a;
            boolean zA = uuVar2.a(uuVar);
            n5g n5gVar = uuVar.i;
            String str = n5gVar.d;
            if (zA) {
                if (Intrinsics.f(str, uuVar3.i.d)) {
                    return true;
                }
                if (this.g != null && list != null) {
                    List<wwt> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (wwt wwtVar2 : list2) {
                            Proxy.Type type = wwtVar2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && wwtVar.b.type() == type2 && Intrinsics.f(wwtVar.c, wwtVar2.c)) {
                                if (uuVar.d != p2o.a) {
                                    break;
                                }
                                byte[] bArr2 = ua20.a;
                                n5g n5gVar2 = uuVar3.i;
                                if (n5gVar.e != n5gVar2.e) {
                                    break;
                                }
                                if (!Intrinsics.f(str, n5gVar2.d)) {
                                    if (!this.k && (iifVar = this.e) != null) {
                                        List listA = iifVar.a();
                                        if (listA.isEmpty()) {
                                            break;
                                        }
                                        Object obj = listA.get(0);
                                        obj.getClass();
                                        if (!p2o.c(str, (X509Certificate) obj)) {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    yc4 yc4Var = uuVar.e;
                                    yc4Var.getClass();
                                    iif iifVar2 = this.e;
                                    iifVar2.getClass();
                                    List listA2 = iifVar2.a();
                                    str.getClass();
                                    listA2.getClass();
                                    yc4Var.a(str, new xc4(yc4Var, listA2, str, b));
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = ua20.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        socket.getClass();
        Socket socket2 = this.d;
        socket2.getClass();
        j1s j1sVar = this.h;
        j1sVar.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        v3g v3gVar = this.g;
        if (v3gVar != null) {
            synchronized (v3gVar) {
                if (v3gVar.g) {
                    return false;
                }
                return v3gVar.p >= v3gVar.o || jNanoTime < v3gVar.q;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !j1sVar.x0();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final pza j(OkHttpClient okHttpClient, w1s w1sVar) throws SocketException {
        int i = w1sVar.g;
        Socket socket = this.d;
        socket.getClass();
        j1s j1sVar = this.h;
        j1sVar.getClass();
        i1s i1sVar = this.i;
        i1sVar.getClass();
        v3g v3gVar = this.g;
        if (v3gVar != null) {
            return new w3g(okHttpClient, this, w1sVar, v3gVar);
        }
        socket.setSoTimeout(i);
        evy evyVarTimeout = j1sVar.b.timeout();
        long j = i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        evyVarTimeout.g(j, timeUnit);
        i1sVar.b.timeout().g(w1sVar.h, timeUnit);
        return new i3g(okHttpClient, this, j1sVar, i1sVar);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l(int i) throws SocketException {
        int i2;
        Socket socket = this.d;
        socket.getClass();
        j1s j1sVar = this.h;
        j1sVar.getClass();
        i1s i1sVar = this.i;
        i1sVar.getClass();
        socket.setSoTimeout(0);
        mey meyVar = mey.h;
        k3g k3gVar = new k3g(meyVar);
        String str = this.b.a.i.d;
        str.getClass();
        k3gVar.e = socket;
        k3gVar.b = ua20.h + ' ' + str;
        k3gVar.f = j1sVar;
        k3gVar.g = i1sVar;
        k3gVar.h = this;
        k3gVar.c = i;
        v3g v3gVar = new v3g(k3gVar);
        this.g = v3gVar;
        suv suvVar = v3g.B;
        this.o = (suvVar.a & 16) != 0 ? suvVar.b[4] : Integer.MAX_VALUE;
        d4g d4gVar = v3gVar.y;
        synchronized (d4gVar) {
            try {
                if (d4gVar.e) {
                    throw new IOException("closed");
                }
                Logger logger = d4g.g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ua20.i(">> CONNECTION " + j3g.a.e(), new Object[0]));
                }
                d4gVar.b.F(j3g.a);
                d4gVar.b.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        d4g d4gVar2 = v3gVar.y;
        suv suvVar2 = v3gVar.r;
        synchronized (d4gVar2) {
            try {
                suvVar2.getClass();
                if (d4gVar2.e) {
                    throw new IOException("closed");
                }
                d4gVar2.c(0, Integer.bitCount(suvVar2.a) * 6, 4, 0);
                int i3 = 0;
                while (i3 < 10) {
                    boolean z = true;
                    if (((1 << i3) & suvVar2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        if (i3 != 4) {
                            i2 = i3 != 7 ? i3 : 4;
                        } else {
                            i2 = 3;
                        }
                        d4gVar2.b.writeShort(i2);
                        d4gVar2.b.writeInt(suvVar2.b[i3]);
                    }
                    i3++;
                }
                d4gVar2.b.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = v3gVar.r.a();
        if (iA != 65535) {
            v3gVar.y.i(0, iA - 65535);
        }
        meyVar.d().c(new vh9(v3gVar.d, v3gVar.z), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        wwt wwtVar = this.b;
        sb.append(wwtVar.a.i.d);
        sb.append(CoreConstants.COLON_CHAR);
        sb.append(wwtVar.a.i.e);
        sb.append(", proxy=");
        sb.append(wwtVar.b);
        sb.append(" hostAddress=");
        sb.append(wwtVar.c);
        sb.append(" cipherSuite=");
        iif iifVar = this.e;
        sb.append(iifVar != null ? iifVar.b : "none");
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}

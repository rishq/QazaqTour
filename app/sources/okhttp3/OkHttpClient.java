package okhttp3;

import defpackage.a130;
import defpackage.aor;
import defpackage.bwm;
import defpackage.c130;
import defpackage.den;
import defpackage.fn2;
import defpackage.h26;
import defpackage.k530;
import defpackage.l2s;
import defpackage.mey;
import defpackage.mi9;
import defpackage.mk9;
import defpackage.n1s;
import defpackage.n6t;
import defpackage.nvg;
import defpackage.oxa;
import defpackage.oz4;
import defpackage.s26;
import defpackage.t2o;
import defpackage.u2o;
import defpackage.ua20;
import defpackage.uyt;
import defpackage.v39;
import defpackage.vl6;
import defpackage.wc4;
import defpackage.xv3;
import defpackage.yc4;
import defpackage.yeq;
import defpackage.ys3;
import defpackage.z030;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u008f\u00012\u00020\u00012\u00020\u0002:\u0003\u0003\u0090\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0007¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010&\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010*\u001a\u00020'H\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010.\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u00100\u001a\u00020'H\u0007¢\u0006\u0004\b/\u0010)J\u000f\u00102\u001a\u00020'H\u0007¢\u0006\u0004\b1\u0010)J\u000f\u00106\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105J\u0011\u0010:\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\b8\u00109J\u000f\u0010>\u001a\u00020;H\u0007¢\u0006\u0004\b<\u0010=J\u0011\u0010B\u001a\u0004\u0018\u00010?H\u0007¢\u0006\u0004\b@\u0010AJ\u000f\u0010F\u001a\u00020CH\u0007¢\u0006\u0004\bD\u0010EJ\u000f\u0010H\u001a\u00020+H\u0007¢\u0006\u0004\bG\u0010-J\u000f\u0010L\u001a\u00020IH\u0007¢\u0006\u0004\bJ\u0010KJ\u000f\u0010P\u001a\u00020MH\u0007¢\u0006\u0004\bN\u0010OJ\u0015\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u001cH\u0007¢\u0006\u0004\bR\u0010\u001fJ\u0015\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u001cH\u0007¢\u0006\u0004\bU\u0010\u001fJ\u000f\u0010Z\u001a\u00020WH\u0007¢\u0006\u0004\bX\u0010YJ\u000f\u0010^\u001a\u00020[H\u0007¢\u0006\u0004\b\\\u0010]J\u000f\u0010b\u001a\u00020_H\u0007¢\u0006\u0004\b`\u0010aJ\u000f\u0010d\u001a\u00020_H\u0007¢\u0006\u0004\bc\u0010aJ\u000f\u0010f\u001a\u00020_H\u0007¢\u0006\u0004\be\u0010aJ\u000f\u0010h\u001a\u00020_H\u0007¢\u0006\u0004\bg\u0010aJ\u000f\u0010j\u001a\u00020_H\u0007¢\u0006\u0004\bi\u0010aJ\u000f\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bl\u0010\u0007R\u0017\u0010\u0017\u001a\u00020\u00148G¢\u0006\f\n\u0004\b\u0017\u0010m\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00188G¢\u0006\f\n\u0004\b\u001b\u0010n\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8G¢\u0006\f\n\u0004\b \u0010o\u001a\u0004\b \u0010\u001fR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8G¢\u0006\f\n\u0004\b\"\u0010o\u001a\u0004\b\"\u0010\u001fR\u0017\u0010&\u001a\u00020#8G¢\u0006\f\n\u0004\b&\u0010p\u001a\u0004\b&\u0010%R\u0017\u0010*\u001a\u00020'8G¢\u0006\f\n\u0004\b*\u0010q\u001a\u0004\b*\u0010)R\u0017\u0010.\u001a\u00020+8G¢\u0006\f\n\u0004\b.\u0010r\u001a\u0004\b.\u0010-R\u0017\u00100\u001a\u00020'8G¢\u0006\f\n\u0004\b0\u0010q\u001a\u0004\b0\u0010)R\u0017\u00102\u001a\u00020'8G¢\u0006\f\n\u0004\b2\u0010q\u001a\u0004\b2\u0010)R\u0017\u00106\u001a\u0002038G¢\u0006\f\n\u0004\b6\u0010s\u001a\u0004\b6\u00105R\u0019\u0010:\u001a\u0004\u0018\u0001078G¢\u0006\f\n\u0004\b:\u0010t\u001a\u0004\b:\u00109R\u0017\u0010>\u001a\u00020;8G¢\u0006\f\n\u0004\b>\u0010u\u001a\u0004\b>\u0010=R\u0019\u0010B\u001a\u0004\u0018\u00010?8G¢\u0006\f\n\u0004\bB\u0010v\u001a\u0004\bB\u0010AR\u0017\u0010F\u001a\u00020C8G¢\u0006\f\n\u0004\bF\u0010w\u001a\u0004\bF\u0010ER\u0017\u0010H\u001a\u00020+8G¢\u0006\f\n\u0004\bH\u0010r\u001a\u0004\bH\u0010-R\u0017\u0010L\u001a\u00020I8G¢\u0006\f\n\u0004\bL\u0010x\u001a\u0004\bL\u0010KR\u0016\u0010y\u001a\u0004\u0018\u00010M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0019\u0010|\u001a\u0004\u0018\u00010{8G¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b|\u0010~R\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u001c8G¢\u0006\f\n\u0004\bS\u0010o\u001a\u0004\bS\u0010\u001fR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u001c8G¢\u0006\f\n\u0004\bV\u0010o\u001a\u0004\bV\u0010\u001fR\u0017\u0010Z\u001a\u00020W8G¢\u0006\f\n\u0004\bZ\u0010\u007f\u001a\u0004\bZ\u0010YR\u0018\u0010^\u001a\u00020[8G¢\u0006\r\n\u0005\b^\u0010\u0080\u0001\u001a\u0004\b^\u0010]R\u001f\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018G¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0082\u0001\u0010\u0084\u0001R\u0018\u0010b\u001a\u00020_8G¢\u0006\r\n\u0005\bb\u0010\u0085\u0001\u001a\u0004\bb\u0010aR\u0018\u0010d\u001a\u00020_8G¢\u0006\r\n\u0005\bd\u0010\u0085\u0001\u001a\u0004\bd\u0010aR\u0018\u0010f\u001a\u00020_8G¢\u0006\r\n\u0005\bf\u0010\u0085\u0001\u001a\u0004\bf\u0010aR\u0018\u0010h\u001a\u00020_8G¢\u0006\r\n\u0005\bh\u0010\u0085\u0001\u001a\u0004\bh\u0010aR\u0018\u0010j\u001a\u00020_8G¢\u0006\r\n\u0005\bj\u0010\u0085\u0001\u001a\u0004\bj\u0010aR\u001d\u0010\u0087\u0001\u001a\u00030\u0086\u00018G¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0087\u0001\u0010\u0089\u0001R\u001d\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0011\u0010P\u001a\u00020M8G¢\u0006\u0006\u001a\u0004\bP\u0010O¨\u0006\u0091\u0001"}, d2 = {"Lokhttp3/OkHttpClient;", "", "Lz030;", "Lt2o;", "builder", "<init>", "(Lt2o;)V", "()V", "Ln6t;", "request", "Lxv3;", "newCall", "(Ln6t;)Lxv3;", "Lc130;", "listener", "La130;", "newWebSocket", "(Ln6t;Lc130;)La130;", "newBuilder", "()Lt2o;", "Lmi9;", "-deprecated_dispatcher", "()Lmi9;", "dispatcher", "Lh26;", "-deprecated_connectionPool", "()Lh26;", "connectionPool", "", "Lnvg;", "-deprecated_interceptors", "()Ljava/util/List;", "interceptors", "-deprecated_networkInterceptors", "networkInterceptors", "Loxa;", "-deprecated_eventListenerFactory", "()Loxa;", "eventListenerFactory", "", "-deprecated_retryOnConnectionFailure", "()Z", "retryOnConnectionFailure", "Lfn2;", "-deprecated_authenticator", "()Lfn2;", "authenticator", "-deprecated_followRedirects", "followRedirects", "-deprecated_followSslRedirects", "followSslRedirects", "Lvl6;", "-deprecated_cookieJar", "()Lvl6;", "cookieJar", "Lys3;", "-deprecated_cache", "()Lys3;", "cache", "Lmk9;", "-deprecated_dns", "()Lmk9;", "dns", "Ljava/net/Proxy;", "-deprecated_proxy", "()Ljava/net/Proxy;", "proxy", "Ljava/net/ProxySelector;", "-deprecated_proxySelector", "()Ljava/net/ProxySelector;", "proxySelector", "-deprecated_proxyAuthenticator", "proxyAuthenticator", "Ljavax/net/SocketFactory;", "-deprecated_socketFactory", "()Ljavax/net/SocketFactory;", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "-deprecated_sslSocketFactory", "()Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "Ls26;", "-deprecated_connectionSpecs", "connectionSpecs", "Laor;", "-deprecated_protocols", "protocols", "Ljavax/net/ssl/HostnameVerifier;", "-deprecated_hostnameVerifier", "()Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "Lyc4;", "-deprecated_certificatePinner", "()Lyc4;", "certificatePinner", "", "-deprecated_callTimeoutMillis", "()I", "callTimeoutMillis", "-deprecated_connectTimeoutMillis", "connectTimeoutMillis", "-deprecated_readTimeoutMillis", "readTimeoutMillis", "-deprecated_writeTimeoutMillis", "writeTimeoutMillis", "-deprecated_pingIntervalMillis", "pingIntervalMillis", "", "verifyClientState", "Lmi9;", "Lh26;", "Ljava/util/List;", "Loxa;", "Z", "Lfn2;", "Lvl6;", "Lys3;", "Lmk9;", "Ljava/net/Proxy;", "Ljava/net/ProxySelector;", "Ljavax/net/SocketFactory;", "sslSocketFactoryOrNull", "Ljavax/net/ssl/SSLSocketFactory;", "Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "Ljavax/net/ssl/X509TrustManager;", "()Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/HostnameVerifier;", "Lyc4;", "Lwc4;", "certificateChainCleaner", "Lwc4;", "()Lwc4;", "I", "", "minWebSocketMessageToCompress", "J", "()J", "Luyt;", "routeDatabase", "Luyt;", "getRouteDatabase", "()Luyt;", "Companion", "u2o", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OkHttpClient implements Cloneable, z030 {
    private final fn2 authenticator;
    private final ys3 cache;
    private final int callTimeoutMillis;
    private final wc4 certificateChainCleaner;
    private final yc4 certificatePinner;
    private final int connectTimeoutMillis;
    private final h26 connectionPool;
    private final List<s26> connectionSpecs;
    private final vl6 cookieJar;
    private final mi9 dispatcher;
    private final mk9 dns;
    private final oxa eventListenerFactory;
    private final boolean followRedirects;
    private final boolean followSslRedirects;
    private final HostnameVerifier hostnameVerifier;
    private final List<nvg> interceptors;
    private final long minWebSocketMessageToCompress;
    private final List<nvg> networkInterceptors;
    private final int pingIntervalMillis;
    private final List<aor> protocols;
    private final Proxy proxy;
    private final fn2 proxyAuthenticator;
    private final ProxySelector proxySelector;
    private final int readTimeoutMillis;
    private final boolean retryOnConnectionFailure;
    private final uyt routeDatabase;
    private final SocketFactory socketFactory;
    private final SSLSocketFactory sslSocketFactoryOrNull;
    private final int writeTimeoutMillis;
    private final X509TrustManager x509TrustManager;
    public static final u2o Companion = new u2o();
    private static final List<aor> DEFAULT_PROTOCOLS = ua20.l(aor.HTTP_2, aor.HTTP_1_1);
    private static final List<s26> DEFAULT_CONNECTION_SPECS = ua20.l(s26.e, s26.f);

    public OkHttpClient(t2o t2oVar) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        t2oVar.getClass();
        this.dispatcher = t2oVar.a;
        this.connectionPool = t2oVar.b;
        this.interceptors = ua20.x(t2oVar.c);
        this.networkInterceptors = ua20.x(t2oVar.d);
        this.eventListenerFactory = t2oVar.e;
        this.retryOnConnectionFailure = t2oVar.f;
        this.authenticator = t2oVar.g;
        this.followRedirects = t2oVar.h;
        this.followSslRedirects = t2oVar.i;
        this.cookieJar = t2oVar.j;
        this.cache = t2oVar.k;
        this.dns = t2oVar.l;
        Proxy proxy = t2oVar.m;
        this.proxy = proxy;
        if (proxy != null) {
            proxySelector = den.a;
        } else {
            proxySelector = t2oVar.n;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = den.a;
            }
        }
        this.proxySelector = proxySelector;
        this.proxyAuthenticator = t2oVar.o;
        this.socketFactory = t2oVar.p;
        List<s26> list = t2oVar.s;
        this.connectionSpecs = list;
        this.protocols = t2oVar.t;
        this.hostnameVerifier = t2oVar.u;
        this.callTimeoutMillis = t2oVar.x;
        this.connectTimeoutMillis = t2oVar.y;
        this.readTimeoutMillis = t2oVar.z;
        this.writeTimeoutMillis = t2oVar.A;
        this.pingIntervalMillis = t2oVar.B;
        this.minWebSocketMessageToCompress = t2oVar.C;
        uyt uytVar = t2oVar.D;
        this.routeDatabase = uytVar == null ? new uyt() : uytVar;
        List<s26> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = yc4.c;
        } else {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((s26) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = t2oVar.q;
                    if (sSLSocketFactory != null) {
                        this.sslSocketFactoryOrNull = sSLSocketFactory;
                        wc4 wc4Var = t2oVar.w;
                        wc4Var.getClass();
                        this.certificateChainCleaner = wc4Var;
                        X509TrustManager x509TrustManager = t2oVar.r;
                        x509TrustManager.getClass();
                        this.x509TrustManager = x509TrustManager;
                        yc4 yc4Var = t2oVar.v;
                        yc4Var.getClass();
                        this.certificatePinner = Intrinsics.f(yc4Var.b, wc4Var) ? yc4Var : new yc4(yc4Var.a, wc4Var);
                    } else {
                        yeq yeqVar = yeq.a;
                        X509TrustManager x509TrustManagerN = yeq.a.n();
                        this.x509TrustManager = x509TrustManagerN;
                        this.sslSocketFactoryOrNull = yeq.a.m(x509TrustManagerN);
                        wc4 wc4VarB = yeq.a.b(x509TrustManagerN);
                        this.certificateChainCleaner = wc4VarB;
                        yc4 yc4Var2 = t2oVar.v;
                        yc4Var2.getClass();
                        this.certificatePinner = Intrinsics.f(yc4Var2.b, wc4VarB) ? yc4Var2 : new yc4(yc4Var2.a, wc4VarB);
                    }
                }
            }
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = yc4.c;
        }
        verifyClientState();
    }

    private final void verifyClientState() {
        List<nvg> list = this.interceptors;
        list.getClass();
        if (list.contains(null)) {
            bwm.m(this.interceptors, "Null interceptor: ");
            return;
        }
        List<nvg> list2 = this.networkInterceptors;
        list2.getClass();
        if (list2.contains(null)) {
            bwm.m(this.networkInterceptors, "Null network interceptor: ");
            return;
        }
        List<s26> list3 = this.connectionSpecs;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((s26) it.next()).a) {
                    if (this.sslSocketFactoryOrNull == null) {
                        k530.f("sslSocketFactory == null");
                        return;
                    } else if (this.certificateChainCleaner == null) {
                        k530.f("certificateChainCleaner == null");
                        return;
                    } else {
                        if (this.x509TrustManager != null) {
                            return;
                        }
                        k530.f("x509TrustManager == null");
                        return;
                    }
                }
            }
        }
        if (this.sslSocketFactoryOrNull != null) {
            k530.f("Check failed.");
            return;
        }
        if (this.certificateChainCleaner != null) {
            k530.f("Check failed.");
        } else if (this.x509TrustManager != null) {
            k530.f("Check failed.");
        } else {
            if (Intrinsics.f(this.certificatePinner, yc4.c)) {
                return;
            }
            k530.f("Check failed.");
        }
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_authenticator, reason: not valid java name and from getter */
    public final fn2 getAuthenticator() {
        return this.authenticator;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_cache, reason: not valid java name and from getter */
    public final ys3 getCache() {
        return this.cache;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_callTimeoutMillis, reason: not valid java name and from getter */
    public final int getCallTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_certificatePinner, reason: not valid java name and from getter */
    public final yc4 getCertificatePinner() {
        return this.certificatePinner;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_connectTimeoutMillis, reason: not valid java name and from getter */
    public final int getConnectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_connectionPool, reason: not valid java name and from getter */
    public final h26 getConnectionPool() {
        return this.connectionPool;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_connectionSpecs, reason: not valid java name */
    public final List<s26> m594deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_cookieJar, reason: not valid java name and from getter */
    public final vl6 getCookieJar() {
        return this.cookieJar;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_dispatcher, reason: not valid java name and from getter */
    public final mi9 getDispatcher() {
        return this.dispatcher;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_dns, reason: not valid java name and from getter */
    public final mk9 getDns() {
        return this.dns;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_eventListenerFactory, reason: not valid java name and from getter */
    public final oxa getEventListenerFactory() {
        return this.eventListenerFactory;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_followRedirects, reason: not valid java name and from getter */
    public final boolean getFollowRedirects() {
        return this.followRedirects;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_followSslRedirects, reason: not valid java name and from getter */
    public final boolean getFollowSslRedirects() {
        return this.followSslRedirects;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_hostnameVerifier, reason: not valid java name and from getter */
    public final HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_interceptors, reason: not valid java name */
    public final List<nvg> m602deprecated_interceptors() {
        return this.interceptors;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_networkInterceptors, reason: not valid java name */
    public final List<nvg> m603deprecated_networkInterceptors() {
        return this.networkInterceptors;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_pingIntervalMillis, reason: not valid java name and from getter */
    public final int getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_protocols, reason: not valid java name */
    public final List<aor> m605deprecated_protocols() {
        return this.protocols;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name and from getter */
    public final Proxy getProxy() {
        return this.proxy;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_proxyAuthenticator, reason: not valid java name and from getter */
    public final fn2 getProxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_proxySelector, reason: not valid java name and from getter */
    public final ProxySelector getProxySelector() {
        return this.proxySelector;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_readTimeoutMillis, reason: not valid java name and from getter */
    public final int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_retryOnConnectionFailure, reason: not valid java name and from getter */
    public final boolean getRetryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_socketFactory, reason: not valid java name and from getter */
    public final SocketFactory getSocketFactory() {
        return this.socketFactory;
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_sslSocketFactory, reason: not valid java name */
    public final SSLSocketFactory m612deprecated_sslSocketFactory() {
        return sslSocketFactory();
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_writeTimeoutMillis, reason: not valid java name and from getter */
    public final int getWriteTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    public final fn2 authenticator() {
        return this.authenticator;
    }

    public final ys3 cache() {
        return this.cache;
    }

    public final int callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    /* JADX INFO: renamed from: certificateChainCleaner, reason: from getter */
    public final wc4 getCertificateChainCleaner() {
        return this.certificateChainCleaner;
    }

    public final yc4 certificatePinner() {
        return this.certificatePinner;
    }

    public Object clone() {
        return super.clone();
    }

    public final int connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    public final h26 connectionPool() {
        return this.connectionPool;
    }

    public final List<s26> connectionSpecs() {
        return this.connectionSpecs;
    }

    public final vl6 cookieJar() {
        return this.cookieJar;
    }

    public final mi9 dispatcher() {
        return this.dispatcher;
    }

    public final mk9 dns() {
        return this.dns;
    }

    public final oxa eventListenerFactory() {
        return this.eventListenerFactory;
    }

    public final boolean followRedirects() {
        return this.followRedirects;
    }

    public final boolean followSslRedirects() {
        return this.followSslRedirects;
    }

    public final uyt getRouteDatabase() {
        return this.routeDatabase;
    }

    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
    }

    public final List<nvg> interceptors() {
        return this.interceptors;
    }

    /* JADX INFO: renamed from: minWebSocketMessageToCompress, reason: from getter */
    public final long getMinWebSocketMessageToCompress() {
        return this.minWebSocketMessageToCompress;
    }

    public final List<nvg> networkInterceptors() {
        return this.networkInterceptors;
    }

    public t2o newBuilder() {
        t2o t2oVar = new t2o();
        t2oVar.a = dispatcher();
        t2oVar.b = connectionPool();
        oz4.w(t2oVar.c, interceptors());
        oz4.w(t2oVar.d, networkInterceptors());
        t2oVar.e = eventListenerFactory();
        t2oVar.f = retryOnConnectionFailure();
        t2oVar.g = authenticator();
        t2oVar.h = followRedirects();
        t2oVar.i = followSslRedirects();
        t2oVar.j = cookieJar();
        t2oVar.k = cache();
        t2oVar.l = dns();
        t2oVar.m = proxy();
        t2oVar.n = proxySelector();
        t2oVar.o = proxyAuthenticator();
        t2oVar.p = socketFactory();
        t2oVar.q = this.sslSocketFactoryOrNull;
        t2oVar.r = getX509TrustManager();
        t2oVar.s = connectionSpecs();
        t2oVar.t = protocols();
        t2oVar.u = hostnameVerifier();
        t2oVar.v = certificatePinner();
        t2oVar.w = getCertificateChainCleaner();
        t2oVar.x = callTimeoutMillis();
        t2oVar.y = connectTimeoutMillis();
        t2oVar.z = readTimeoutMillis();
        t2oVar.A = writeTimeoutMillis();
        t2oVar.B = pingIntervalMillis();
        t2oVar.C = getMinWebSocketMessageToCompress();
        t2oVar.D = getRouteDatabase();
        return t2oVar;
    }

    public xv3 newCall(n6t request) {
        request.getClass();
        return new n1s(this, request, false);
    }

    @Override // defpackage.z030
    public a130 newWebSocket(n6t request, c130 listener) {
        request.getClass();
        listener.getClass();
        l2s l2sVar = new l2s(mey.h, request, listener, new Random(), this.pingIntervalMillis, this.minWebSocketMessageToCompress);
        l2sVar.c(this);
        return l2sVar;
    }

    public final int pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    public final List<aor> protocols() {
        return this.protocols;
    }

    public final Proxy proxy() {
        return this.proxy;
    }

    public final fn2 proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    public final ProxySelector proxySelector() {
        return this.proxySelector;
    }

    public final int readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    public final boolean retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactoryOrNull;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        k530.f("CLEARTEXT-only client");
        return null;
    }

    public final int writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    /* JADX INFO: renamed from: x509TrustManager, reason: from getter */
    public final X509TrustManager getX509TrustManager() {
        return this.x509TrustManager;
    }

    public OkHttpClient() {
        this(new t2o());
    }
}

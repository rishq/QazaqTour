package defpackage;

import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cu8 extends URLStreamHandler {
    public static final /* synthetic */ dgh[] f = {new lkr(cu8.class, "openProxyConnectionMethod", "getOpenProxyConnectionMethod()Ljava/lang/reflect/Method;", 0), new lkr(cu8.class, "openConnectionMethod", "getOpenConnectionMethod()Ljava/lang/reflect/Method;", 0)};
    public final URLStreamHandler a;
    public final cr4 b;
    public final u5g c;
    public final y88 d;
    public final y88 e;

    public cu8(URLStreamHandler uRLStreamHandler, cr4 cr4Var, u5g u5gVar) {
        this.a = uRLStreamHandler;
        this.b = cr4Var;
        this.c = u5gVar;
        this.d = new y88(uRLStreamHandler.getClass(), new Class[]{URL.class, Proxy.class});
        this.e = new y88(uRLStreamHandler.getClass(), new Class[]{URL.class});
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL url, Proxy proxy) {
        URLConnection uRLConnection = (URLConnection) this.d.b(f[0]).invoke(this.a, url, proxy);
        return uRLConnection instanceof HttpsURLConnection ? new utg((HttpsURLConnection) uRLConnection, this.b, this.c) : uRLConnection;
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL url) {
        URLConnection uRLConnection = (URLConnection) this.e.b(f[1]).invoke(this.a, url);
        return uRLConnection instanceof HttpsURLConnection ? new utg((HttpsURLConnection) uRLConnection, this.b, this.c) : uRLConnection;
    }
}

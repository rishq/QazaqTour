package defpackage;

import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wtg extends URLStreamHandler {
    public static final /* synthetic */ dgh[] f = {new lkr(wtg.class, "openProxyConnectionMethod", "getOpenProxyConnectionMethod()Ljava/lang/reflect/Method;", 0), new lkr(wtg.class, "openConnectionMethod", "getOpenConnectionMethod()Ljava/lang/reflect/Method;", 0)};
    public final URLStreamHandler a;
    public final cr4 b;
    public final u5g c;
    public final y88 d;
    public final y88 e;

    public wtg(URLStreamHandler uRLStreamHandler, cr4 cr4Var, u5g u5gVar) {
        this.a = uRLStreamHandler;
        this.b = cr4Var;
        this.c = u5gVar;
        this.d = new y88(uRLStreamHandler.getClass(), new Class[]{URL.class, Proxy.class});
        this.e = new y88(uRLStreamHandler.getClass(), new Class[]{URL.class});
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL url, Proxy proxy) throws vtg {
        try {
            Object objInvoke = this.d.b(f[0]).invoke(this.a, url, proxy);
            objInvoke.getClass();
            return new utg((HttpsURLConnection) objInvoke, this.b, this.c);
        } catch (Throwable th) {
            throw new vtg(th);
        }
    }

    @Override // java.net.URLStreamHandler
    public final URLConnection openConnection(URL url) throws vtg {
        try {
            Object objInvoke = this.e.b(f[1]).invoke(this.a, url);
            objInvoke.getClass();
            return new utg((HttpsURLConnection) objInvoke, this.b, this.c);
        } catch (Throwable th) {
            throw new vtg(th);
        }
    }
}

package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.Closeable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p1s implements Closeable {
    public final /* synthetic */ byte b = 1;
    public Object c;
    public Object d;
    public Object e;

    public p1s(ym3 ym3Var, xm3 xm3Var, oza ozaVar) {
        this.e = ozaVar;
        this.c = ym3Var;
        this.d = xm3Var;
    }

    public HttpURLConnection a(y660 y660Var) throws IOException {
        this.c = new ypu((byte) 29);
        this.d = y660Var;
        ((Integer) ((c060) this.c).mo550b()).getClass();
        y660 y660Var2 = (y660) this.d;
        y660Var2.getClass();
        Set set = js40.g;
        kdw kdwVar = g470.A.o;
        int iIntValue = ((Integer) qb40.d.c.a(xa40.D)).intValue();
        URL url = new URL(y660Var2.c);
        int i = 0;
        while (true) {
            i++;
            if (i > 20) {
                k530.n("Too many redirects (20)");
                return null;
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
            uRLConnectionOpenConnection.setReadTimeout(iIntValue);
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                k530.n("Invalid protocol.");
                return null;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            mt60 mt60Var = new mt60();
            mt60Var.a(httpURLConnection, null);
            httpURLConnection.setInstanceFollowRedirects(false);
            int responseCode = httpURLConnection.getResponseCode();
            mt60Var.b(httpURLConnection, responseCode);
            if (responseCode / 100 != 3) {
                this.e = httpURLConnection;
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField(HttpHeaders.Names.LOCATION);
            if (headerField == null) {
                k530.n("Missing Location header in redirect");
                return null;
            }
            URL url2 = new URL(url, headerField);
            String protocol = url2.getProtocol();
            if (protocol == null) {
                k530.n("Protocol is null");
                return null;
            }
            if (!protocol.equals("http") && !protocol.equals("https")) {
                k530.n("Unsupported scheme: ".concat(protocol));
                return null;
            }
            zvz.R("Redirecting to ".concat(headerField));
            httpURLConnection.disconnect();
            url = url2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.b) {
            case 0:
                ((oza) this.e).a(-1L, true, true, null);
                break;
            default:
                HttpURLConnection httpURLConnection = (HttpURLConnection) this.e;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                break;
        }
    }

    public /* synthetic */ p1s() {
    }
}

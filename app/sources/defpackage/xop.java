package defpackage;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.typesafe.config.ConfigException;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class xop extends yop {
    public final URL e;
    public String f = null;

    public xop(URL url) {
        this.e = url;
    }

    @Override // defpackage.yop
    public final et5 a() {
        String str = this.f;
        if (str != null) {
            if (str.equals(HttpHeaders.Values.APPLICATION_JSON)) {
                return et5.JSON;
            }
            if (this.f.equals("text/x-java-properties")) {
                return et5.PROPERTIES;
            }
            if (this.f.equals("application/hocon")) {
                return et5.CONF;
            }
            if (qr5.f()) {
                yop.q("'" + this.f + "' isn't a known content type");
            }
        }
        return null;
    }

    @Override // defpackage.yop
    public ecw b() {
        String externalForm = this.e.toExternalForm();
        return new ecw(externalForm, -1, -1, sbo.URL, externalForm, null, null);
    }

    @Override // defpackage.yop
    public final et5 d() {
        return rr5.e(this.e.getPath());
    }

    @Override // defpackage.yop
    public final Reader m() {
        throw new ConfigException.BugOrBroken("reader() without options should not be called on ParseableURL", null);
    }

    @Override // defpackage.yop
    public final Reader n(lp3 lp3Var) throws FileNotFoundException {
        URL url = this.e;
        try {
            if (qr5.f()) {
                yop.q("Loading config from a URL: " + url.toExternalForm());
            }
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
            et5 et5Var = (et5) lp3Var.c;
            String str = null;
            if (et5Var != null) {
                int i = rop.a[et5Var.ordinal()];
                if (i == 1) {
                    str = HttpHeaders.Values.APPLICATION_JSON;
                } else if (i == 2) {
                    str = "application/hocon";
                } else if (i == 3) {
                    str = "text/x-java-properties";
                }
            }
            if (str != null) {
                uRLConnection.setRequestProperty("Accept", str);
            }
            uRLConnection.connect();
            String contentType = uRLConnection.getContentType();
            this.f = contentType;
            if (contentType != null) {
                if (qr5.f()) {
                    yop.q("URL sets Content-Type: '" + this.f + "'");
                }
                String strTrim = this.f.trim();
                this.f = strTrim;
                int iIndexOf = strTrim.indexOf(59);
                if (iIndexOf >= 0) {
                    this.f = this.f.substring(0, iIndexOf);
                }
            }
            return yop.o(uRLConnection.getInputStream());
        } catch (FileNotFoundException e) {
            throw e;
        } catch (IOException e2) {
            throw new ConfigException.BugOrBroken("Cannot load config from URL: " + url.toExternalForm(), e2);
        }
    }

    @Override // defpackage.yop
    public os5 p(String str) {
        URL url;
        URL url2 = this.e;
        if (new File(str).isAbsolute()) {
            url = null;
        } else {
            try {
                url = url2.toURI().resolve(new URI(str)).toURL();
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                url = null;
            }
        }
        if (url == null) {
            return null;
        }
        return yop.f(url, this.b.u(null));
    }

    @Override // defpackage.yop
    public final String toString() {
        return getClass().getSimpleName() + "(" + this.e.toExternalForm() + ")";
    }
}

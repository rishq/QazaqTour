package defpackage;

import android.util.Log;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class yeq {
    public static volatile yeq a;
    public static final Logger b;

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
    static {
        yeq yeqVarC;
        if (ug5.o()) {
            for (Map.Entry entry : z61.b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (z61.a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(a71.a);
                }
            }
            yeqVarC = g21.d ? new g21() : null;
            if (yeqVarC == null) {
                boolean z = b81.e;
                yeqVarC = keh.w();
                yeqVarC.getClass();
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            boolean z2 = t66.d;
            yeqVarC = r66.b();
            if (yeqVarC == null) {
                if ("BC".equals(Security.getProviders()[0].getName())) {
                    boolean z3 = ti3.d;
                    yeqVarC = si3.w();
                    if (yeqVarC == null) {
                        if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                            boolean z4 = v8o.d;
                            yeqVarC = u8o.w();
                            if (yeqVarC == null) {
                                boolean z5 = l7h.c;
                                yeqVarC = d0f.C();
                                if (yeqVarC == null && (yeqVarC = c0f.m()) == null) {
                                    yeqVarC = new yeq();
                                }
                            }
                        } else {
                            boolean z6 = l7h.c;
                            yeqVarC = d0f.C();
                            if (yeqVarC == null) {
                                yeqVarC = new yeq();
                            }
                        }
                    }
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    boolean z7 = v8o.d;
                    yeqVarC = u8o.w();
                    if (yeqVarC == null) {
                        boolean z8 = l7h.c;
                        yeqVarC = d0f.C();
                        if (yeqVarC == null) {
                            yeqVarC = new yeq();
                        }
                    }
                } else {
                    boolean z9 = l7h.c;
                    yeqVarC = d0f.C();
                    if (yeqVarC == null) {
                        yeqVarC = new yeq();
                    }
                }
            }
        } else if ("BC".equals(Security.getProviders()[0].getName())) {
            boolean z10 = ti3.d;
            yeqVarC = si3.w();
            if (yeqVarC == null) {
                if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    boolean z11 = v8o.d;
                    yeqVarC = u8o.w();
                    if (yeqVarC == null) {
                        boolean z12 = l7h.c;
                        yeqVarC = d0f.C();
                        if (yeqVarC == null) {
                            yeqVarC = new yeq();
                        }
                    }
                } else {
                    boolean z13 = l7h.c;
                    yeqVarC = d0f.C();
                    if (yeqVarC == null) {
                        yeqVarC = new yeq();
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            boolean z14 = v8o.d;
            yeqVarC = u8o.w();
            if (yeqVarC == null) {
                boolean z15 = l7h.c;
                yeqVarC = d0f.C();
                if (yeqVarC == null) {
                    yeqVarC = new yeq();
                }
            }
        } else {
            boolean z16 = l7h.c;
            yeqVarC = d0f.C();
            if (yeqVarC == null) {
                yeqVarC = new yeq();
            }
        }
        a = yeqVarC;
        b = Logger.getLogger(OkHttpClient.class.getName());
    }

    public static void i(int i, String str, Throwable th) {
        b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public static /* synthetic */ void j(yeq yeqVar, String str, int i) {
        int i2 = (i & 2) != 0 ? 4 : 5;
        yeqVar.getClass();
        i(i2, str, null);
    }

    public wc4 b(X509TrustManager x509TrustManager) {
        return new u73(c(x509TrustManager));
    }

    public wz00 c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        acceptedIssuers.getClass();
        return new a93((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        socket.connect(inetSocketAddress, i);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String str) {
        str.getClass();
        return true;
    }

    public void k(Object obj, String str) {
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(5, str, (Throwable) obj);
    }

    public SSLContext l() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }

    public SSLSocketFactory m(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextL = l();
            sSLContextL.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextL.getSocketFactory();
            socketFactory.getClass();
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    public X509TrustManager n() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        trustManagers.getClass();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                trustManager.getClass();
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        string.getClass();
        bwm.m(string, "Unexpected default trust managers: ");
        return null;
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    public void a(SSLSocket sSLSocket) {
    }
}

package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class utg extends HttpsURLConnection {
    public final HttpsURLConnection a;
    public final AtomicBoolean b;
    public final AtomicInteger c;
    public final t5g d;

    public utg(HttpsURLConnection httpsURLConnection, cr4 cr4Var, u5g u5gVar) {
        u5g u5gVar2;
        Object fctVar;
        super(httpsURLConnection.getURL());
        this.a = httpsURLConnection;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicInteger(0);
        xef xefVar = u5gVar.n;
        String string = httpsURLConnection.getURL().toString();
        string.getClass();
        t5g t5gVar = null;
        if (((Boolean) xefVar.invoke(string)).booleanValue()) {
            try {
                ect ectVar = gct.c;
                u5gVar2 = u5gVar;
                try {
                    fctVar = new t5g(httpsURLConnection, new xef(1, u5gVar.m, u6a.class, "canLogNetworkRequest", "canLogNetworkRequest(Ljava/lang/String;)Z", 0, (byte) 7), new s7c(u5gVar, (byte) 27), cr4Var, u5gVar.l, new xef(1, u5gVar, u5g.class, "errorHandler", "errorHandler(Ljava/lang/Throwable;)V", 0, (byte) 8), u5gVar2.i.u);
                } catch (Throwable th) {
                    th = th;
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th2) {
                th = th2;
                u5gVar2 = u5gVar;
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                ((zxg) u5gVar2.e).c(qwg.d, new cl5("Unexpected error during HUC instrumentation", thB));
            }
            t5gVar = (t5g) (fctVar instanceof fct ? null : fctVar);
        }
        this.d = t5gVar;
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        this.a.addRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public final void connect() {
        t5g t5gVar = this.d;
        if (t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            this.a.connect();
        } catch (Throwable th) {
            if (t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        this.a.disconnect();
    }

    @Override // java.net.URLConnection
    public final boolean getAllowUserInteraction() {
        return this.a.getAllowUserInteraction();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final String getCipherSuite() {
        return this.a.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public final int getConnectTimeout() {
        return this.a.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public final Object getContent() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            Object content = httpsURLConnection.getContent();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            content.getClass();
            return content;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final String getContentEncoding() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            String contentEncoding = httpsURLConnection.getContentEncoding();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return contentEncoding;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final int getContentLength() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            int contentLength = httpsURLConnection.getContentLength();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return contentLength;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final long getContentLengthLong() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            long contentLengthLong = httpsURLConnection.getContentLengthLong();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return contentLengthLong;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final String getContentType() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            String contentType = httpsURLConnection.getContentType();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return contentType;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final long getDate() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            long date = httpsURLConnection.getDate();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return date;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final boolean getDefaultUseCaches() {
        return this.a.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public final boolean getDoInput() {
        return this.a.getDoInput();
    }

    @Override // java.net.URLConnection
    public final boolean getDoOutput() {
        return this.a.getDoOutput();
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            InputStream errorStream = httpsURLConnection.getErrorStream();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return errorStream;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final long getExpiration() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            long expiration = httpsURLConnection.getExpiration();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return expiration;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            String headerField = httpsURLConnection.getHeaderField(i);
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return headerField;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final long getHeaderFieldDate(String str, long j) {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            long headerFieldDate = httpsURLConnection.getHeaderFieldDate(str, j);
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return headerFieldDate;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final int getHeaderFieldInt(String str, int i) {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            int headerFieldInt = httpsURLConnection.getHeaderFieldInt(str, i);
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return headerFieldInt;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            String headerFieldKey = httpsURLConnection.getHeaderFieldKey(i);
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return headerFieldKey;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final long getHeaderFieldLong(String str, long j) {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            long headerFieldLong = httpsURLConnection.getHeaderFieldLong(str, j);
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return headerFieldLong;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final Map getHeaderFields() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            headerFields.getClass();
            return headerFields;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final HostnameVerifier getHostnameVerifier() {
        return this.a.getHostnameVerifier();
    }

    @Override // java.net.URLConnection
    public final long getIfModifiedSince() {
        return this.a.getIfModifiedSince();
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            InputStream inputStream = httpsURLConnection.getInputStream();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            inputStream.getClass();
            return inputStream;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.a.getInstanceFollowRedirects();
    }

    @Override // java.net.URLConnection
    public final long getLastModified() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            long lastModified = httpsURLConnection.getLastModified();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return lastModified;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getLocalCertificates() {
        return this.a.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getLocalPrincipal() {
        return this.a.getLocalPrincipal();
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() {
        t5g t5gVar = this.d;
        if (t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            OutputStream outputStream = this.a.getOutputStream();
            outputStream.getClass();
            return outputStream;
        } catch (Throwable th) {
            if (t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getPeerPrincipal() {
        return this.a.getPeerPrincipal();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() {
        return this.a.getPermission();
    }

    @Override // java.net.URLConnection
    public final int getReadTimeout() {
        return this.a.getReadTimeout();
    }

    @Override // java.net.HttpURLConnection
    public final String getRequestMethod() {
        String requestMethod = this.a.getRequestMethod();
        requestMethod.getClass();
        return requestMethod;
    }

    @Override // java.net.URLConnection
    public final Map getRequestProperties() {
        Map<String, List<String>> requestProperties = this.a.getRequestProperties();
        requestProperties.getClass();
        return requestProperties;
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.a.getRequestProperty(str);
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            int responseCode = httpsURLConnection.getResponseCode();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return responseCode;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            String responseMessage = httpsURLConnection.getResponseMessage();
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return responseMessage;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final SSLSocketFactory getSSLSocketFactory() {
        return this.a.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getServerCertificates() {
        return this.a.getServerCertificates();
    }

    @Override // java.net.URLConnection
    public final boolean getUseCaches() {
        return this.a.getUseCaches();
    }

    @Override // java.net.URLConnection
    public final void setAllowUserInteraction(boolean z) {
        this.a.setAllowUserInteraction(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setChunkedStreamingMode(int i) {
        this.a.setChunkedStreamingMode(i);
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i) {
        this.a.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public final void setDefaultUseCaches(boolean z) {
        this.a.setDefaultUseCaches(z);
    }

    @Override // java.net.URLConnection
    public final void setDoInput(boolean z) {
        this.a.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public final void setDoOutput(boolean z) {
        this.a.setDoOutput(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(long j) {
        this.a.setFixedLengthStreamingMode(j);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.a.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public final void setIfModifiedSince(long j) {
        this.a.setIfModifiedSince(j);
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z) {
        this.a.setInstanceFollowRedirects(z);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i) {
        this.a.setReadTimeout(i);
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException {
        this.a.setRequestMethod(str);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        this.a.setRequestProperty(str, str2);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.a.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public final void setUseCaches(boolean z) {
        this.a.setUseCaches(z);
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.a.usingProxy();
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i) {
        this.a.setFixedLengthStreamingMode(i);
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            String headerField = httpsURLConnection.getHeaderField(str);
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            return headerField;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }

    @Override // java.net.URLConnection
    public final Object getContent(Class[] clsArr) {
        HttpsURLConnection httpsURLConnection = this.a;
        AtomicInteger atomicInteger = this.c;
        boolean zCompareAndSet = this.b.compareAndSet(false, true);
        t5g t5gVar = this.d;
        if (zCompareAndSet && t5gVar != null) {
            t5gVar.c();
            ect ectVar = gct.c;
        }
        try {
            Object content = httpsURLConnection.getContent(clsArr);
            if (atomicInteger.get() == 0) {
                atomicInteger.compareAndSet(0, httpsURLConnection.getResponseCode());
            }
            if (zCompareAndSet && t5gVar != null) {
                t5gVar.a(atomicInteger.get());
            }
            content.getClass();
            return content;
        } catch (Throwable th) {
            if (zCompareAndSet && t5gVar != null) {
                phd.h(t5gVar, th);
            }
            throw th;
        }
    }
}

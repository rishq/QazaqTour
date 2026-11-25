package io.netty.handler.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public interface ResumableX509ExtendedTrustManager extends X509TrustManager {
    void resumeClientTrusted(X509Certificate[] x509CertificateArr, SSLEngine sSLEngine) throws CertificateException;

    void resumeServerTrusted(X509Certificate[] x509CertificateArr, SSLEngine sSLEngine) throws CertificateException;
}

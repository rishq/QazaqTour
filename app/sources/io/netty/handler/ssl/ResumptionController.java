package io.netty.handler.ssl;

import defpackage.bwm;
import defpackage.k530;
import io.netty.util.internal.PlatformDependent;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedTrustManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
final class ResumptionController {
    private final Set<SSLEngine> confirmedValidations = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private final AtomicReference<ResumableX509ExtendedTrustManager> resumableTm = new AtomicReference<>();

    private static X509Certificate[] chainOf(Certificate[] certificateArr) {
        if (certificateArr instanceof X509Certificate[]) {
            return (X509Certificate[]) certificateArr;
        }
        X509Certificate[] x509CertificateArr = new X509Certificate[certificateArr.length];
        for (int i = 0; i < certificateArr.length; i++) {
            Certificate certificate = certificateArr[i];
            if (!(certificate instanceof X509Certificate) && certificate != null) {
                k530.i(certificate.getClass(), "Only X509Certificates are supported, found: ");
                return null;
            }
            x509CertificateArr[i] = (X509Certificate) certificate;
        }
        return x509CertificateArr;
    }

    private static SSLEngine unwrapEngine(SSLEngine sSLEngine) {
        return sSLEngine instanceof JdkSslEngine ? ((JdkSslEngine) sSLEngine).getWrappedEngine() : sSLEngine;
    }

    public void remove(SSLEngine sSLEngine) {
        if (this.resumableTm.get() != null) {
            this.confirmedValidations.remove(unwrapEngine(sSLEngine));
        }
    }

    public boolean validateResumeIfNeeded(SSLEngine sSLEngine) throws CertificateException, SSLPeerUnverifiedException {
        ResumableX509ExtendedTrustManager resumableX509ExtendedTrustManager;
        SSLSession session = sSLEngine.getSession();
        if (session.isValid() && ((sSLEngine.getUseClientMode() || sSLEngine.getNeedClientAuth() || sSLEngine.getWantClientAuth()) && (resumableX509ExtendedTrustManager = this.resumableTm.get()) != null)) {
            SSLEngine sSLEngineUnwrapEngine = unwrapEngine(sSLEngine);
            if (!this.confirmedValidations.remove(sSLEngineUnwrapEngine)) {
                try {
                    Certificate[] peerCertificates = session.getPeerCertificates();
                    if (sSLEngineUnwrapEngine.getUseClientMode()) {
                        resumableX509ExtendedTrustManager.resumeServerTrusted(chainOf(peerCertificates), sSLEngineUnwrapEngine);
                        return true;
                    }
                    resumableX509ExtendedTrustManager.resumeClientTrusted(chainOf(peerCertificates), sSLEngineUnwrapEngine);
                    return true;
                } catch (SSLPeerUnverifiedException e) {
                    if (sSLEngineUnwrapEngine.getUseClientMode() || sSLEngineUnwrapEngine.getNeedClientAuth()) {
                        throw e;
                    }
                    return false;
                }
            }
        }
        return false;
    }

    public TrustManager wrapIfNeeded(TrustManager trustManager) {
        if (!(trustManager instanceof ResumableX509ExtendedTrustManager)) {
            return trustManager;
        }
        if (PlatformDependent.javaVersion() < 7 || !(trustManager instanceof X509ExtendedTrustManager)) {
            bwm.w(trustManager.getClass(), "ResumableX509ExtendedTrustManager implementation must be a subclass of X509ExtendedTrustManager, found: ");
            return null;
        }
        AtomicReference<ResumableX509ExtendedTrustManager> atomicReference = this.resumableTm;
        ResumableX509ExtendedTrustManager resumableX509ExtendedTrustManager = (ResumableX509ExtendedTrustManager) trustManager;
        while (!atomicReference.compareAndSet(null, resumableX509ExtendedTrustManager)) {
            if (atomicReference.get() != null) {
                k530.f("Only one ResumableX509ExtendedTrustManager can be configured for resumed sessions");
                return null;
            }
        }
        return new X509ExtendedWrapTrustManager((X509ExtendedTrustManager) trustManager, this.confirmedValidations);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class X509ExtendedWrapTrustManager extends X509ExtendedTrustManager {
        private final Set<SSLEngine> confirmedValidations;
        private final X509ExtendedTrustManager trustManager;

        public X509ExtendedWrapTrustManager(X509ExtendedTrustManager x509ExtendedTrustManager, Set<SSLEngine> set) {
            this.trustManager = x509ExtendedTrustManager;
            this.confirmedValidations = set;
        }

        private static void unsupported() throws CertificateException {
            throw new CertificateException(new UnsupportedOperationException("Resumable trust managers require the SSLEngine parameter"));
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
            this.trustManager.checkClientTrusted(x509CertificateArr, str, sSLEngine);
            this.confirmedValidations.add(sSLEngine);
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
            this.trustManager.checkServerTrusted(x509CertificateArr, str, sSLEngine);
            this.confirmedValidations.add(sSLEngine);
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.trustManager.getAcceptedIssuers();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            unsupported();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            unsupported();
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
            unsupported();
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
            unsupported();
        }
    }
}

package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pxa {
    public static final mxa Companion = new mxa();
    public static final pxa NONE = new kxa();

    public void cacheConditionalHit(xv3 xv3Var, kbt kbtVar) {
        xv3Var.getClass();
        kbtVar.getClass();
    }

    public void cacheHit(xv3 xv3Var, kbt kbtVar) {
        xv3Var.getClass();
        kbtVar.getClass();
    }

    public void cacheMiss(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void callEnd(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void callFailed(xv3 xv3Var, IOException iOException) {
        xv3Var.getClass();
        iOException.getClass();
    }

    public void callStart(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void canceled(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void connectEnd(xv3 xv3Var, InetSocketAddress inetSocketAddress, Proxy proxy, aor aorVar) {
        xv3Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
    }

    public void connectFailed(xv3 xv3Var, InetSocketAddress inetSocketAddress, Proxy proxy, aor aorVar, IOException iOException) {
        xv3Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        iOException.getClass();
    }

    public void connectStart(xv3 xv3Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        xv3Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
    }

    public void connectionAcquired(xv3 xv3Var, vz5 vz5Var) {
        xv3Var.getClass();
        vz5Var.getClass();
    }

    public void connectionReleased(xv3 xv3Var, vz5 vz5Var) {
        xv3Var.getClass();
        vz5Var.getClass();
    }

    public void dnsEnd(xv3 xv3Var, String str, List<InetAddress> list) {
        xv3Var.getClass();
        str.getClass();
        list.getClass();
    }

    public void dnsStart(xv3 xv3Var, String str) {
        xv3Var.getClass();
        str.getClass();
    }

    public void proxySelectEnd(xv3 xv3Var, n5g n5gVar, List<Proxy> list) {
        xv3Var.getClass();
        n5gVar.getClass();
        list.getClass();
    }

    public void proxySelectStart(xv3 xv3Var, n5g n5gVar) {
        xv3Var.getClass();
        n5gVar.getClass();
    }

    public void requestBodyEnd(xv3 xv3Var, long j) {
        xv3Var.getClass();
    }

    public void requestBodyStart(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void requestFailed(xv3 xv3Var, IOException iOException) {
        xv3Var.getClass();
        iOException.getClass();
    }

    public void requestHeadersEnd(xv3 xv3Var, n6t n6tVar) {
        xv3Var.getClass();
        n6tVar.getClass();
    }

    public void requestHeadersStart(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void responseBodyEnd(xv3 xv3Var, long j) {
        xv3Var.getClass();
    }

    public void responseBodyStart(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void responseFailed(xv3 xv3Var, IOException iOException) {
        xv3Var.getClass();
        iOException.getClass();
    }

    public void responseHeadersEnd(xv3 xv3Var, kbt kbtVar) {
        xv3Var.getClass();
        kbtVar.getClass();
    }

    public void responseHeadersStart(xv3 xv3Var) {
        xv3Var.getClass();
    }

    public void satisfactionFailure(xv3 xv3Var, kbt kbtVar) {
        xv3Var.getClass();
        kbtVar.getClass();
    }

    public void secureConnectEnd(xv3 xv3Var, iif iifVar) {
        xv3Var.getClass();
    }

    public void secureConnectStart(xv3 xv3Var) {
        xv3Var.getClass();
    }
}

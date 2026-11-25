package io.netty.handler.ssl;

import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public interface OpenSslSession extends SSLSession {
    OpenSslSessionContext getSessionContext();

    boolean hasPeerCertificates();
}

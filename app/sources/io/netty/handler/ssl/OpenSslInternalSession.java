package io.netty.handler.ssl;

import java.security.cert.Certificate;
import java.util.Map;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
interface OpenSslInternalSession extends OpenSslSession {
    void handshakeFinished(byte[] bArr, String str, String str2, byte[] bArr2, byte[][] bArr3, long j, long j2) throws SSLException;

    Map<String, Object> keyValueStorage();

    void prepareHandshake();

    OpenSslSessionId sessionId();

    void setLastAccessedTime(long j);

    void setLocalCertificate(Certificate[] certificateArr);

    void setSessionDetails(long j, long j2, OpenSslSessionId openSslSessionId, Map<String, Object> map);

    void tryExpandApplicationBufferSize(int i);
}

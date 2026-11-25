package defpackage;

import io.netty.handler.ssl.SslProtocols;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum zvy {
    TLS_1_3(SslProtocols.TLS_v1_3),
    TLS_1_2(SslProtocols.TLS_v1_2),
    TLS_1_1(SslProtocols.TLS_v1_1),
    TLS_1_0(SslProtocols.TLS_v1),
    SSL_3_0(SslProtocols.SSL_v3);

    public static final yvy Companion = new yvy();
    public final String b;

    zvy(String str) {
        this.b = str;
    }

    public static final zvy forJavaName(String str) {
        Companion.getClass();
        return yvy.a(str);
    }

    @v39
    /* JADX INFO: renamed from: -deprecated_javaName, reason: not valid java name */
    public final String m678deprecated_javaName() {
        return this.b;
    }

    public final String javaName() {
        return this.b;
    }
}

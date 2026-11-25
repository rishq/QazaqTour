package defpackage;

import io.netty.handler.ssl.SslProtocols;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yvy {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static zvy a(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals(SslProtocols.TLS_v1_1)) {
                            return zvy.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals(SslProtocols.TLS_v1_2)) {
                            return zvy.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals(SslProtocols.TLS_v1_3)) {
                            return zvy.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals(SslProtocols.TLS_v1)) {
                return zvy.TLS_1_0;
            }
        } else if (str.equals(SslProtocols.SSL_v3)) {
            return zvy.SSL_3_0;
        }
        k530.l("Unexpected TLS version: ".concat(str));
        return null;
    }
}

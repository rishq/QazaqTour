package defpackage;

import io.netty.handler.ssl.Ciphers;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zl4 {
    public static final hct b = new hct(28);
    public static final f6o c = new f6o(1);
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final zl4 e;
    public static final zl4 f;
    public static final zl4 g;
    public static final zl4 h;
    public static final zl4 i;
    public static final zl4 j;
    public static final zl4 k;
    public static final zl4 l;
    public static final zl4 m;
    public static final zl4 n;
    public static final zl4 o;
    public static final zl4 p;
    public static final zl4 q;
    public static final zl4 r;
    public static final zl4 s;
    public static final zl4 t;
    public final String a;

    static {
        hct.x("SSL_RSA_WITH_NULL_MD5");
        hct.x("SSL_RSA_WITH_NULL_SHA");
        hct.x("SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        hct.x("SSL_RSA_WITH_RC4_128_MD5");
        hct.x("SSL_RSA_WITH_RC4_128_SHA");
        hct.x("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        hct.x("SSL_RSA_WITH_DES_CBC_SHA");
        e = hct.x("SSL_RSA_WITH_3DES_EDE_CBC_SHA");
        hct.x("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        hct.x("SSL_DHE_DSS_WITH_DES_CBC_SHA");
        hct.x("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        hct.x("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        hct.x("SSL_DHE_RSA_WITH_DES_CBC_SHA");
        hct.x("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        hct.x("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        hct.x("SSL_DH_anon_WITH_RC4_128_MD5");
        hct.x("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        hct.x("SSL_DH_anon_WITH_DES_CBC_SHA");
        hct.x("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        hct.x("TLS_KRB5_WITH_DES_CBC_SHA");
        hct.x("TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        hct.x("TLS_KRB5_WITH_RC4_128_SHA");
        hct.x("TLS_KRB5_WITH_DES_CBC_MD5");
        hct.x("TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        hct.x("TLS_KRB5_WITH_RC4_128_MD5");
        hct.x("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        hct.x("TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        hct.x("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        hct.x("TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        f = hct.x(Ciphers.TLS_RSA_WITH_AES_128_CBC_SHA);
        hct.x(Ciphers.TLS_DHE_DSS_WITH_AES_128_CBC_SHA);
        hct.x(Ciphers.TLS_DHE_RSA_WITH_AES_128_CBC_SHA);
        hct.x(Ciphers.TLS_DH_anon_WITH_AES_128_CBC_SHA);
        g = hct.x(Ciphers.TLS_RSA_WITH_AES_256_CBC_SHA);
        hct.x(Ciphers.TLS_DHE_DSS_WITH_AES_256_CBC_SHA);
        hct.x(Ciphers.TLS_DHE_RSA_WITH_AES_256_CBC_SHA);
        hct.x(Ciphers.TLS_DH_anon_WITH_AES_256_CBC_SHA);
        hct.x("TLS_RSA_WITH_NULL_SHA256");
        hct.x(Ciphers.TLS_RSA_WITH_AES_128_CBC_SHA256);
        hct.x(Ciphers.TLS_RSA_WITH_AES_256_CBC_SHA256);
        hct.x(Ciphers.TLS_DHE_DSS_WITH_AES_128_CBC_SHA256);
        hct.x("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        hct.x("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        hct.x("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        hct.x(Ciphers.TLS_DHE_RSA_WITH_AES_128_CBC_SHA256);
        hct.x(Ciphers.TLS_DHE_DSS_WITH_AES_256_CBC_SHA256);
        hct.x(Ciphers.TLS_DHE_RSA_WITH_AES_256_CBC_SHA256);
        hct.x(Ciphers.TLS_DH_anon_WITH_AES_128_CBC_SHA256);
        hct.x(Ciphers.TLS_DH_anon_WITH_AES_256_CBC_SHA256);
        hct.x("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        hct.x("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        hct.x("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        hct.x("TLS_PSK_WITH_RC4_128_SHA");
        hct.x("TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        hct.x(Ciphers.TLS_PSK_WITH_AES_128_CBC_SHA);
        hct.x(Ciphers.TLS_PSK_WITH_AES_256_CBC_SHA);
        hct.x("TLS_RSA_WITH_SEED_CBC_SHA");
        h = hct.x(Ciphers.TLS_RSA_WITH_AES_128_GCM_SHA256);
        i = hct.x(Ciphers.TLS_RSA_WITH_AES_256_GCM_SHA384);
        hct.x(Ciphers.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256);
        hct.x(Ciphers.TLS_DHE_RSA_WITH_AES_256_GCM_SHA384);
        hct.x(Ciphers.TLS_DHE_DSS_WITH_AES_128_GCM_SHA256);
        hct.x(Ciphers.TLS_DHE_DSS_WITH_AES_256_GCM_SHA384);
        hct.x(Ciphers.TLS_DH_anon_WITH_AES_128_GCM_SHA256);
        hct.x(Ciphers.TLS_DH_anon_WITH_AES_256_GCM_SHA384);
        hct.x("TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        hct.x("TLS_FALLBACK_SCSV");
        hct.x("TLS_ECDH_ECDSA_WITH_NULL_SHA");
        hct.x("TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        hct.x("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        hct.x("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        hct.x("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        hct.x("TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        hct.x("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        hct.x("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        hct.x(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA);
        hct.x(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA);
        hct.x("TLS_ECDH_RSA_WITH_NULL_SHA");
        hct.x("TLS_ECDH_RSA_WITH_RC4_128_SHA");
        hct.x("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        hct.x("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        hct.x("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        hct.x("TLS_ECDHE_RSA_WITH_NULL_SHA");
        hct.x("TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        hct.x("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        j = hct.x(Ciphers.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA);
        k = hct.x(Ciphers.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA);
        hct.x("TLS_ECDH_anon_WITH_NULL_SHA");
        hct.x("TLS_ECDH_anon_WITH_RC4_128_SHA");
        hct.x("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        hct.x(Ciphers.TLS_ECDH_anon_WITH_AES_128_CBC_SHA);
        hct.x(Ciphers.TLS_ECDH_anon_WITH_AES_256_CBC_SHA);
        hct.x(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256);
        hct.x(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384);
        hct.x("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        hct.x("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        hct.x(Ciphers.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256);
        hct.x(Ciphers.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384);
        hct.x("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        hct.x("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        l = hct.x(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256);
        m = hct.x(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384);
        hct.x("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        hct.x("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        n = hct.x(Ciphers.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256);
        o = hct.x(Ciphers.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384);
        hct.x("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        hct.x("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        hct.x(Ciphers.TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA);
        hct.x(Ciphers.TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA);
        p = hct.x(Ciphers.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        q = hct.x(Ciphers.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256);
        hct.x(Ciphers.TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        hct.x(Ciphers.TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256);
        r = hct.x(Ciphers.TLS_AES_128_GCM_SHA256);
        s = hct.x(Ciphers.TLS_AES_256_GCM_SHA384);
        t = hct.x(Ciphers.TLS_CHACHA20_POLY1305_SHA256);
        hct.x("TLS_AES_128_CCM_SHA256");
        hct.x("TLS_AES_128_CCM_8_SHA256");
    }

    public zl4(String str) {
        this.a = str;
    }

    public final String toString() {
        return this.a;
    }
}

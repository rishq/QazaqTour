package io.netty.handler.ssl.util;

import defpackage.k530;
import defpackage.rbc;
import defpackage.rr4;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Date;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
final class BouncyCastleSelfSignedCertGenerator {
    private static final Provider PROVIDER;

    static {
        Class<?> cls;
        try {
            try {
                cls = Class.forName("org.bouncycastle.jce.provider.BouncyCastleProvider");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.bouncycastle.jcajce.provider.BouncyCastleFipsProvider");
            }
            try {
                PROVIDER = (Provider) cls.newInstance();
            } catch (Exception e) {
                rbc.i("Failed to instantiate BouncyCastle provider", e);
            }
        } catch (ClassNotFoundException unused2) {
            k530.m("Neither BouncyCastleProvider nor BouncyCastleFipsProvider found");
        }
    }

    private BouncyCastleSelfSignedCertGenerator() {
    }

    public static String[] generate(String str, KeyPair keyPair, SecureRandom secureRandom, Date date, Date date2, String str2) throws Exception {
        PrivateKey privateKey = keyPair.getPrivate();
        X500Name x500Name = new X500Name(rr4.l("CN=", str));
        X509Certificate certificate = new JcaX509CertificateConverter().setProvider(PROVIDER).getCertificate(new JcaX509v3CertificateBuilder(x500Name, new BigInteger(64, secureRandom), date, date2, x500Name, keyPair.getPublic()).build(new JcaContentSignerBuilder(str2.equalsIgnoreCase("EC") ? "SHA256withECDSA" : "SHA256WithRSAEncryption").build(privateKey)));
        certificate.verify(keyPair.getPublic());
        return SelfSignedCertificate.newSelfSignedCertificate(str, privateKey, certificate);
    }
}

package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class la60 implements s660 {
    public static final byte[] c = fq50.b("7a806c");
    public static final byte[] d = fq50.b("46bb91c3c5");
    public static final byte[] e = fq50.b("36864200e0eaf5284d884a0e77d31646");
    public static final byte[] f = fq50.b("bae8e37fc83441b16034566b");
    public static final byte[] g = fq50.b("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    public static final t0b h = new t0b((byte) 12);
    public final SecretKeySpec a;
    public final byte[] b;

    public la60(byte[] bArr, byte[] bArr2) throws InvalidAlgorithmParameterException {
        this.b = bArr2;
        iq50.b(bArr.length);
        this.a = new SecretKeySpec(bArr, "AES");
    }

    public static boolean a(Cipher cipher) {
        try {
            byte[] bArr = f;
            cipher.init(2, new SecretKeySpec(e, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(d);
            byte[] bArr2 = g;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), c);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipher = (Cipher) h.get();
        if (cipher == null) {
            vf30.h("AES GCM SIV cipher is not available or is invalid.");
            return null;
        }
        int length = bArr.length;
        if (length < 28) {
            vf30.h("ciphertext too short");
            return null;
        }
        cipher.init(2, this.a, new GCMParameterSpec(128, bArr, 0, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, 12, length - 12);
    }

    @Override // defpackage.s660
    public final byte[] f(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.b;
        if (bArr3.length == 0) {
            return b(bArr, bArr2);
        }
        if (zb60.c(bArr3, bArr)) {
            return b(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
        }
        vf30.h("Decryption failed (OutputPrefix mismatch).");
        return null;
    }
}

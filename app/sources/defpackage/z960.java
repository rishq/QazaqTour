package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z960 implements s660 {
    public static final byte[] c = fq50.b("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");
    public static final byte[] d = fq50.b("070000004041424344454647");
    public static final byte[] e = fq50.b("a0784d7a4716f3feb4f64e7f4b39bf04");
    public static final t0b f = new t0b((byte) 11);
    public final SecretKeySpec a;
    public final byte[] b;

    public z960(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!tj50.a(1)) {
            vf30.h("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (f.get() == null) {
            vf30.h("JCE does not support algorithm: ChaCha20-Poly1305");
            throw null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.a = new SecretKeySpec(bArr, "ChaCha20");
        this.b = bArr2;
    }

    public static boolean a(Cipher cipher) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(d);
            byte[] bArr = c;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = e;
            if (cipher.doFinal(bArr2).length != 0) {
                return false;
            }
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            return cipher.doFinal(bArr2).length == 0;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // defpackage.s660
    public final byte[] f(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            k530.j("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.b;
        if (length < bArr3.length + 28) {
            vf30.h("ciphertext too short");
            return null;
        }
        if (!zb60.c(bArr3, bArr)) {
            vf30.h("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[12];
        System.arraycopy(bArr, bArr3.length, bArr4, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        Cipher cipher = (Cipher) f.get();
        cipher.init(2, this.a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int length2 = bArr3.length;
        return cipher.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}

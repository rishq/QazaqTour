package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ea60 implements s660 {
    public final /* synthetic */ byte a;
    public final byte[] b;
    public final Object c;

    public ea60(byte[] bArr, byte[] bArr2, byte b) throws GeneralSecurityException {
        this.a = b;
        switch (b) {
            case 3:
                this.c = new da60(bArr, (byte) 0);
                this.b = bArr2;
                return;
            case 4:
                this.c = new da60(bArr, (byte) 1);
                this.b = bArr2;
                return;
            default:
                if (!tj50.a(1)) {
                    vf30.h("Can not use ChaCha20Poly1305 in FIPS-mode.");
                    throw null;
                }
                if (((Cipher) z960.f.get()) == null) {
                    vf30.h("JCE does not support algorithm: ChaCha20-Poly1305");
                    throw null;
                }
                if (bArr.length != 32) {
                    throw new InvalidKeyException("The key length in bytes must be 32.");
                }
                this.b = bArr;
                this.c = bArr2;
                return;
        }
    }

    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 28) {
            vf30.h("ciphertext too short");
            return null;
        }
        return ((da60) this.c).A(ByteBuffer.wrap(bArr, 12, length - 12), Arrays.copyOf(bArr, 12), bArr2);
    }

    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 40) {
            vf30.h("ciphertext too short");
            return null;
        }
        return ((da60) this.c).A(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), bArr2);
    }

    @Override // defpackage.s660
    public final byte[] f(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte b = this.a;
        Object obj = this.c;
        byte[] bArr3 = this.b;
        switch (b) {
            case 0:
                s660 s660Var = (s660) obj;
                if (bArr3.length == 0) {
                    return s660Var.f(bArr, bArr2);
                }
                if (zb60.c(bArr3, bArr)) {
                    return s660Var.f(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
                }
                vf30.h("wrong prefix");
                return null;
            case 1:
                byte[] bArr4 = (byte[]) obj;
                if (bArr == null) {
                    k530.j("ciphertext is null");
                    return null;
                }
                int length = bArr.length;
                if (length < bArr4.length + 40) {
                    vf30.h("ciphertext too short");
                    return null;
                }
                if (!zb60.c(bArr4, bArr)) {
                    vf30.h("Decryption failed (OutputPrefix mismatch).");
                    return null;
                }
                byte[] bArr5 = new byte[24];
                System.arraycopy(bArr, bArr4.length, bArr5, 0, 24);
                int[] iArrC = ba60.c(ba60.d(bArr3), ba60.d(bArr5));
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(iArrC.length * 4).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.asIntBuffer().put(iArrC);
                SecretKeySpec secretKeySpec = new SecretKeySpec(byteBufferOrder.array(), "ChaCha20");
                byte[] bArr6 = new byte[12];
                System.arraycopy(bArr5, 16, bArr6, 4, 8);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr6);
                Cipher cipher = (Cipher) z960.f.get();
                cipher.init(2, secretKeySpec, ivParameterSpec);
                if (bArr2 != null && bArr2.length != 0) {
                    cipher.updateAAD(bArr2);
                }
                int length2 = bArr4.length;
                return cipher.doFinal(bArr, length2 + 24, (length - length2) - 24);
            case 2:
                if (bArr == null) {
                    k530.j("ciphertext is null");
                    return null;
                }
                int length3 = bArr.length;
                if (length3 < bArr3.length + 28) {
                    vf30.h("ciphertext too short");
                    return null;
                }
                if (!zb60.c(bArr3, bArr)) {
                    vf30.h("Decryption failed (OutputPrefix mismatch).");
                    return null;
                }
                int length4 = bArr3.length;
                t0b t0bVar = v960.a;
                Objects.equals(System.getProperty("java.vendor"), "The Android Project");
                GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, length4, 12);
                Cipher cipher2 = (Cipher) v960.a.get();
                cipher2.init(2, (SecretKeySpec) obj, gCMParameterSpec);
                if (bArr2 != null && bArr2.length != 0) {
                    cipher2.updateAAD(bArr2);
                }
                int length5 = bArr3.length;
                return cipher2.doFinal(bArr, length5 + 12, (length3 - length5) - 12);
            case 3:
                if (bArr3.length == 0) {
                    return a(bArr, bArr2);
                }
                if (zb60.c(bArr3, bArr)) {
                    return a(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                vf30.h("Decryption failed (OutputPrefix mismatch).");
                return null;
            default:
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

    public ea60(byte[] bArr, qg60 qg60Var) throws GeneralSecurityException {
        this.a = (byte) 2;
        if (tj50.a(2)) {
            t0b t0bVar = v960.a;
            iq50.b(bArr.length);
            this.c = new SecretKeySpec(bArr, "AES");
            this.b = qg60Var.b();
            return;
        }
        vf30.h("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        throw null;
    }

    public ea60(s660 s660Var, byte[] bArr) {
        this.a = (byte) 0;
        this.c = s660Var;
        int length = bArr.length;
        if (length == 0 || length == 5) {
            this.b = bArr;
        } else {
            k530.l("identifier has an invalid length");
            throw null;
        }
    }
}

package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fa60 implements s660 {
    public final byte[] a;
    public final int b;
    public final ng60 c;

    public fa60(byte[] bArr, qg60 qg60Var, int i) {
        this.c = new ng60(bArr);
        this.a = qg60Var.b();
        this.b = i;
    }

    @Override // defpackage.s660
    public final byte[] f(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            k530.j("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.a;
        int length2 = bArr3.length;
        int i = this.b;
        if (length < length2 + i + 28) {
            vf30.h("ciphertext too short");
            return null;
        }
        if (!zb60.c(bArr3, bArr)) {
            vf30.h("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        int length3 = bArr3.length;
        int i2 = i + length3;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length3, i2);
        byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length4 = bArrCopyOfRange.length;
        if (length4 > 12 || length4 < 8) {
            vf30.h("invalid salt size");
            return null;
        }
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 4, length4);
        System.arraycopy(bArrCopyOfRange, 0, bArr5, 4, length4);
        byte[] bArr6 = new byte[32];
        ng60 ng60Var = this.c;
        System.arraycopy(ng60Var.b(16, bArr4), 0, bArr6, 0, 16);
        System.arraycopy(ng60Var.b(16, bArr5), 0, bArr6, 16, 16);
        if (!tj50.a(2)) {
            vf30.h("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        t0b t0bVar = v960.a;
        iq50.b(32);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr6, "AES");
        int i3 = i2 + 12;
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i2, i3);
        if (bArrCopyOfRange2.length != 12) {
            vf30.h("iv is wrong size");
            return null;
        }
        if (length < i2 + 28) {
            vf30.h("ciphertext too short");
            return null;
        }
        Objects.equals(System.getProperty("java.vendor"), "The Android Project");
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArrCopyOfRange2, 0, 12);
        Cipher cipher = (Cipher) v960.a.get();
        cipher.init(2, secretKeySpec, gCMParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, i3, length - i3);
    }
}

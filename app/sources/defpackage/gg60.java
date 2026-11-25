package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gg60 implements s660 {
    public final eg60 a;
    public final pg60 b;
    public final int c;
    public final byte[] d;

    public gg60(eg60 eg60Var, pg60 pg60Var, int i, byte[] bArr) {
        this.a = eg60Var;
        this.b = pg60Var;
        this.c = i;
        this.d = bArr;
    }

    public static gg60 a(y760 y760Var) {
        byte[] bArrB = ((qg60) y760Var.b.b).b();
        f860 f860Var = y760Var.a;
        eg60 eg60Var = new eg60(bArrB, f860Var.c);
        String strValueOf = String.valueOf(f860Var.f);
        uc50 uc50Var = new uc50("HMAC".concat(strValueOf), new SecretKeySpec(((qg60) y760Var.c.b).b(), "HMAC"));
        int i = f860Var.d;
        return new gg60(eg60Var, new pg60(i, uc50Var), i, y760Var.d.b());
    }

    @Override // defpackage.s660
    public final byte[] f(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.d;
        int length = bArr3.length;
        int length2 = bArr.length;
        int i = this.c;
        if (length2 < length + i) {
            vf30.h("Decryption failed (ciphertext too short).");
            return null;
        }
        if (!zb60.c(bArr3, bArr)) {
            vf30.h("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        int i2 = length2 - i;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr3.length, i2);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i2, length2);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrD = ol50.d(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8));
        pg60 pg60Var = this.b;
        int i3 = pg60Var.b;
        vc60 vc60Var = pg60Var.a;
        byte[] bArr4 = pg60Var.d;
        int length3 = bArr4.length;
        byte[] bArr5 = pg60Var.c;
        if (!MessageDigest.isEqual(length3 > 0 ? ol50.d(bArr5, vc60Var.b(i3, ol50.d(bArrD, bArr4))) : ol50.d(bArr5, vc60Var.b(i3, bArrD)), bArrCopyOfRange2)) {
            vf30.h("invalid MAC");
            return null;
        }
        int length4 = bArrCopyOfRange.length;
        eg60 eg60Var = this.a;
        int i4 = eg60Var.b;
        if (length4 < i4) {
            vf30.h("ciphertext too short");
            return null;
        }
        byte[] bArr6 = new byte[i4];
        System.arraycopy(bArrCopyOfRange, 0, bArr6, 0, i4);
        int i5 = eg60Var.b;
        int i6 = length4 - i5;
        byte[] bArr7 = new byte[i6];
        Cipher cipher = (Cipher) eg60.d.get();
        byte[] bArr8 = new byte[eg60Var.c];
        System.arraycopy(bArr6, 0, bArr8, 0, i4);
        cipher.init(2, eg60Var.a, new IvParameterSpec(bArr8));
        if (cipher.doFinal(bArrCopyOfRange, i5, i6, bArr7, 0) == i6) {
            return bArr7;
        }
        vf30.h("stored output's length does not match input's length");
        return null;
    }
}

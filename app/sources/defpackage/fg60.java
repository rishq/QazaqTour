package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fg60 implements s660 {
    public static final t0b f = new t0b((byte) 15);
    public static final t0b g = new t0b((byte) 16);
    public final byte[] a;
    public final byte[] b;
    public final byte[] c;
    public final SecretKeySpec d;
    public final int e;

    public fg60(byte[] bArr, int i, byte[] bArr2) throws GeneralSecurityException {
        if (!tj50.a(1)) {
            vf30.h("Can not use AES-EAX in FIPS-mode.");
            throw null;
        }
        if (i != 12 && i != 16) {
            k530.l("IV size should be either 12 or 16 bytes");
            throw null;
        }
        this.e = i;
        iq50.b(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.d = secretKeySpec;
        Cipher cipher = (Cipher) f.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrC = c(cipher.doFinal(new byte[16]));
        this.a = bArrC;
        this.b = c(bArrC);
        this.c = bArr2;
    }

    public static fg60 a(g860 g860Var) throws GeneralSecurityException {
        if (tj50.a(1)) {
            return new fg60(((qg60) g860Var.b.b).b(), g860Var.a.b, g860Var.c.b());
        }
        vf30.h("Can not use AES-EAX in FIPS-mode.");
        return null;
    }

    public static void b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i = 0;
        while (i < 15) {
            byte b = bArr[i];
            int i2 = i + 1;
            bArr2[i] = (byte) (((b + b) ^ ((bArr[i2] & 255) >>> 7)) & 255);
            i = i2;
        }
        byte b2 = bArr[15];
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (b2 + b2));
        return bArr2;
    }

    public final byte[] d(Cipher cipher, int i, byte[] bArr, int i2, int i3) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int length;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i;
        byte[] bArr3 = this.a;
        if (i3 == 0) {
            b(bArr2, bArr3);
            return cipher.doFinal(bArr2);
        }
        byte[] bArr4 = new byte[16];
        cipher.doFinal(bArr2, 0, 16, bArr4);
        byte[] bArr5 = bArr2;
        byte[] bArr6 = bArr4;
        int i4 = 0;
        while (i3 - i4 > 16) {
            for (int i5 = 0; i5 < 16; i5++) {
                bArr6[i5] = (byte) (bArr[(i2 + i4) + i5] ^ bArr6[i5]);
            }
            cipher.doFinal(bArr6, 0, 16, bArr5);
            i4 += 16;
            byte[] bArr7 = bArr5;
            bArr5 = bArr6;
            bArr6 = bArr7;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4 + i2, i2 + i3);
        if (bArrCopyOfRange.length == 16) {
            b(bArrCopyOfRange, bArr3);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(this.b, 16);
            int i6 = 0;
            while (true) {
                length = bArrCopyOfRange.length;
                if (i6 >= length) {
                    break;
                }
                bArrCopyOf[i6] = (byte) (bArrCopyOf[i6] ^ bArrCopyOfRange[i6]);
                i6++;
            }
            bArrCopyOf[length] = (byte) (bArrCopyOf[length] ^ 128);
            bArrCopyOfRange = bArrCopyOf;
        }
        b(bArr6, bArrCopyOfRange);
        cipher.doFinal(bArr6, 0, 16, bArr5);
        return bArr5;
    }

    @Override // defpackage.s660
    public final byte[] f(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.c;
        int length2 = length - bArr3.length;
        int i = this.e;
        int i2 = (length2 - i) - 16;
        if (i2 < 0) {
            vf30.h("ciphertext too short");
            return null;
        }
        if (!zb60.c(bArr3, bArr)) {
            vf30.h("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        Cipher cipher = (Cipher) f.get();
        SecretKeySpec secretKeySpec = this.d;
        cipher.init(1, secretKeySpec);
        byte[] bArrD = d(cipher, 0, bArr, bArr3.length, this.e);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrD2 = d(cipher, 1, bArr4, 0, bArr4.length);
        byte[] bArrD3 = d(cipher, 2, bArr, bArr3.length + i, i2);
        int i3 = length - 16;
        byte b = 0;
        for (int i4 = 0; i4 < 16; i4++) {
            b = (byte) (b | (((bArr[i3 + i4] ^ bArrD2[i4]) ^ bArrD[i4]) ^ bArrD3[i4]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = (Cipher) g.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrD));
        return cipher2.doFinal(bArr, bArr3.length + i, i2);
    }
}

package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ca60 {
    public final int[] a;
    public final boolean b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public ca60(byte[] bArr, int i, byte b) throws InvalidKeyException {
        this.c = b;
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.a = ba60.d(bArr);
        this.b = i;
    }

    public final int a() {
        switch (this.c) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }

    public final ByteBuffer b(int i, byte[] bArr) {
        int[] iArrD = ba60.d(bArr);
        byte b = this.c;
        int[] iArr = null;
        int[] iArr2 = this.a;
        switch (b) {
            case 0:
                int length = iArrD.length;
                if (length == 3) {
                    iArr = new int[16];
                    int[] iArr3 = ba60.a;
                    System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
                    System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
                    iArr[12] = i;
                    System.arraycopy(iArrD, 0, iArr, 13, 3);
                } else {
                    i1f.o("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length * 32)});
                }
                break;
            default:
                int length2 = iArrD.length;
                if (length2 == 6) {
                    iArr = new int[16];
                    int[] iArrC = ba60.c(iArr2, iArrD);
                    int[] iArr4 = ba60.a;
                    System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                    System.arraycopy(iArrC, 0, iArr, iArr4.length, 8);
                    iArr[12] = i;
                    iArr[13] = 0;
                    iArr[14] = iArrD[4];
                    iArr[15] = iArrD[5];
                } else {
                    i1f.o("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length2 * 32)});
                }
                break;
        }
        int[] iArr5 = (int[]) iArr.clone();
        ba60.b(iArr5);
        for (int i2 = 0; i2 < 16; i2++) {
            iArr[i2] = iArr[i2] + iArr5[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArr, 0, 16);
        return byteBufferOrder;
    }
}

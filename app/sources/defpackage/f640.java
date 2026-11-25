package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f640 extends zpw {
    public MessageDigest c;

    public final byte[] g(String str) {
        byte[] bArr;
        byte[] bArrArray;
        String[] strArrSplit = str.split(ServerSentEventKt.SPACE);
        int length = strArrSplit.length;
        int i = 4;
        if (length == 1) {
            int iF0 = egj.f0(strArrSplit[0]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(iF0);
            bArrArray = byteBufferAllocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    int iF1 = egj.f0(strArrSplit[i2]);
                    int i3 = (iF1 >> 16) ^ ((char) iF1);
                    byte b = (byte) i3;
                    byte b2 = (byte) (i3 >> 8);
                    int i4 = i2 + i2;
                    bArr[i4] = new byte[]{b, b2}[0];
                    bArr[i4 + 1] = b2;
                }
            } else {
                bArr = new byte[length];
                for (int i5 = 0; i5 < strArrSplit.length; i5++) {
                    int iF2 = egj.f0(strArrSplit[i5]);
                    bArr[i5] = (byte) ((iF2 >> 24) ^ (((iF2 & 255) ^ ((iF2 >> 8) & 255)) ^ ((iF2 >> 16) & 255)));
                }
            }
            bArrArray = bArr;
        }
        this.c = f();
        synchronized (this.a) {
            try {
                MessageDigest messageDigest = this.c;
                if (messageDigest == null) {
                    return new byte[0];
                }
                messageDigest.reset();
                this.c.update(bArrArray);
                byte[] bArrDigest = this.c.digest();
                int length2 = bArrDigest.length;
                if (length2 <= 4) {
                    i = length2;
                }
                byte[] bArr2 = new byte[i];
                System.arraycopy(bArrDigest, 0, bArr2, 0, i);
                return bArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

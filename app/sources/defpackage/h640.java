package defpackage;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h640 extends zpw {
    public MessageDigest c;
    public final int d;
    public final int e;

    public h640(int i) {
        super((byte) 1);
        int i2 = i >> 3;
        this.d = (i & 7) > 0 ? i2 + 1 : i2;
        this.e = i;
    }

    public final byte[] g(String str) {
        synchronized (this.a) {
            try {
                MessageDigest messageDigestF = f();
                this.c = messageDigestF;
                if (messageDigestF == null) {
                    return new byte[0];
                }
                messageDigestF.reset();
                this.c.update(str.getBytes(Charset.forName("UTF-8")));
                byte[] bArrDigest = this.c.digest();
                int length = bArrDigest.length;
                int i = this.d;
                if (length > i) {
                    length = i;
                }
                byte[] bArr = new byte[length];
                System.arraycopy(bArrDigest, 0, bArr, 0, length);
                if ((this.e & 7) > 0) {
                    long j = 0;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 > 0) {
                            j <<= 8;
                        }
                        j += (long) (bArr[i2] & 255);
                    }
                    long j2 = j >>> (8 - (this.e & 7));
                    int i3 = this.d;
                    while (true) {
                        i3--;
                        if (i3 < 0) {
                            break;
                        }
                        bArr[i3] = (byte) (255 & j2);
                        j2 >>>= 8;
                    }
                }
                return bArr;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

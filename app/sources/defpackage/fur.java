package defpackage;

import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fur implements Closeable {
    public static final Logger h = Logger.getLogger(fur.class.getName());
    public final RandomAccessFile b;
    public int c;
    public int d;
    public cur e;
    public cur f;
    public final byte[] g;

    public fur(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.g = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + DiskFileUpload.postfix);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    r(bArr2, i, iArr[i2]);
                    i += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    k530.n("Rename failed!");
                    throw null;
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.b = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iG = g(0, bArr);
        this.c = iG;
        if (iG <= randomAccessFile2.length()) {
            this.d = g(4, bArr);
            int iG2 = g(8, bArr);
            int iG3 = g(12, bArr);
            this.e = f(iG2);
            this.f = f(iG3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.c + ", Actual length: " + randomAccessFile2.length());
    }

    public static int g(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public static void r(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public final void a(byte[] bArr) {
        int iO;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    b(length);
                    boolean zE = e();
                    if (zE) {
                        iO = 16;
                    } else {
                        cur curVar = this.f;
                        iO = o(curVar.b + 4 + curVar.c);
                    }
                    cur curVar2 = new cur(iO, length, (byte) 0);
                    r(this.g, 0, length);
                    j(this.g, iO, 4);
                    j(bArr, iO + 4, length);
                    q(this.c, this.d + 1, zE ? iO : this.e.b, iO);
                    this.f = curVar2;
                    this.d++;
                    if (zE) {
                        this.e = curVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final void b(int i) throws IOException {
        int i2 = i + 4;
        int iM = this.c - m();
        if (iM >= i2) {
            return;
        }
        int i3 = this.c;
        do {
            iM += i3;
            i3 <<= 1;
        } while (iM < i2);
        RandomAccessFile randomAccessFile = this.b;
        randomAccessFile.setLength(i3);
        randomAccessFile.getChannel().force(true);
        cur curVar = this.f;
        int iO = o(curVar.b + 4 + curVar.c);
        if (iO < this.e.b) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.c);
            long j = iO - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                k530.h("Copied insufficient number of bytes!");
                return;
            }
        }
        int i4 = this.f.b;
        int i5 = this.e.b;
        if (i4 < i5) {
            int i6 = (this.c + i4) - 16;
            q(i3, this.d, i5, i6);
            this.f = new cur(i6, this.f.c, (byte) 0);
        } else {
            q(i3, this.d, i5, i4);
        }
        this.c = i3;
    }

    public final synchronized void c(eur eurVar) {
        int iO = this.e.b;
        for (int i = 0; i < this.d; i++) {
            cur curVarF = f(iO);
            eurVar.b(new dur(this, curVarF), curVarF.c);
            iO = o(curVarF.b + 4 + curVarF.c);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.b.close();
    }

    public final synchronized boolean e() {
        return this.d == 0;
    }

    public final cur f(int i) throws IOException {
        if (i == 0) {
            return cur.d;
        }
        RandomAccessFile randomAccessFile = this.b;
        randomAccessFile.seek(i);
        return new cur(i, randomAccessFile.readInt(), (byte) 0);
    }

    public final synchronized void h() {
        if (e()) {
            throw new NoSuchElementException();
        }
        byte b = 0;
        if (this.d == 1) {
            synchronized (this) {
                q(4096, 0, 0, 0);
                this.d = 0;
                cur curVar = cur.d;
                this.e = curVar;
                this.f = curVar;
                if (this.c > 4096) {
                    RandomAccessFile randomAccessFile = this.b;
                    randomAccessFile.setLength(4096L);
                    randomAccessFile.getChannel().force(true);
                }
                this.c = 4096;
            }
        } else {
            cur curVar2 = this.e;
            int iO = o(curVar2.b + 4 + curVar2.c);
            i(iO, 0, 4, this.g);
            int iG = g(0, this.g);
            q(this.c, this.d - 1, iO, this.f.b);
            this.d--;
            this.e = new cur(iO, iG, b);
        }
    }

    public final void i(int i, int i2, int i3, byte[] bArr) throws IOException {
        int iO = o(i);
        int i4 = iO + i3;
        int i5 = this.c;
        RandomAccessFile randomAccessFile = this.b;
        if (i4 <= i5) {
            randomAccessFile.seek(iO);
            randomAccessFile.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iO;
        randomAccessFile.seek(iO);
        randomAccessFile.readFully(bArr, i2, i6);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i2 + i6, i3 - i6);
    }

    public final void j(byte[] bArr, int i, int i2) throws IOException {
        int iO = o(i);
        int i3 = iO + i2;
        int i4 = this.c;
        RandomAccessFile randomAccessFile = this.b;
        if (i3 <= i4) {
            randomAccessFile.seek(iO);
            randomAccessFile.write(bArr, 0, i2);
            return;
        }
        int i5 = i4 - iO;
        randomAccessFile.seek(iO);
        randomAccessFile.write(bArr, 0, i5);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i5, i2 - i5);
    }

    public final int m() {
        if (this.d == 0) {
            return 16;
        }
        cur curVar = this.f;
        int i = curVar.b;
        int i2 = this.e.b;
        return i >= i2 ? (i - i2) + 4 + curVar.c + 16 : (((i + 4) + curVar.c) + this.c) - i2;
    }

    public final int o(int i) {
        int i2 = this.c;
        return i < i2 ? i : (i + 16) - i2;
    }

    public final void q(int i, int i2, int i3, int i4) throws IOException {
        int[] iArr = {i, i2, i3, i4};
        int i5 = 0;
        int i6 = 0;
        while (true) {
            byte[] bArr = this.g;
            if (i5 >= 4) {
                RandomAccessFile randomAccessFile = this.b;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                r(bArr, i6, iArr[i5]);
                i6 += 4;
                i5++;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(fur.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.c);
        sb.append(", size=");
        sb.append(this.d);
        sb.append(", first=");
        sb.append(this.e);
        sb.append(", last=");
        sb.append(this.f);
        sb.append(", element lengths=[");
        try {
            c(new bur(sb));
        } catch (IOException e) {
            h.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }
}

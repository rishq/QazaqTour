package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xcx implements Closeable {
    public final FileInputStream b;
    public final Charset c;
    public byte[] d;
    public int e;
    public int f;

    public xcx(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(sa20.a)) {
            k530.l("Unsupported encoding");
            throw null;
        }
        this.b = fileInputStream;
        this.c = charset;
        this.d = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    public final String a() {
        int i;
        synchronized (this.b) {
            try {
                byte[] bArr = this.d;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                int i2 = this.e;
                if (i2 >= this.f) {
                    int i3 = this.b.read(bArr, 0, bArr.length);
                    if (i3 == -1) {
                        throw new EOFException();
                    }
                    this.e = 0;
                    this.f = i3;
                    i2 = 0;
                }
                while (i2 != this.f) {
                    byte[] bArr2 = this.d;
                    if (bArr2[i2] == 10) {
                        int i4 = this.e;
                        if (i2 != i4) {
                            i = i2 - 1;
                            if (bArr2[i] != 13) {
                                i = i2;
                            }
                        } else {
                            i = i2;
                        }
                        String str = new String(bArr2, i4, i - i4, this.c.name());
                        this.e = i2 + 1;
                        return str;
                    }
                    i2++;
                }
                wcx wcxVar = new wcx(this, (this.f - this.e) + 80);
                while (true) {
                    byte[] bArr3 = this.d;
                    int i5 = this.e;
                    wcxVar.write(bArr3, i5, this.f - i5);
                    this.f = -1;
                    FileInputStream fileInputStream = this.b;
                    byte[] bArr4 = this.d;
                    int i6 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i6 == -1) {
                        throw new EOFException();
                    }
                    this.e = 0;
                    this.f = i6;
                    for (int i7 = 0; i7 != this.f; i7++) {
                        byte[] bArr5 = this.d;
                        if (bArr5[i7] == 10) {
                            int i8 = this.e;
                            if (i7 != i8) {
                                wcxVar.write(bArr5, i8, i7 - i8);
                            }
                            this.e = i7 + 1;
                            return wcxVar.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b) {
            try {
                if (this.d != null) {
                    this.d = null;
                    this.b.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

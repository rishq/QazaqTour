package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dur extends InputStream {
    public int b;
    public int c;
    public final /* synthetic */ fur d;

    public dur(fur furVar, cur curVar) {
        this.d = furVar;
        this.b = furVar.o(curVar.b + 4);
        this.c = curVar.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            k530.j("buffer");
            return 0;
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.c;
        if (i3 <= 0) {
            return -1;
        }
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.b;
        fur furVar = this.d;
        furVar.i(i4, i, i2, bArr);
        this.b = furVar.o(this.b + i2);
        this.c -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        fur furVar = this.d;
        RandomAccessFile randomAccessFile = furVar.b;
        if (this.c == 0) {
            return -1;
        }
        randomAccessFile.seek(this.b);
        int i = randomAccessFile.read();
        this.b = furVar.o(this.b + 1);
        this.c--;
        return i;
    }
}

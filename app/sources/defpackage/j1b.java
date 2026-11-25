package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j1b extends e1b {
    public j1b(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.b.mark(Integer.MAX_VALUE);
        } else {
            k530.l("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void b(long j) throws IOException {
        int i = this.c;
        if (i > j) {
            this.c = 0;
            this.b.reset();
        } else {
            j -= (long) i;
        }
        a((int) j);
    }

    public j1b(byte[] bArr) {
        super(bArr);
        this.b.mark(Integer.MAX_VALUE);
    }
}

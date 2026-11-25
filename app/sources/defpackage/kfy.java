package defpackage;

import android.net.Uri;
import androidx.media3.datasource.cache.CacheDataSink$CacheDataSinkException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kfy implements d98 {
    public final d98 b;
    public final bt3 c;
    public boolean d;
    public long e;

    public kfy(d98 d98Var, bt3 bt3Var) {
        d98Var.getClass();
        this.b = d98Var;
        bt3Var.getClass();
        this.c = bt3Var;
    }

    @Override // defpackage.d98
    public final void close() throws CacheDataSink$CacheDataSinkException {
        bt3 bt3Var = this.c;
        try {
            this.b.close();
            if (this.d) {
                this.d = false;
                if (bt3Var.c == null) {
                    return;
                }
                try {
                    bt3Var.a();
                } catch (IOException e) {
                    throw new CacheDataSink$CacheDataSinkException(e);
                }
            }
        } catch (Throwable th) {
            if (this.d) {
                this.d = false;
                if (bt3Var.c != null) {
                    try {
                        bt3Var.a();
                    } catch (IOException e2) {
                        throw new CacheDataSink$CacheDataSinkException(e2);
                    }
                }
            }
            throw th;
        }
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) throws CacheDataSink$CacheDataSinkException {
        long jE = this.b.e(j98Var);
        this.e = jE;
        if (jE == 0) {
            return 0L;
        }
        if (j98Var.g == -1 && jE != -1) {
            j98Var = j98Var.c(0L, jE);
        }
        int i = j98Var.i;
        this.d = true;
        bt3 bt3Var = this.c;
        bt3Var.getClass();
        j98Var.h.getClass();
        if (j98Var.g == -1 && (i & 2) == 2) {
            bt3Var.c = null;
        } else {
            bt3Var.c = j98Var;
            bt3Var.d = (i & 4) == 4 ? bt3Var.b : Long.MAX_VALUE;
            bt3Var.h = 0L;
            try {
                bt3Var.b(j98Var);
            } catch (IOException e) {
                throw new CacheDataSink$CacheDataSinkException(e);
            }
        }
        return this.e;
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        return this.b.getUri();
    }

    @Override // defpackage.d98
    public final Map h() {
        return this.b.h();
    }

    @Override // defpackage.d98
    public final void n(nl8 nl8Var) {
        nl8Var.getClass();
        this.b.n(nl8Var);
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) throws CacheDataSink$CacheDataSinkException {
        if (this.e == 0) {
            return -1;
        }
        int i3 = this.b.read(bArr, i, i2);
        if (i3 > 0) {
            bt3 bt3Var = this.c;
            j98 j98Var = bt3Var.c;
            if (j98Var != null) {
                int i4 = 0;
                while (i4 < i3) {
                    try {
                        if (bt3Var.g == bt3Var.d) {
                            bt3Var.a();
                            bt3Var.b(j98Var);
                        }
                        int iMin = (int) Math.min(i3 - i4, bt3Var.d - bt3Var.g);
                        OutputStream outputStream = bt3Var.f;
                        String str = va20.a;
                        outputStream.write(bArr, i + i4, iMin);
                        i4 += iMin;
                        long j = iMin;
                        bt3Var.g += j;
                        bt3Var.h += j;
                    } catch (IOException e) {
                        throw new CacheDataSink$CacheDataSinkException(e);
                    }
                }
            }
            long j2 = this.e;
            if (j2 != -1) {
                this.e = j2 - ((long) i3);
            }
        }
        return i3;
    }
}

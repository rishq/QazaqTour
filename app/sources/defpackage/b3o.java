package defpackage;

import android.net.Uri;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b3o extends y23 {
    public final OkHttpClient f;
    public final n4g g;
    public final n4g h;
    public j98 i;
    public kbt j;
    public InputStream k;
    public boolean l;
    public long m;
    public long n;

    static {
        iqk.a("media3.datasource.okhttp");
    }

    public b3o(OkHttpClient okHttpClient, n4g n4gVar) {
        super(true);
        this.f = okHttpClient;
        this.h = n4gVar;
        this.g = new n4g((byte) 0);
    }

    public static kbt j(xv3 xv3Var) throws IOException {
        ouv ouvVar = new ouv();
        FirebasePerfOkHttpClient.enqueue(xv3Var, new hpk(ouvVar, (byte) 4));
        try {
            return (kbt) ouvVar.get();
        } catch (InterruptedException unused) {
            ((n1s) xv3Var).cancel();
            throw new InterruptedIOException();
        } catch (ExecutionException e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.d98
    public final void close() {
        if (this.l) {
            this.l = false;
            b();
            i();
        }
        this.j = null;
        this.i = null;
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) throws HttpDataSource$HttpDataSourceException {
        n5g n5gVarC;
        this.i = j98Var;
        long j = 0;
        this.n = 0L;
        this.m = 0L;
        c();
        long j2 = j98Var.f;
        byte b = j98Var.c;
        long j3 = j98Var.g;
        String string = j98Var.a.toString();
        string.getClass();
        try {
            m5g m5gVar = new m5g();
            m5gVar.f(null, string);
            n5gVarC = m5gVar.c();
        } catch (IllegalArgumentException unused) {
            n5gVarC = null;
        }
        if (n5gVarC == null) {
            throw new HttpDataSource$HttpDataSourceException("Malformed URL", 1004);
        }
        m6t m6tVar = new m6t();
        m6tVar.a = n5gVarC;
        HashMap map = new HashMap();
        map.putAll(this.h.a());
        map.putAll(this.g.a());
        map.putAll(j98Var.e);
        for (Map.Entry entry : map.entrySet()) {
            m6tVar.e((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = p5g.a(j2, j3);
        if (strA != null) {
            m6tVar.a("Range", strA);
        }
        if ((j98Var.i & 1) != 1) {
            m6tVar.a("Accept-Encoding", "identity");
        }
        byte[] bArr = j98Var.d;
        m6tVar.f(j98.b(b), bArr != null ? t6t.create(bArr) : b == 2 ? t6t.create(va20.b) : null);
        try {
            kbt kbtVarJ = j(this.f.newCall(m6tVar.b()));
            this.j = kbtVarJ;
            pbt pbtVar = kbtVarJ.h;
            pbtVar.getClass();
            this.k = pbtVar.byteStream();
            int i = kbtVarJ.e;
            if (!kbtVarJ.b()) {
                if (i == 416 && j2 == p5g.c(kbtVarJ.g.f(HttpHeaders.Names.CONTENT_RANGE))) {
                    this.l = true;
                    d(j98Var);
                    if (j3 != -1) {
                        return j3;
                    }
                    return 0L;
                }
                try {
                    InputStream inputStream = this.k;
                    inputStream.getClass();
                    or3.b(inputStream);
                } catch (IOException unused2) {
                    String str = va20.a;
                }
                TreeMap treeMapN = kbtVarJ.g.n();
                i();
                throw new HttpDataSource$InvalidResponseCodeException(i, i == 416 ? new DataSourceException(2008) : null, treeMapN);
            }
            pbtVar.contentType();
            if (i == 200 && j2 != 0) {
                j = j2;
            }
            if (j3 != -1) {
                this.m = j3;
            } else {
                String strF = kbtVarJ.g.f("Content-Length");
                if (strF == null) {
                    strF = null;
                }
                String strF2 = kbtVarJ.g.f(HttpHeaders.Names.CONTENT_RANGE);
                long jB = p5g.b(strF, strF2 != null ? strF2 : null);
                this.m = jB != -1 ? jB - j : -1L;
            }
            this.l = true;
            d(j98Var);
            try {
                k(j);
                return this.m;
            } catch (HttpDataSource$HttpDataSourceException e) {
                i();
                throw e;
            }
        } catch (IOException e2) {
            throw HttpDataSource$HttpDataSourceException.a(e2, 1);
        }
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        kbt kbtVar = this.j;
        if (kbtVar != null) {
            return Uri.parse(kbtVar.b.a.i);
        }
        j98 j98Var = this.i;
        if (j98Var != null) {
            return j98Var.a;
        }
        return null;
    }

    @Override // defpackage.d98
    public final Map h() {
        kbt kbtVar = this.j;
        return kbtVar == null ? Collections.EMPTY_MAP : kbtVar.g.n();
    }

    public final void i() {
        kbt kbtVar = this.j;
        if (kbtVar != null) {
            pbt pbtVar = kbtVar.h;
            pbtVar.getClass();
            pbtVar.close();
        }
        this.k = null;
    }

    public final void k(long j) throws HttpDataSource$HttpDataSourceException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            try {
                int iMin = (int) Math.min(j, 4096L);
                InputStream inputStream = this.k;
                String str = va20.a;
                int i = inputStream.read(bArr, 0, iMin);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i == -1) {
                    throw new HttpDataSource$HttpDataSourceException(2008);
                }
                j -= (long) i;
                a(i);
            } catch (IOException e) {
                if (!(e instanceof HttpDataSource$HttpDataSourceException)) {
                    throw new HttpDataSource$HttpDataSourceException(2000);
                }
                throw ((HttpDataSource$HttpDataSourceException) e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) throws HttpDataSource$HttpDataSourceException {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.m;
            if (j != -1) {
                long j2 = j - this.n;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.k;
                    String str = va20.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.n += (long) i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.k;
                String str2 = va20.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                    this.n += (long) i3;
                    a(i3);
                    return i3;
                }
            }
            return -1;
        } catch (IOException e) {
            String str3 = va20.a;
            throw HttpDataSource$HttpDataSourceException.a(e, 2);
        }
    }
}

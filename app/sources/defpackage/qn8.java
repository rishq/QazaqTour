package defpackage;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qn8 extends y23 {
    public final n4g f;
    public final n4g g;
    public j98 h;
    public HttpURLConnection i;
    public InputStream j;
    public boolean k;
    public int l;
    public long m;
    public long n;

    public qn8(n4g n4gVar) {
        super(true);
        this.f = n4gVar;
        this.g = new n4g((byte) 0);
    }

    @Override // defpackage.d98
    public final void close() {
        try {
            InputStream inputStream = this.j;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = va20.a;
                    throw new HttpDataSource$HttpDataSourceException(e, 2000, 3);
                }
            }
            this.j = null;
            i();
            if (this.k) {
                this.k = false;
                b();
            }
            this.i = null;
            this.h = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.j = null;
            i();
            if (this.k) {
                this.k = false;
                b();
            }
            this.i = null;
            this.h = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) throws HttpDataSource$HttpDataSourceException {
        this.h = j98Var;
        long j = 0;
        this.n = 0L;
        this.m = 0L;
        c();
        try {
            Thread threadCurrentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId()));
            HttpURLConnection httpURLConnectionJ = j(new URL(j98Var.a.toString()), j98Var.c, j98Var.d, j98Var.f, j98Var.g, (j98Var.i & 1) == 1, true, j98Var.e);
            long j2 = j98Var.g;
            long j3 = j98Var.f;
            this.i = httpURLConnectionJ;
            this.l = httpURLConnectionJ.getResponseCode();
            httpURLConnectionJ.getResponseMessage();
            int i = this.l;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionJ.getHeaderFields();
                if (this.l == 416 && j3 == p5g.c(httpURLConnectionJ.getHeaderField(HttpHeaders.Names.CONTENT_RANGE))) {
                    this.k = true;
                    d(j98Var);
                    if (j2 != -1) {
                        return j2;
                    }
                    return 0L;
                }
                InputStream errorStream = httpURLConnectionJ.getErrorStream();
                try {
                    if (errorStream != null) {
                        or3.b(errorStream);
                    } else {
                        String str = va20.a;
                    }
                } catch (IOException unused) {
                    String str2 = va20.a;
                }
                i();
                throw new HttpDataSource$InvalidResponseCodeException(this.l, this.l == 416 ? new DataSourceException(2008) : null, headerFields);
            }
            httpURLConnectionJ.getContentType();
            if (this.l == 200 && j3 != 0) {
                j = j3;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionJ.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase || j2 != -1) {
                this.m = j2;
            } else {
                long jB = p5g.b(httpURLConnectionJ.getHeaderField("Content-Length"), httpURLConnectionJ.getHeaderField(HttpHeaders.Names.CONTENT_RANGE));
                this.m = jB != -1 ? jB - j : -1L;
            }
            try {
                this.j = httpURLConnectionJ.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.j = new GZIPInputStream(this.j);
                }
                this.k = true;
                d(j98Var);
                try {
                    k(j);
                    return this.m;
                } catch (IOException e) {
                    i();
                    if (e instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e, 2000, 1);
                }
            } catch (IOException e2) {
                i();
                throw new HttpDataSource$HttpDataSourceException(e2, 2000, 1);
            }
        } catch (IOException e3) {
            i();
            throw HttpDataSource$HttpDataSourceException.a(e3, 1);
        }
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.i;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        j98 j98Var = this.h;
        if (j98Var != null) {
            return j98Var.a;
        }
        return null;
    }

    @Override // defpackage.d98
    public final Map h() {
        HttpURLConnection httpURLConnection = this.i;
        return httpURLConnection == null ? hqs.h : new pn8(httpURLConnection.getHeaderFields(), (byte) 0);
    }

    public final void i() {
        HttpURLConnection httpURLConnection = this.i;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                sm30.u("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    public final HttpURLConnection j(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setConnectTimeout(8000);
        httpURLConnection.setReadTimeout(8000);
        HashMap map2 = new HashMap();
        map2.putAll(this.f.a());
        map2.putAll(this.g.a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = p5g.a(j, j2);
        if (strA != null) {
            httpURLConnection.setRequestProperty("Range", strA);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(j98.b(i));
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    public final void k(long j) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096L);
            InputStream inputStream = this.j;
            String str = va20.a;
            int i = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), 2000, 1);
            }
            if (i == -1) {
                throw new HttpDataSource$HttpDataSourceException(2008);
            }
            j -= (long) i;
            a(i);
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
                    InputStream inputStream = this.j;
                    String str = va20.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.n += (long) i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.j;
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

package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzgi;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class at40 extends qu50 implements rb60 {
    public static final Pattern w = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public final int f;
    public final int g;
    public final String h;
    public final n4g i;
    public s160 j;
    public HttpURLConnection k;
    public final ArrayDeque l;
    public InputStream m;
    public boolean n;
    public int o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public final long u;
    public final long v;

    public at40(String str, ts40 ts40Var, int i, int i2, long j, long j2) {
        super(true);
        if (TextUtils.isEmpty(str)) {
            qfu.e();
            throw null;
        }
        this.h = str;
        this.i = new n4g((byte) 1);
        this.f = i;
        this.g = i2;
        this.l = new ArrayDeque();
        this.u = j;
        this.v = j2;
        if (ts40Var != null) {
            b(ts40Var);
        }
    }

    @Override // defpackage.qu50, defpackage.uy50
    public final Map c() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public final HttpURLConnection g(long j, int i, long j2) throws zzgi {
        String string = this.j.a.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            httpURLConnection.setConnectTimeout(this.f);
            httpURLConnection.setReadTimeout(this.g);
            for (Map.Entry entry : this.i.b().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-" + j2);
            httpURLConnection.setRequestProperty("User-Agent", this.h);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.l.add(httpURLConnection);
            String string2 = this.j.a.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.o = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    httpURLConnection.getHeaderFields();
                    h();
                    throw new us40(fbu.f(this.o, "Response code: "), 2000, i);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.m != null) {
                        inputStream = new SequenceInputStream(this.m, inputStream);
                    }
                    this.m = inputStream;
                    return httpURLConnection;
                } catch (IOException e) {
                    h();
                    throw new zzgi(e, 2000, i);
                }
            } catch (IOException e2) {
                h();
                throw new zzgi("Unable to connect to ".concat(String.valueOf(string2)), e2, 2000, i);
            }
        } catch (IOException e3) {
            throw new zzgi("Unable to connect to ".concat(String.valueOf(string)), e3, 2000, i);
        }
    }

    public final void h() {
        while (true) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty()) {
                this.k = null;
                return;
            } else {
                try {
                    ((HttpURLConnection) arrayDeque.remove()).disconnect();
                } catch (Exception e) {
                    zvz.U("Unexpected error while disconnecting", e);
                }
            }
        }
    }

    @Override // defpackage.uy50
    public final Uri i() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // defpackage.uy50
    public final void k() {
        try {
            InputStream inputStream = this.m;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new zzgi(e, 2000, 3);
                }
            }
            this.m = null;
            h();
            if (this.n) {
                this.n = false;
                a();
            }
        } catch (Throwable th) {
            this.m = null;
            h();
            if (this.n) {
                this.n = false;
                a();
            }
            throw th;
        }
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws zzgi {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.p;
            long j2 = this.q;
            if (j - j2 == 0) {
                return -1;
            }
            long j3 = this.r + j2;
            long j4 = i2;
            long j5 = this.v;
            long j6 = j3 + j4 + j5;
            long j7 = this.t;
            long j8 = j7 + 1;
            if (j6 > j8) {
                long j9 = this.s;
                if (j7 < j9) {
                    long jMin = Math.min(j9, Math.max(((this.u + j8) - j5) - 1, (-1) + j8 + j4));
                    g(j8, 2, jMin);
                    this.t = jMin;
                    j7 = jMin;
                }
            }
            int i3 = this.m.read(bArr, i, (int) Math.min(j4, ((j7 + 1) - this.r) - this.q));
            if (i3 == -1) {
                throw new EOFException();
            }
            this.q += (long) i3;
            y(i3);
            return i3;
        } catch (IOException e) {
            throw new zzgi(e, 2000, 2);
        }
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzgi {
        this.j = s160Var;
        this.q = 0L;
        long j = s160Var.c;
        long j2 = s160Var.d;
        long jMin = this.u;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2);
        }
        this.r = j;
        HttpURLConnection httpURLConnectionG = g(j, 1, (jMin + j) - 1);
        this.k = httpURLConnectionG;
        String headerField = httpURLConnectionG.getHeaderField(HttpHeaders.Names.CONTENT_RANGE);
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = w.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long j3 = Long.parseLong(matcher.group(2));
                    long j4 = Long.parseLong(matcher.group(3));
                    if (j2 != -1) {
                        this.p = j2;
                        this.s = Math.max(j3, (this.r + j2) - 1);
                    } else {
                        this.p = j4 - this.r;
                        this.s = j4 - 1;
                    }
                    this.t = j3;
                    this.n = true;
                    f(s160Var);
                    return this.p;
                } catch (NumberFormatException unused) {
                    zvz.T("Unexpected Content-Range [" + headerField + "]");
                }
            }
        }
        throw new us40("Invalid content range: ".concat(String.valueOf(headerField)), 2000, 1);
    }
}

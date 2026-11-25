package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzfs;
import com.google.android.gms.internal.ads.zzgi;
import com.google.android.gms.internal.ads.zzgk;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e860 extends qu50 implements rb60 {
    public final boolean f;
    public final int g;
    public final int h;
    public final String i;
    public final n4g j;
    public final n4g k;
    public s160 l;
    public HttpURLConnection m;
    public InputStream n;
    public boolean o;
    public int p;
    public long q;
    public long r;

    public /* synthetic */ e860(String str, int i, int i2, boolean z, n4g n4gVar) {
        super(true);
        this.i = str;
        this.g = i;
        this.h = i2;
        this.f = z;
        this.j = n4gVar;
        this.k = new n4g((byte) 1);
    }

    @Override // defpackage.qu50, defpackage.uy50
    public final Map c() {
        HttpURLConnection httpURLConnection = this.m;
        return httpURLConnection == null ? l260.h : new u660(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    public final HttpURLConnection g(URL url, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        StringBuilder sbP;
        String string;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.g);
        httpURLConnection.setReadTimeout(this.h);
        HashMap map2 = new HashMap();
        map2.putAll(this.j.b());
        map2.putAll(this.k.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j != 0) {
            sbP = fbu.p(j, "bytes=", "-");
            if (j2 != -1) {
                sbP.append((j + j2) - 1);
            }
            string = sbP.toString();
        } else if (j2 == -1) {
            string = null;
        } else {
            j = 0;
            sbP = fbu.p(j, "bytes=", "-");
            if (j2 != -1) {
                sbP.append((j + j2) - 1);
            }
            string = sbP.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str = this.i;
        if (str != null) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", true != z ? "identity" : "gzip");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(false);
        int i = s160.f;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public final URL h(URL url, String str) throws zzgi {
        if (str == null) {
            throw new zzgi("Null location redirect", 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new zzgi("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), 2001, 1);
            }
            if (this.f || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new zzgi(u.k("Disallowed cross-protocol redirect (", url.getProtocol(), " to ", protocol, ")"), 2001, 1);
        } catch (MalformedURLException e) {
            throw new zzgi(e, 2001, 1);
        }
    }

    @Override // defpackage.uy50
    public final Uri i() {
        HttpURLConnection httpURLConnection = this.m;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        s160 s160Var = this.l;
        if (s160Var != null) {
            return s160Var.a;
        }
        return null;
    }

    @Override // defpackage.uy50
    public final void k() {
        try {
            InputStream inputStream = this.n;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    int i = vi50.a;
                    throw new zzgi(e, 2000, 3);
                }
            }
            this.n = null;
            l();
            if (this.o) {
                this.o = false;
                a();
            }
            this.m = null;
            this.l = null;
        } catch (Throwable th) {
            this.n = null;
            l();
            if (this.o) {
                this.o = false;
                a();
            }
            this.m = null;
            this.l = null;
            throw th;
        }
    }

    public final void l() {
        HttpURLConnection httpURLConnection = this.m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                uwm.R("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws zzgi {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.q;
            if (j != -1) {
                long j2 = j - this.r;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.n;
                    int i4 = vi50.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.r += (long) i3;
                        y(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.n;
                int i5 = vi50.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                    this.r += (long) i3;
                    y(i3);
                    return i3;
                }
            }
            return -1;
        } catch (IOException e) {
            int i6 = vi50.a;
            throw zzgi.a(e, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0204  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r10v11 */
    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzgi {
        long j;
        e860 e860Var;
        HttpURLConnection httpURLConnectionG;
        boolean z;
        long j2;
        e860 e860Var2 = this;
        e860Var2.l = s160Var;
        long j3 = 0;
        e860Var2.r = 0L;
        e860Var2.q = 0L;
        e(s160Var);
        int i = 1;
        try {
            Uri uri = s160Var.a;
            long j4 = s160Var.d;
            long j5 = s160Var.c;
            URL url = new URL(uri.toString());
            long j6 = s160Var.c;
            long j7 = s160Var.d;
            long j8 = j5;
            boolean z2 = false;
            try {
                if (e860Var2.f) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        if (i2 > 20) {
                            throw new zzgi(new NoRouteToHostException("Too many redirects: " + i3), 2001, 1);
                        }
                        j = j3;
                        e860Var = this;
                        HttpURLConnection httpURLConnectionG2 = e860Var.g(url, j6, j7, z2, false, s160Var.b);
                        int responseCode = httpURLConnectionG2.getResponseCode();
                        String headerField = httpURLConnectionG2.getHeaderField(HttpHeaders.Names.LOCATION);
                        if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                            httpURLConnectionG = httpURLConnectionG2;
                            break;
                        }
                        httpURLConnectionG2.disconnect();
                        url = e860Var.h(url, headerField);
                        i2 = i3;
                        j3 = j;
                        z2 = false;
                        i = 1;
                    }
                } else {
                    httpURLConnectionG = e860Var2.g(url, j6, j7, false, true, s160Var.b);
                    e860Var = this;
                    j = 0;
                }
                e860Var.m = httpURLConnectionG;
                e860Var.p = httpURLConnectionG.getResponseCode();
                httpURLConnectionG.getResponseMessage();
                int i4 = e860Var.p;
                long jMax = -1;
                if (i4 < 200 || i4 > 299) {
                    httpURLConnectionG.getHeaderFields();
                    if (e860Var.p == 416) {
                        String headerField2 = httpURLConnectionG.getHeaderField(HttpHeaders.Names.CONTENT_RANGE);
                        Pattern pattern = fc60.a;
                        if (TextUtils.isEmpty(headerField2)) {
                            z = true;
                            j2 = -1;
                        } else {
                            Matcher matcher = fc60.b.matcher(headerField2);
                            if (matcher.matches()) {
                                z = true;
                                String strGroup = matcher.group(1);
                                strGroup.getClass();
                                j2 = Long.parseLong(strGroup);
                            } else {
                                z = true;
                                j2 = -1;
                            }
                        }
                        if (j8 == j2) {
                            e860Var.o = z;
                            f(s160Var);
                            return j4 != -1 ? j4 : j;
                        }
                    }
                    InputStream errorStream = httpURLConnectionG.getErrorStream();
                    try {
                        if (errorStream != null) {
                            a460.a(errorStream);
                        } else {
                            int i5 = vi50.a;
                        }
                    } catch (IOException unused) {
                        int i6 = vi50.a;
                    }
                    e860Var.l();
                    throw new zzgk(e860Var.p, e860Var.p == 416 ? new zzfs() : null);
                }
                httpURLConnectionG.getContentType();
                if (e860Var.p != 200 || j8 == j) {
                    j8 = j;
                }
                boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionG.getHeaderField("Content-Encoding"));
                if (zEqualsIgnoreCase || j4 != -1) {
                    e860Var.q = j4;
                } else {
                    String headerField3 = httpURLConnectionG.getHeaderField("Content-Length");
                    String headerField4 = httpURLConnectionG.getHeaderField(HttpHeaders.Names.CONTENT_RANGE);
                    Pattern pattern2 = fc60.a;
                    if (!TextUtils.isEmpty(headerField3)) {
                        try {
                            jMax = Long.parseLong(headerField3);
                        } catch (NumberFormatException unused2) {
                            uwm.Q("HttpUtil", "Unexpected Content-Length [" + headerField3 + "]");
                        }
                    }
                    if (!TextUtils.isEmpty(headerField4)) {
                        String strMatcher = fc60.a.matcher(headerField4);
                        if (strMatcher.matches()) {
                            try {
                                String strGroup2 = strMatcher.group(2);
                                try {
                                    if (strGroup2 == null) {
                                        throw null;
                                    }
                                    long j9 = Long.parseLong(strGroup2);
                                    String strGroup3 = strMatcher.group(i);
                                    if (strGroup3 == null) {
                                        throw null;
                                    }
                                    long j10 = (j9 - Long.parseLong(strGroup3)) + 1;
                                    if (jMax < j) {
                                        jMax = j10;
                                    } else if (jMax != j10) {
                                        uwm.T("HttpUtil", "Inconsistent headers [" + headerField3 + "] [" + headerField4 + "]");
                                        jMax = Math.max(jMax, j10);
                                    }
                                } catch (NumberFormatException unused3) {
                                    uwm.Q("HttpUtil", "Unexpected Content-Range [" + headerField4 + strMatcher);
                                }
                            } catch (NumberFormatException unused4) {
                                strMatcher = "]";
                            }
                            uwm.Q("HttpUtil", "Unexpected Content-Range [" + headerField4 + strMatcher);
                        }
                    }
                    e860Var.q = jMax != jMax ? jMax - j8 : -1L;
                }
                try {
                    e860Var.n = httpURLConnectionG.getInputStream();
                    if (zEqualsIgnoreCase) {
                        e860Var.n = new GZIPInputStream(e860Var.n);
                    }
                    e860Var.o = true;
                    f(s160Var);
                    if (j8 != j) {
                        try {
                            byte[] bArr = new byte[4096];
                            long j11 = j8;
                            while (j11 > j) {
                                int iMin = (int) Math.min(j11, 4096L);
                                InputStream inputStream = e860Var.n;
                                int i7 = vi50.a;
                                int i8 = inputStream.read(bArr, 0, iMin);
                                if (Thread.currentThread().isInterrupted()) {
                                    throw new zzgi(new InterruptedIOException(), 2000, 1);
                                }
                                if (i8 == -1) {
                                    throw new zzgi();
                                }
                                j11 -= (long) i8;
                                e860Var.y(i8);
                            }
                        } catch (IOException e) {
                            e860Var.l();
                            if (e instanceof zzgi) {
                                throw ((zzgi) e);
                            }
                            throw new zzgi(e, 2000, 1);
                        }
                    }
                    return e860Var.q;
                } catch (IOException e2) {
                    e860Var.l();
                    throw new zzgi(e2, 2000, 1);
                }
            } catch (IOException e3) {
                e = e3;
                e860Var2 = this;
                e860Var2.l();
                throw zzgi.a(e, 1);
            }
        } catch (IOException e4) {
            e = e4;
        }
    }
}

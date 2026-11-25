package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzfs;
import com.google.android.gms.internal.ads.zzgi;
import com.google.android.gms.internal.ads.zzgk;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class os40 extends qu50 implements rb60 {
    public static final Pattern u = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference v = new AtomicReference();
    public final ns40 f;
    public final int g;
    public final int h;
    public final String i;
    public final n4g j;
    public HttpURLConnection k;
    public InputStream l;
    public boolean m;
    public int n;
    public long o;
    public long p;
    public long q;
    public long r;
    public int s;
    public final HashSet t;

    public os40(String str, ts40 ts40Var, int i, int i2, int i3) {
        super(true);
        this.f = new ns40(this);
        this.t = new HashSet();
        if (TextUtils.isEmpty(str)) {
            qfu.e();
            throw null;
        }
        this.i = str;
        this.j = new n4g((byte) 1);
        this.g = i;
        this.h = i2;
        this.s = i3;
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

    public final void g() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                zvz.U("Unexpected error while disconnecting", e);
            }
            this.k = null;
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
        HashSet hashSet = this.t;
        try {
            InputStream inputStream = this.l;
            if (inputStream != null) {
                int i = vi50.a;
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new zzgi(e, 2000, 3);
                }
            }
            this.l = null;
            g();
            if (this.m) {
                this.m = false;
                a();
            }
            hashSet.clear();
        } catch (Throwable th) {
            this.l = null;
            g();
            if (this.m) {
                this.m = false;
                a();
            }
            hashSet.clear();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[Catch: IOException -> 0x008b, TryCatch #0 {IOException -> 0x008b, blocks: (B:3:0x0002, B:22:0x0054, B:24:0x005c, B:27:0x0066, B:28:0x006c, B:30:0x0074, B:33:0x007b, B:34:0x0080, B:35:0x0081, B:6:0x000d, B:8:0x0016, B:9:0x001a, B:11:0x0022, B:14:0x0038, B:15:0x0042, B:16:0x0047, B:17:0x0048, B:18:0x004d, B:19:0x004e), top: B:40:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007b A[Catch: IOException -> 0x008b, TryCatch #0 {IOException -> 0x008b, blocks: (B:3:0x0002, B:22:0x0054, B:24:0x005c, B:27:0x0066, B:28:0x006c, B:30:0x0074, B:33:0x007b, B:34:0x0080, B:35:0x0081, B:6:0x000d, B:8:0x0016, B:9:0x001a, B:11:0x0022, B:14:0x0038, B:15:0x0042, B:16:0x0047, B:17:0x0048, B:18:0x004d, B:19:0x004e), top: B:40:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0081 A[Catch: IOException -> 0x008b, TRY_LEAVE, TryCatch #0 {IOException -> 0x008b, blocks: (B:3:0x0002, B:22:0x0054, B:24:0x005c, B:27:0x0066, B:28:0x006c, B:30:0x0074, B:33:0x007b, B:34:0x0080, B:35:0x0081, B:6:0x000d, B:8:0x0016, B:9:0x001a, B:11:0x0022, B:14:0x0038, B:15:0x0042, B:16:0x0047, B:17:0x0048, B:18:0x004d, B:19:0x004e), top: B:40:0x0002 }] */
    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws zzgi {
        int i3;
        AtomicReference atomicReference = v;
        try {
            if (this.q != this.o) {
                byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                }
                while (true) {
                    long j = this.q;
                    long j2 = this.o;
                    if (j == j2) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int i4 = this.l.read(bArr2, 0, (int) Math.min(j2 - j, bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i4 == -1) {
                        throw new EOFException();
                    }
                    this.q += (long) i4;
                    y(i4);
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.p;
            if (j3 != -1) {
                long j4 = j3 - this.r;
                if (j4 != 0) {
                    i2 = (int) Math.min(i2, j4);
                    i3 = this.l.read(bArr, i, i2);
                    if (i3 == -1) {
                        this.r += (long) i3;
                        y(i3);
                        return i3;
                    }
                    if (this.p != -1) {
                        throw new EOFException();
                    }
                }
            } else {
                i3 = this.l.read(bArr, i, i2);
                if (i3 == -1) {
                    this.r += (long) i3;
                    y(i3);
                    return i3;
                }
                if (this.p != -1) {
                    throw new EOFException();
                }
            }
            return -1;
        } catch (IOException e) {
            throw new zzgi(e, 2000, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:90:0x0213 A[Catch: IOException -> 0x0038, TryCatch #0 {IOException -> 0x0038, blocks: (B:3:0x000c, B:4:0x001d, B:6:0x0023, B:8:0x002d, B:12:0x003d, B:13:0x0055, B:15:0x005b, B:22:0x007f, B:24:0x0099, B:25:0x00ab, B:26:0x00b0, B:39:0x00e5, B:88:0x0208, B:90:0x0213, B:92:0x0224, B:95:0x022d, B:96:0x023c, B:98:0x0243, B:99:0x024a, B:100:0x024b, B:101:0x0261), top: B:104:0x000c }] */
    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzgi {
        long j;
        int responseCode;
        String headerField;
        String protocol;
        int responseCode2;
        zzgk zzgkVar;
        long jMax;
        long j2 = 0;
        this.r = 0L;
        this.q = 0L;
        try {
            Uri uri = s160Var.a;
            long j3 = s160Var.d;
            long j4 = s160Var.c;
            URL url = new URL(uri.toString());
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i > 20) {
                    throw new NoRouteToHostException("Too many redirects: " + i2);
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.f);
                }
                httpURLConnection.setConnectTimeout(this.g);
                httpURLConnection.setReadTimeout(this.h);
                for (Map.Entry entry : this.j.b().entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (j4 == j2) {
                    if (j3 != -1) {
                        j = j2;
                    }
                    httpURLConnection.setRequestProperty("User-Agent", this.i);
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                        this.k = httpURLConnection;
                        try {
                            responseCode2 = httpURLConnection.getResponseCode();
                            this.n = responseCode2;
                            if (responseCode2 >= 200 || responseCode2 > 299) {
                                this.k.getHeaderFields();
                                g();
                                int i3 = this.n;
                                int i4 = vi50.a;
                                zzgkVar = new zzgk(i3, null);
                                if (this.n == 416) {
                                    throw zzgkVar;
                                }
                                zzgkVar.initCause(new zzfs());
                                throw zzgkVar;
                            }
                            if (responseCode2 != 200 || j4 == j2) {
                                j4 = j2;
                            }
                            this.o = j4;
                            if (j3 != -1) {
                                this.p = j3;
                            } else {
                                HttpURLConnection httpURLConnection2 = this.k;
                                String headerField2 = httpURLConnection2.getHeaderField("Content-Length");
                                if (TextUtils.isEmpty(headerField2)) {
                                    jMax = -1;
                                } else {
                                    try {
                                        jMax = Long.parseLong(headerField2);
                                    } catch (NumberFormatException unused) {
                                        zvz.T("Unexpected Content-Length [" + headerField2 + "]");
                                        jMax = -1;
                                    }
                                }
                                String headerField3 = httpURLConnection2.getHeaderField(HttpHeaders.Names.CONTENT_RANGE);
                                if (!TextUtils.isEmpty(headerField3)) {
                                    Matcher matcher = u.matcher(headerField3);
                                    if (matcher.find()) {
                                        try {
                                            long j5 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                            if (jMax < j2) {
                                                jMax = j5;
                                            } else if (jMax != j5) {
                                                zvz.W("Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                                jMax = Math.max(jMax, j5);
                                            }
                                        } catch (NumberFormatException unused2) {
                                            zvz.T("Unexpected Content-Range [" + headerField3 + "]");
                                        }
                                    }
                                }
                                this.p = jMax != -1 ? jMax - this.o : -1L;
                            }
                            try {
                                this.l = this.k.getInputStream();
                                this.m = true;
                                f(s160Var);
                                return this.p;
                            } catch (IOException e) {
                                g();
                                throw new zzgi(e, 2000, 1);
                            }
                        } catch (IOException e2) {
                            g();
                            throw new zzgi("Unable to connect to ".concat(String.valueOf(s160Var.a.toString())), e2, 2000, 1);
                        }
                    }
                    headerField = httpURLConnection.getHeaderField(HttpHeaders.Names.LOCATION);
                    httpURLConnection.disconnect();
                    if (headerField != null) {
                        throw new ProtocolException("Null location redirect");
                    }
                    URL url2 = new URL(url, headerField);
                    protocol = url2.getProtocol();
                    if (!"https".equals(protocol) && !"http".equals(protocol)) {
                        throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                    }
                    url = url2;
                    i = i2;
                    j2 = j2;
                } else {
                    j = j4;
                }
                String string = "bytes=" + j + "-";
                if (j3 != -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    sb.append((j + j3) - 1);
                    string = sb.toString();
                }
                httpURLConnection.setRequestProperty("Range", string);
                httpURLConnection.setRequestProperty("User-Agent", this.i);
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 300) {
                    this.k = httpURLConnection;
                    responseCode2 = httpURLConnection.getResponseCode();
                    this.n = responseCode2;
                    if (responseCode2 >= 200) {
                    }
                    this.k.getHeaderFields();
                    g();
                    int i5 = this.n;
                    int i6 = vi50.a;
                    zzgkVar = new zzgk(i5, null);
                    if (this.n == 416) {
                        throw zzgkVar;
                    }
                    zzgkVar.initCause(new zzfs());
                    throw zzgkVar;
                }
                headerField = httpURLConnection.getHeaderField(HttpHeaders.Names.LOCATION);
                httpURLConnection.disconnect();
                if (headerField != null) {
                    throw new ProtocolException("Null location redirect");
                }
                URL url3 = new URL(url, headerField);
                protocol = url3.getProtocol();
                if (!"https".equals(protocol)) {
                    throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                }
                url = url3;
                i = i2;
                j2 = j2;
            }
        } catch (IOException e3) {
            throw new zzgi("Unable to connect to ".concat(String.valueOf(s160Var.a.toString())), e3, 2000, 1);
        }
    }
}

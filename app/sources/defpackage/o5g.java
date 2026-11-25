package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.HttpException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o5g implements n78 {
    public final q0f b;
    public final int c;
    public HttpURLConnection d;
    public InputStream e;
    public volatile boolean f;

    public o5g(q0f q0fVar, int i) {
        this.b = q0fVar;
        this.c = i;
    }

    public static int e(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    @Override // defpackage.n78
    public final Class a() {
        return InputStream.class;
    }

    @Override // defpackage.n78
    public final c98 b() {
        return c98.REMOTE;
    }

    @Override // defpackage.n78
    public final void c() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    @Override // defpackage.n78
    public final void cancel() {
        this.f = true;
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) {
        q0f q0fVar = this.b;
        int i = mfj.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            URL url = q0fVar.f;
            if (url == null) {
                url = new URL(q0fVar.d());
                q0fVar.f = url;
            }
            m78Var.n(f(url, 0, null, q0fVar.b.getHeaders()));
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e);
            }
            m78Var.f(e);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + mfj.a(jElapsedRealtimeNanos));
            }
        }
    }

    public final InputStream f(URL url, int i, URL url2, Map map) throws HttpException {
        if (i >= 5) {
            throw new HttpException(-1, null, "Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException(-1, null, "In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i2 = this.c;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.d = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.e = this.d.getInputStream();
                if (this.f) {
                    return null;
                }
                int iE = e(this.d);
                int i3 = iE / 100;
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (iE == -1) {
                            throw new HttpException(iE, null, "Http request failed");
                        }
                        try {
                            throw new HttpException(iE, null, this.d.getResponseMessage());
                        } catch (IOException e) {
                            throw new HttpException(iE, e, "Failed to get a response message");
                        }
                    }
                    String headerField = this.d.getHeaderField(HttpHeaders.Names.LOCATION);
                    if (TextUtils.isEmpty(headerField)) {
                        throw new HttpException(iE, null, "Received empty or null redirect url");
                    }
                    try {
                        URL url3 = new URL(url, headerField);
                        c();
                        return f(url3, i + 1, url, map);
                    } catch (MalformedURLException e2) {
                        throw new HttpException(iE, e2, rr4.l("Bad redirect url: ", headerField));
                    }
                }
                HttpURLConnection httpURLConnection2 = this.d;
                try {
                    if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                        xb6 xb6Var = new xb6(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        this.e = xb6Var;
                        return xb6Var;
                    }
                    if (Log.isLoggable("HttpUrlFetcher", 3)) {
                        Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                    }
                    InputStream inputStream = httpURLConnection2.getInputStream();
                    this.e = inputStream;
                    return inputStream;
                } catch (IOException e3) {
                    throw new HttpException(e(httpURLConnection2), e3, "Failed to obtain InputStream");
                }
            } catch (IOException e4) {
                throw new HttpException(e(this.d), e4, "Failed to connect or obtain data");
            }
        } catch (IOException e5) {
            throw new HttpException(0, e5, "URL.openConnection threw");
        }
    }
}

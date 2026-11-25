package defpackage;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ctg {
    public static final b71 f = b71.d();
    public final HttpURLConnection a;
    public final pym b;
    public long c = -1;
    public long d = -1;
    public final Timer e;

    public ctg(HttpURLConnection httpURLConnection, Timer timer, pym pymVar) {
        this.a = httpURLConnection;
        this.b = pymVar;
        this.e = timer;
        pymVar.l(httpURLConnection.getURL().toString());
    }

    public final void a() {
        long j = this.c;
        pym pymVar = this.b;
        Timer timer = this.e;
        if (j == -1) {
            timer.c();
            long j2 = timer.b;
            this.c = j2;
            pymVar.h(j2);
        }
        try {
            this.a.connect();
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public final Object b() throws IOException {
        Timer timer = this.e;
        i();
        HttpURLConnection httpURLConnection = this.a;
        int responseCode = httpURLConnection.getResponseCode();
        pym pymVar = this.b;
        pymVar.e(responseCode);
        try {
            Object content = httpURLConnection.getContent();
            if (content instanceof InputStream) {
                pymVar.i(httpURLConnection.getContentType());
                return new ysg((InputStream) content, pymVar, timer);
            }
            pymVar.i(httpURLConnection.getContentType());
            pymVar.j(httpURLConnection.getContentLength());
            pymVar.k(timer.a());
            pymVar.b();
            return content;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public final Object c(Class[] clsArr) throws IOException {
        Timer timer = this.e;
        i();
        HttpURLConnection httpURLConnection = this.a;
        int responseCode = httpURLConnection.getResponseCode();
        pym pymVar = this.b;
        pymVar.e(responseCode);
        try {
            Object content = httpURLConnection.getContent(clsArr);
            if (content instanceof InputStream) {
                pymVar.i(httpURLConnection.getContentType());
                return new ysg((InputStream) content, pymVar, timer);
            }
            pymVar.i(httpURLConnection.getContentType());
            pymVar.j(httpURLConnection.getContentLength());
            pymVar.k(timer.a());
            pymVar.b();
            return content;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public final InputStream d() {
        HttpURLConnection httpURLConnection = this.a;
        pym pymVar = this.b;
        i();
        try {
            pymVar.e(httpURLConnection.getResponseCode());
        } catch (IOException unused) {
            f.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = httpURLConnection.getErrorStream();
        return errorStream != null ? new ysg(errorStream, pymVar, this.e) : errorStream;
    }

    public final InputStream e() throws IOException {
        Timer timer = this.e;
        i();
        HttpURLConnection httpURLConnection = this.a;
        int responseCode = httpURLConnection.getResponseCode();
        pym pymVar = this.b;
        pymVar.e(responseCode);
        pymVar.i(httpURLConnection.getContentType());
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            return inputStream != null ? new ysg(inputStream, pymVar, timer) : inputStream;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public final boolean equals(Object obj) {
        return this.a.equals(obj);
    }

    public final OutputStream f() throws IOException {
        Timer timer = this.e;
        pym pymVar = this.b;
        try {
            OutputStream outputStream = this.a.getOutputStream();
            return outputStream != null ? new zsg(outputStream, pymVar, timer) : outputStream;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public final int g() throws IOException {
        i();
        long j = this.d;
        Timer timer = this.e;
        pym pymVar = this.b;
        if (j == -1) {
            long jA = timer.a();
            this.d = jA;
            kym kymVar = pymVar.e;
            kymVar.k();
            ((oym) kymVar.c).b0(jA);
        }
        try {
            int responseCode = this.a.getResponseCode();
            pymVar.e(responseCode);
            return responseCode;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public final String h() throws IOException {
        HttpURLConnection httpURLConnection = this.a;
        i();
        long j = this.d;
        Timer timer = this.e;
        pym pymVar = this.b;
        if (j == -1) {
            long jA = timer.a();
            this.d = jA;
            kym kymVar = pymVar.e;
            kymVar.k();
            ((oym) kymVar.c).b0(jA);
        }
        try {
            String responseMessage = httpURLConnection.getResponseMessage();
            pymVar.e(httpURLConnection.getResponseCode());
            return responseMessage;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i() {
        long j = this.c;
        pym pymVar = this.b;
        if (j == -1) {
            Timer timer = this.e;
            timer.c();
            long j2 = timer.b;
            this.c = j2;
            pymVar.h(j2);
        }
        HttpURLConnection httpURLConnection = this.a;
        String requestMethod = httpURLConnection.getRequestMethod();
        if (requestMethod != null) {
            pymVar.c(requestMethod);
        } else if (httpURLConnection.getDoOutput()) {
            pymVar.c("POST");
        } else {
            pymVar.c("GET");
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}

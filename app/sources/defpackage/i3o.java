package defpackage;

import android.util.Log;
import com.bumptech.glide.load.HttpException;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i3o implements n78, jw3 {
    public final OkHttpClient b;
    public final q0f c;
    public xb6 d;
    public pbt e;
    public m78 f;
    public volatile xv3 g;

    public i3o(OkHttpClient okHttpClient, q0f q0fVar) {
        this.b = okHttpClient;
        this.c = q0fVar;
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
        try {
            xb6 xb6Var = this.d;
            if (xb6Var != null) {
                xb6Var.close();
            }
        } catch (IOException unused) {
        }
        pbt pbtVar = this.e;
        if (pbtVar != null) {
            pbtVar.close();
        }
        this.f = null;
    }

    @Override // defpackage.n78
    public final void cancel() {
        xv3 xv3Var = this.g;
        if (xv3Var != null) {
            ((n1s) xv3Var).cancel();
        }
    }

    @Override // defpackage.n78
    public final void d(o5r o5rVar, m78 m78Var) {
        m6t m6tVar = new m6t();
        m6tVar.h(this.c.d());
        for (Map.Entry entry : this.c.b.getHeaders().entrySet()) {
            m6tVar.a((String) entry.getKey(), (String) entry.getValue());
        }
        n6t n6tVarB = m6tVar.b();
        this.f = m78Var;
        this.g = this.b.newCall(n6tVarB);
        FirebasePerfOkHttpClient.enqueue(this.g, this);
    }

    @Override // defpackage.jw3
    public final void onFailure(xv3 xv3Var, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f.f(iOException);
    }

    @Override // defpackage.jw3
    public final void onResponse(xv3 xv3Var, kbt kbtVar) {
        this.e = kbtVar.h;
        if (!kbtVar.b()) {
            this.f.f(new HttpException(kbtVar.e, null, kbtVar.d));
        } else {
            pbt pbtVar = this.e;
            mcj.I(pbtVar, "Argument must not be null");
            xb6 xb6Var = new xb6(this.e.byteStream(), pbtVar.contentLength());
            this.d = xb6Var;
            this.f.n(xb6Var);
        }
    }
}

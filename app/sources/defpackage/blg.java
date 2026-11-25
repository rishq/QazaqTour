package defpackage;

import android.os.Build;
import android.os.Trace;
import io.embrace.android.embracesdk.internal.config.instrumented.InstrumentedConfigImpl;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class blg implements zkg {
    public final xxg a;
    public final cr4 b;
    public final r3y c;
    public final swf d;
    public final b92 e;
    public final g8a f;
    public final v2y g;
    public final InstrumentedConfigImpl h;
    public final xvh i;

    public blg() {
        zxg zxgVar = new zxg();
        m6n m6nVar = new m6n(zxgVar);
        r3y r3yVar = new r3y();
        swf swfVar = new swf((byte) 28);
        b92 b92Var = new b92((byte) 1);
        this.a = zxgVar;
        this.b = m6nVar;
        this.c = r3yVar;
        this.d = swfVar;
        this.e = b92Var;
        this.f = new g8a(r3yVar);
        this.g = myh.b(new alg((byte) 0));
        this.h = InstrumentedConfigImpl.INSTANCE;
        this.i = myh.a(f2i.SYNCHRONIZED, new alg((byte) 1));
    }

    public static final OkHttpClient e() {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-okhttp-client-init");
        }
        try {
            t2o t2oVarNewBuilder = new OkHttpClient().newBuilder();
            t2oVarNewBuilder.e(iz4.j(aor.HTTP_2, aor.HTTP_1_1));
            TimeUnit timeUnit = TimeUnit.SECONDS;
            t2oVarNewBuilder.d(10L, timeUnit);
            t2oVarNewBuilder.f(60L, timeUnit);
            return t2oVarNewBuilder.b();
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public final cr4 a() {
        return this.b;
    }

    public final t7a b() {
        return (t7a) this.g.getValue();
    }

    public final xxg c() {
        return this.a;
    }

    public final g8a d() {
        return this.f;
    }
}

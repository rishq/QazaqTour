package defpackage;

import android.content.Context;
import android.os.Build;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o830 implements Runnable {
    public static final String h = tgj.f("WorkForegroundRunnable");
    public final puv b = new puv();
    public final Context c;
    public final t930 d;
    public final qpi e;
    public final q830 f;
    public final i930 g;

    public o830(Context context, t930 t930Var, qpi qpiVar, q830 q830Var, i930 i930Var) {
        this.c = context;
        this.d = t930Var;
        this.e = qpiVar;
        this.f = q830Var;
        this.g = i930Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bif bifVar = this.g.d;
        if (!this.d.q || Build.VERSION.SDK_INT >= 31) {
            this.b.h(null);
            return;
        }
        puv puvVar = new puv();
        bifVar.execute(new z21(this, puvVar, (byte) 25));
        puvVar.k(new b6e(this, puvVar, false, HttpConstants.CR), bifVar);
    }
}

package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tk50 implements om50 {
    public final Context a;
    public final String b;
    public final String c;
    public final long d;
    public final sz40 e;
    public final rq50 f;
    public final dq50 g;
    public final mp60 h = g470.A.g.d();
    public final ia50 i;
    public final wz40 j;

    public tk50(Context context, String str, String str2, sz40 sz40Var, rq50 rq50Var, dq50 dq50Var, ia50 ia50Var, wz40 wz40Var, long j) {
        this.a = context;
        this.b = str;
        this.c = str2;
        this.e = sz40Var;
        this.f = rq50Var;
        this.g = dq50Var;
        this.i = ia50Var;
        this.j = wz40Var;
        this.d = j;
    }

    @Override // defpackage.om50
    public final int b() {
        return 12;
    }

    @Override // defpackage.om50
    public final lpi g() {
        Bundle bundle = new Bundle();
        this.i.a.put("seq_num", this.b);
        if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue()) {
            ia50 ia50Var = this.i;
            g470.A.getClass();
            ia50Var.a("tsacc", String.valueOf(System.currentTimeMillis() - this.d));
            this.i.a("foreground", true != m170.f(this.a) ? "1" : "0");
        }
        sz40 sz40Var = this.e;
        zzm zzmVar = this.g.d;
        fp40 fp40Var = sz40Var.c;
        synchronized (fp40Var.d) {
            fp40Var.a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            fp40Var.j = jElapsedRealtime;
            np40 np40Var = fp40Var.b;
            synchronized (np40Var.a) {
                np40Var.d.a(zzmVar, jElapsedRealtime);
            }
        }
        bundle.putAll(this.f.a());
        return ha50.e(new uk50(this.a, bundle, this.b, this.c, this.h, this.g.f, this.j));
    }
}

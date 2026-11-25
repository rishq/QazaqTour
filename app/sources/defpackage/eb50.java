package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eb50 implements ab50 {
    public final long a;
    public final rj50 b;

    public eb50(long j, Context context, qvy qvyVar, av40 av40Var, String str) {
        this.a = j;
        av40 av40Var2 = av40Var.b;
        zzr zzrVar = new zzr();
        str.getClass();
        rj50 rj50Var = (rj50) ((rl60) new w030(av40Var2, context, str, zzrVar).c).g();
        this.b = rj50Var;
        rj50Var.E2(new db50(this, qvyVar));
    }

    @Override // defpackage.ab50
    public final void a(zzm zzmVar) {
        this.b.G1(zzmVar);
    }

    @Override // defpackage.ab50
    public final void b() {
        this.b.x();
    }

    @Override // defpackage.ab50
    public final void i() {
        this.b.f3(new ngn(null));
    }
}

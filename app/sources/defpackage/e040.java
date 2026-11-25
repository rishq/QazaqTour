package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e040 extends d840 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ zzr c;
    public final /* synthetic */ String d;
    public final /* synthetic */ oi40 e;
    public final /* synthetic */ n640 f;

    public e040(n640 n640Var, Context context, zzr zzrVar, String str, oi40 oi40Var) {
        this.b = context;
        this.c = zzrVar;
        this.d = str;
        this.e = oi40Var;
        this.f = n640Var;
    }

    @Override // defpackage.d840
    public final Object a() {
        n640.T(this.b, "interstitial");
        return new ct50();
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        return my40Var.q3(new ngn(this.b), this.c, this.d, this.e, 250505300);
    }

    @Override // defpackage.d840
    public final /* bridge */ /* synthetic */ Object c() {
        return ((me40) this.f.c).E(this.b, this.c, this.d, this.e, 2);
    }
}

package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;
import com.mapbox.common.MapboxServices;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sz30 extends d840 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ zzr c;
    public final /* synthetic */ String d;
    public final /* synthetic */ n640 e;

    public sz30(n640 n640Var, Context context, zzr zzrVar, String str) {
        this.b = context;
        this.c = zzrVar;
        this.d = str;
        this.e = n640Var;
    }

    @Override // defpackage.d840
    public final Object a() {
        n640.T(this.b, MapboxServices.SEARCH);
        return new ct50();
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        return my40Var.X0(new ngn(this.b), this.c, this.d, 250505300);
    }

    @Override // defpackage.d840
    public final /* bridge */ /* synthetic */ Object c() {
        return ((me40) this.e.c).E(this.b, this.c, this.d, null, 3);
    }
}

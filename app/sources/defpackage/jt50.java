package defpackage;

import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzfq;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jt50 extends t640 {
    public final /* synthetic */ n660 b;
    public final /* synthetic */ zzfq c;
    public final /* synthetic */ kt50 d;

    public jt50(kt50 kt50Var, n660 n660Var, zzfq zzfqVar) {
        this.b = n660Var;
        this.c = zzfqVar;
        this.d = kt50Var;
    }

    @Override // defpackage.u640
    public final void M2(r640 r640Var) {
        this.b.d(r640Var);
    }

    @Override // defpackage.u640
    public final void r3(zze zzeVar) {
        zvz.W("Failed to load app open ad with error parcel: " + zzeVar.e0().toString() + " for ad unit: " + this.c.b);
        this.d.a(zzeVar);
    }

    @Override // defpackage.u640
    public final void w(int i) {
    }
}

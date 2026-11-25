package defpackage;

import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vt50 extends pn40 {
    public final /* synthetic */ n660 b;
    public final /* synthetic */ jn40 c;
    public final /* synthetic */ kt50 d;

    public vt50(kt50 kt50Var, n660 n660Var, cp50 cp50Var) {
        this.b = n660Var;
        this.c = cp50Var;
        this.d = kt50Var;
    }

    @Override // defpackage.qn40
    public final void f() {
        this.b.d(this.c);
    }

    @Override // defpackage.qn40
    public final void l(zze zzeVar) {
        String string = zzeVar.e0().toString();
        kt50 kt50Var = this.d;
        zvz.W("Failed to load rewarded ad with error: " + string + ", adUnitId: " + kt50Var.e.b);
        kt50Var.a(zzeVar);
    }

    @Override // defpackage.qn40
    public final void v(int i) {
    }
}

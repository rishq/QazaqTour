package defpackage;

import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mt50 extends rh40 {
    public final /* synthetic */ n660 b;
    public final /* synthetic */ rj50 c;
    public final /* synthetic */ kt50 d;

    public mt50(kt50 kt50Var, n660 n660Var, rj50 rj50Var) {
        this.b = n660Var;
        this.c = rj50Var;
        this.d = kt50Var;
    }

    @Override // defpackage.di40
    public final void c3(zze zzeVar) {
        String string = zzeVar.e0().toString();
        kt50 kt50Var = this.d;
        zvz.W("Failed to load interstitial ad with error: " + string + " for ad unit: " + kt50Var.e.b);
        kt50Var.a(zzeVar);
    }

    @Override // defpackage.di40
    public final void p() {
        this.b.d(this.c);
    }
}

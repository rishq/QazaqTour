package defpackage;

import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fb50 extends pn40 {
    public final /* synthetic */ hb50 b;

    public fb50(hb50 hb50Var) {
        this.b = hb50Var;
    }

    @Override // defpackage.qn40
    public final void f() {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onRewardedAdLoaded";
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.qn40
    public final void l(zze zzeVar) {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        int i = zzeVar.b;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onRewardedAdFailedToLoad";
        ftgVar.g = Integer.valueOf(i);
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.qn40
    public final void v(int i) {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onRewardedAdFailedToLoad";
        ftgVar.g = Integer.valueOf(i);
        qvyVar.w(ftgVar);
    }
}

package defpackage;

import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gb50 extends ln40 {
    public final /* synthetic */ hb50 b;

    public gb50(hb50 hb50Var) {
        this.b = hb50Var;
    }

    @Override // defpackage.mn40
    public final void J0(gn40 gn40Var) {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onUserEarnedReward";
        ftgVar.e = gn40Var.d();
        ftgVar.h = Integer.valueOf(gn40Var.c());
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.mn40
    public final void R1(zze zzeVar) {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        int i = zzeVar.b;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onRewardedAdFailedToShow";
        ftgVar.g = Integer.valueOf(i);
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.mn40
    public final void V(int i) {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onRewardedAdFailedToShow";
        ftgVar.g = Integer.valueOf(i);
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.mn40
    public final void c() {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdClicked";
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.mn40
    public final void d() {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdImpression";
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.mn40
    public final void f() {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onRewardedAdClosed";
        qvyVar.w(ftgVar);
    }

    @Override // defpackage.mn40
    public final void j() {
        hb50 hb50Var = this.b;
        qvy qvyVar = hb50Var.b;
        long j = hb50Var.a;
        ftg ftgVar = new ftg("rewarded");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onRewardedAdOpened";
        qvyVar.w(ftgVar);
    }
}

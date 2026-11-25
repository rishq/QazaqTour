package defpackage;

import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class db50 extends qf40 {
    public final /* synthetic */ qvy b;
    public final /* synthetic */ eb50 c;

    public db50(eb50 eb50Var, qvy qvyVar) {
        this.b = qvyVar;
        this.c = eb50Var;
    }

    @Override // defpackage.eg40
    public final void e() {
        long j = this.c.a;
        ftg ftgVar = new ftg("interstitial");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdLoaded";
        this.b.w(ftgVar);
    }

    @Override // defpackage.eg40
    public final void j() {
        long j = this.c.a;
        ftg ftgVar = new ftg("interstitial");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdOpened";
        this.b.w(ftgVar);
    }

    @Override // defpackage.eg40
    public final void k() {
        long j = this.c.a;
        ftg ftgVar = new ftg("interstitial");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdClosed";
        this.b.w(ftgVar);
    }

    @Override // defpackage.eg40
    public final void l(zze zzeVar) {
        long j = this.c.a;
        int i = zzeVar.b;
        ftg ftgVar = new ftg("interstitial");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdFailedToLoad";
        ftgVar.g = Integer.valueOf(i);
        this.b.w(ftgVar);
    }

    @Override // defpackage.eg40
    public final void p() {
        long j = this.c.a;
        ftg ftgVar = new ftg("interstitial");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdClicked";
        String strU = ftg.u(ftgVar);
        zf40 zf40Var = (zf40) this.b.c;
        Parcel parcelL0 = zf40Var.l0();
        parcelL0.writeString(strU);
        zf40Var.E1(1, parcelL0);
    }

    @Override // defpackage.eg40
    public final void v(int i) {
        long j = this.c.a;
        ftg ftgVar = new ftg("interstitial");
        ftgVar.f = Long.valueOf(j);
        ftgVar.d = "onAdFailedToLoad";
        ftgVar.g = Integer.valueOf(i);
        this.b.w(ftgVar);
    }

    @Override // defpackage.eg40
    public final void a() {
    }

    @Override // defpackage.eg40
    public final void f() {
    }

    @Override // defpackage.eg40
    public final void h() {
    }
}

package defpackage;

import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sfi implements prj {
    public final zz9 a;
    public final /* synthetic */ vl40 b;

    public sfi(vl40 vl40Var, zz9 zz9Var) {
        zz9Var.getClass();
        this.b = vl40Var;
        this.a = zz9Var;
    }

    @Override // defpackage.prj
    public final void b(MapIdentifier mapIdentifier, String str) {
        ((prj) this.b.k).b(mapIdentifier, str);
    }

    @Override // defpackage.prj
    public final void c(yrj yrjVar, boolean z, ae0 ae0Var) {
        ae0Var.getClass();
        vl40 vl40Var = this.b;
        ((wfi) vl40Var.c).C6(yrjVar, this.a, sgm.MAP_CARD, vl40Var.b);
    }

    @Override // defpackage.prj
    public final void d(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.TrailCardDownloadCta;
        vl40 vl40Var = this.b;
        ListDetailsFragment listDetailsFragment = (ListDetailsFragment) vl40Var.f;
        ln1.f0(vbh.B(listDetailsFragment.getLifecycle()), null, null, new q65((da2) vl40Var.g, mapIdentifier, listDetailsFragment, paywall, vl40Var, (har) vl40Var.h, null, (byte) 1), 3);
    }

    @Override // defpackage.prj
    public final void g(yrj yrjVar) {
        vl40 vl40Var = this.b;
        ((wfi) vl40Var.c).C6(yrjVar, this.a, sgm.STATIC_MAP, vl40Var.b);
    }

    @Override // defpackage.prj
    public final void a(long j) {
    }

    @Override // defpackage.prj
    public final void e(yrj yrjVar, Long l) {
    }
}

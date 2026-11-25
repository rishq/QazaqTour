package defpackage;

import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tfi implements ygz {
    public final /* synthetic */ vl40 b;

    public tfi(vl40 vl40Var) {
        this.b = vl40Var;
    }

    @Override // defpackage.ygz
    public final void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
        UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.TrailCardDownloadCta;
        vl40 vl40Var = this.b;
        ListDetailsFragment listDetailsFragment = (ListDetailsFragment) vl40Var.f;
        ln1.f0(vbh.B(listDetailsFragment.getLifecycle()), null, null, new q65((da2) vl40Var.g, mapIdentifier, listDetailsFragment, paywall, vl40Var, (har) vl40Var.h, null, (byte) 1), 3);
    }

    @Override // defpackage.ygz
    public final void f(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        SaveToListItem saveToListItem = new SaveToListItem(y60Var.b, x120.Trail, 0L, 12);
        vl40 vl40Var = this.b;
        ((jiu) vl40Var.i).a(saveToListItem, nn1.H((ListDetailsFragment) vl40Var.f));
    }

    @Override // defpackage.ygz
    public final void k(long j) {
        vl40 vl40Var = this.b;
        ((wfi) vl40Var.c).i.b(new chz(null, ae0.NavigatorRoutePickerLists, null, null, null, null, null, null, null, cv0.StaticMap, String.valueOf(j), 1703931));
        gfw gfwVarS = ln1.S(((r7s) vl40Var.j).r(j, sgm.NAVIGATOR_MAP_INSET));
        ListDetailsFragment listDetailsFragment = (ListDetailsFragment) vl40Var.f;
        ut3.l0(ln1.B0(gfwVarS, listDetailsFragment.getTag(), null, new qfi(listDetailsFragment, (byte) 2), 2), listDetailsFragment);
    }

    @Override // defpackage.ygz
    public final void z(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        vl40 vl40Var = this.b;
        wfi wfiVar = (wfi) vl40Var.c;
        boolean z2 = vl40Var.b;
        qzi qziVar = wfiVar.h;
        hz0 hz0Var = wfiVar.i;
        long j = y60Var.b;
        hz0Var.b(new chz(null, ae0.NavigatorRoutePickerLists, null, null, null, null, null, null, null, cv0.Card, String.valueOf(j), 1703931));
        wfiVar.o.a(cn1.h0(wfiVar.g.r(j, sgm.NAVIGATOR_ROUTE_PICKER).l(wfiVar.j).g(wfiVar.k), new vfi(wfiVar, (byte) 2), new vfi(wfiVar, (byte) 3)));
        if (z2) {
            hz0Var.b(new s1m(0L, wfi.D6(qziVar), Long.valueOf(j)));
        } else {
            hz0Var.b(sao.Y(qziVar, Long.valueOf(j)));
        }
    }
}

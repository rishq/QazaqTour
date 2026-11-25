package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bhz implements ahz {
    public final z13 a;
    public final Fragment b;
    public final jiu c;
    public final r7s d;
    public final adb e;

    public bhz(z13 z13Var, Fragment fragment, jiu jiuVar, r7s r7sVar, adb adbVar) {
        jiuVar.getClass();
        r7sVar.getClass();
        this.a = z13Var;
        this.b = fragment;
        this.c = jiuVar;
        this.d = r7sVar;
        this.e = adbVar;
    }

    @Override // defpackage.ahz
    public final void a(long j, b40.c cVar, b40.a aVar) {
        MapIdentifier mapIdentifier = new MapIdentifier(aVar != null ? Long.valueOf(aVar.m28unboximpl()) : null, cVar != null ? Long.valueOf(cVar.m35unboximpl()) : null, Long.valueOf(j), null, 8, null);
        jk jkVar = this.a;
        ahb ahbVar = jkVar instanceof ahb ? (ahb) jkVar : null;
        if (ahbVar != null) {
            ahbVar.g(mapIdentifier);
        }
        ijf ijfVar = this.b;
        ii3 ii3Var = ijfVar instanceof ii3 ? (ii3) ijfVar : null;
        if (ii3Var != null) {
            ((NavigatorComposeFragment) ii3Var).z0(mapIdentifier, UpsellTrigger.Feature.Paywall.TrailCardDownloadCta);
        }
    }

    @Override // defpackage.ahz
    public final void b(long j) {
        gfw gfwVarS = ln1.S(this.d.r(j, sgm.MAP_INSET));
        Fragment fragment = this.b;
        ut3.l0(ln1.B0(gfwVarS, fragment.getTag(), null, new lqw((Object) this, (byte) 19), 2), fragment);
    }

    @Override // defpackage.ahz
    public final void c(long j) {
        this.e.invoke(new v30(j));
    }

    @Override // defpackage.ahz
    public final void f(long j) {
        this.c.a(new SaveToListItem(j, x120.Trail, 0L, 12), nn1.H(this.b));
    }

    @Override // defpackage.ahz
    public final void i(long j) {
        gn.n(this.a, j);
    }

    @Override // defpackage.ahz
    public final void e() {
    }

    @Override // defpackage.ahz
    public final void d(int i, long j) {
    }
}

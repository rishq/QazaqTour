package defpackage;

import android.app.Activity;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zgz implements ygz {
    public final Activity b;
    public final Function1 c;
    public final to6 d;
    public final l8i e;
    public final String f;
    public final vgz g;
    public final jiu h;
    public final v7b i;
    public final r7s j;
    public final ahb k;
    public final ii3 l;
    public final ys00 m;

    public zgz(Activity activity, Function1 function1, to6 to6Var, l8i l8iVar, String str, hzb hzbVar, jiu jiuVar, v7b v7bVar, r7s r7sVar, ahb ahbVar, ii3 ii3Var, ys00 ys00Var) {
        to6Var.getClass();
        l8iVar.getClass();
        jiuVar.getClass();
        r7sVar.getClass();
        this.b = activity;
        this.c = function1;
        this.d = to6Var;
        this.e = l8iVar;
        this.f = str;
        this.g = hzbVar;
        this.h = jiuVar;
        this.i = v7bVar;
        this.j = r7sVar;
        this.k = ahbVar;
        this.l = ii3Var;
        this.m = ys00Var;
    }

    @Override // defpackage.ygz
    public final void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
        ahb ahbVar = this.k;
        if (ahbVar != null) {
            ahbVar.g(mapIdentifier);
        }
        ii3 ii3Var = this.l;
        if (ii3Var != null) {
            ((NavigatorComposeFragment) ii3Var).z0(mapIdentifier, UpsellTrigger.Feature.Paywall.TrailCardDownloadCta);
        }
        vgz vgzVar = this.g;
        if (vgzVar != null) {
            ((hzb) vgzVar).c(mapIdentifier, num, q6pVar);
        }
    }

    @Override // defpackage.ygz
    public final void f(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        vgz vgzVar = this.g;
        if (vgzVar != null) {
            ((hzb) vgzVar).d(y60Var.b(), z);
        }
        v7b v7bVar = this.i;
        if (v7bVar != null) {
            v7bVar.b(new r8b(yd0.Save, y60Var.b(), ce0.Trail, num, z));
        }
        ln1.f0(this.d, null, null, new lhy(this, new SaveToListItem(y60Var.b(), x120.Trail, 0L, 12), y60Var, null, (byte) 4), 3);
    }

    @Override // defpackage.ygz
    public final void k(long j) {
        vgz vgzVar = this.g;
        if (vgzVar != null) {
            ((hzb) vgzVar).f(j);
        }
        ut3.l0(ln1.B0(ln1.S(this.j.r(j, sgm.MAP_INSET)), this.f, null, new lqw((Object) this, (byte) 18), 2), this.e);
    }

    @Override // defpackage.ygz
    public final void z(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        vgz vgzVar = this.g;
        if (vgzVar != null) {
            ((hzb) vgzVar).e(y60Var.b(), z);
        }
        v7b v7bVar = this.i;
        if (v7bVar != null) {
            v7bVar.b(new r8b(yd0.TrailClickThrough, y60Var.b(), ce0.Trail, num, z));
        }
        this.c.invoke(y60Var);
    }
}

package defpackage;

import android.content.Context;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g23 implements ygz {
    public final mk1 b;
    public final hn c;
    public final BaseFragment d;
    public final jiu e;
    public final da2 f;
    public final s7s g;
    public final q06 h;

    public g23(mk1 mk1Var, hn hnVar, BaseFragment baseFragment, jiu jiuVar, da2 da2Var, s7s s7sVar) {
        mk1Var.getClass();
        hnVar.getClass();
        baseFragment.getClass();
        jiuVar.getClass();
        da2Var.getClass();
        s7sVar.getClass();
        this.b = mk1Var;
        this.c = hnVar;
        this.d = baseFragment;
        this.e = jiuVar;
        this.f = da2Var;
        this.g = s7sVar;
        y childFragmentManager = baseFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        Context contextRequireContext = baseFragment.requireContext();
        contextRequireContext.getClass();
        this.h = new q06(contextRequireContext, childFragmentManager);
    }

    @Override // defpackage.ygz
    public final void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
        ln1.f0(szr.x(this.d), null, null, new f23(this, mapIdentifier, null), 3);
    }

    @Override // defpackage.ygz
    public final void f(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        this.e.a(new SaveToListItem(y60Var.b, x120.Trail, 0L, 12), nn1.H(this.d));
    }

    @Override // defpackage.ygz
    public final void k(long j) {
        gfw gfwVarS = ln1.S(((r7s) this.g).r(j, sgm.MAP_INSET));
        BaseFragment baseFragment = this.d;
        ut3.l0(ln1.B0(gfwVarS, baseFragment.getTag(), null, new w1(this, (byte) 18), 2), baseFragment);
    }

    @Override // defpackage.ygz
    public final void z(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        mk1 mk1Var = this.b;
        z13 z13Var = mk1Var instanceof z13 ? (z13) mk1Var : null;
        if (z13Var != null) {
            z13Var.G(y60Var);
        }
    }
}

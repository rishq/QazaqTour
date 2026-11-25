package com.qazaqtour.growth.plus.upsell.ui.modular;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.q;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import defpackage.a6h;
import defpackage.al6;
import defpackage.b20;
import defpackage.bek;
import defpackage.dol;
import defpackage.e1s;
import defpackage.f6s;
import defpackage.ftg;
import defpackage.g7;
import defpackage.ghj;
import defpackage.h08;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mnx;
import defpackage.nnx;
import defpackage.p45;
import defpackage.pn10;
import defpackage.qk5;
import defpackage.qn10;
import defpackage.r8l;
import defpackage.rk5;
import defpackage.s9l;
import defpackage.t8l;
import defpackage.t9h;
import defpackage.tos;
import defpackage.u8h;
import defpackage.uhl;
import defpackage.un8;
import defpackage.unf;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.voi;
import defpackage.vwl;
import defpackage.w5l;
import defpackage.w8r;
import defpackage.wce;
import defpackage.wwp;
import defpackage.xpu;
import defpackage.y20;
import defpackage.y5h;
import defpackage.ycd;
import defpackage.yi10;
import defpackage.ypu;
import defpackage.zik;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\t²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/growth/plus/upsell/ui/modular/ModularUpsellFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "", "<init>", "()V", "Ltp10;", "viewState", "Ld030;", "webCheckoutState", "growth-plus-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ModularUpsellFragment extends ComposeFragment {
    public h08 b;
    public xpu d;
    public ypu e;
    public dol f;
    public final g7 c = p45.z(this, tos.a.b(s9l.class), new a6h(this, (byte) 18), new y5h(this, this, (byte) 14));
    public final t9h g = al6.L(u8h.d, new bek(27));

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1595757300);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(T().c.d, wceVar, 0);
            uhl uhlVarD1 = ut3.d0(T().A, wceVar, 0);
            dol dolVarP = ghj.P(new vwl[0], wceVar);
            this.f = dolVarP;
            if (dolVarP == null) {
                Intrinsics.l("navController");
                throw null;
            }
            t8l t8lVar = t8l.INSTANCE;
            boolean zJ = wceVar.j(this) | wceVar.h(uhlVarD0) | wceVar.h(uhlVarD1);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new voi((Object) this, (Object) uhlVarD0, (Object) uhlVarD1, (byte) 12);
                wceVar.R0(objO0);
            }
            p45.h(dolVarP, t8lVar, null, null, null, null, null, null, null, (Function1) objO0, wceVar, 48, 2044);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(this, i, (byte) 1);
        }
    }

    public final s9l T() {
        return (s9l) this.c.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0026  */
    public final void U(Function0 function0) {
        nnx nnxVarC;
        q qVarRequireActivity = requireActivity();
        Intent intent = new Intent();
        s9l s9lVarT = T();
        UpsellTrigger upsellTrigger = s9lVarT.f;
        y20 y20Var = s9lVarT.t;
        if (y20Var != null) {
            y20.Companion.getClass();
            nnxVarC = b20.c(y20Var.a());
            if (nnxVarC == null) {
                nnxVarC = mnx.INSTANCE;
            }
        } else {
            nnxVarC = mnx.INSTANCE;
        }
        pn10 pn10Var = new pn10(upsellTrigger, nnxVarC);
        t9h t9hVar = this.g;
        try {
            t9hVar.getClass();
            intent.putExtra("upsell_result", t9hVar.c(qn10.Companion.serializer(), pn10Var)).getClass();
        } catch (Exception unused) {
        }
        Unit unit = Unit.a;
        qVarRequireActivity.setResult(10000, intent);
        function0.invoke();
        requireActivity().finish();
    }

    public final void V(yi10 yi10Var) {
        if (getChildFragmentManager().T()) {
            return;
        }
        r8l r8lVar = new r8l(this, (byte) 1);
        yi10Var.getClass();
        new ftg("PurchaseErrorDialogFragment", this, new wwp((byte) 20), new w8r(yi10Var, (byte) 4), new zik(r8lVar, (byte) 10)).q();
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().a(T());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        e1s e1sVar = T().d.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf(un8Var, k7i.STARTED, (ycd) e1sVar, (Continuation) null, (Object) this, (byte) 14), 3);
    }
}

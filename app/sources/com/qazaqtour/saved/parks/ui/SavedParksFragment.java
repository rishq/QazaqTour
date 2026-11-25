package com.qazaqtour.saved.parks.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import defpackage.b39;
import defpackage.e1i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.h1i;
import defpackage.j4y;
import defpackage.l8i;
import defpackage.lju;
import defpackage.ln1;
import defpackage.lse;
import defpackage.mcj;
import defpackage.mnu;
import defpackage.nmu;
import defpackage.omu;
import defpackage.qk5;
import defpackage.qmu;
import defpackage.rk5;
import defpackage.sao;
import defpackage.sau;
import defpackage.szr;
import defpackage.tos;
import defpackage.uhl;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.wce;
import defpackage.xjr;
import defpackage.xy4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/saved/parks/ui/SavedParksFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "Lnnu;", "viewState", "saved-parks-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SavedParksFragment extends ComposeFragment {
    public final g7 b = new g7(tos.a.b(mnu.class), new omu(this, (byte) 0), new lju(this, (byte) 3), new omu(this, (byte) 1));
    public lse c;
    public qmu d;
    public j4y e;

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-607895380);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(((mnu) this.b.getValue()).c.d, wceVar, 0);
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            j4y j4yVar = this.e;
            if (j4yVar == null) {
                Intrinsics.l("tabHeaderScrollState");
                throw null;
            }
            mcj.o(j4yVar, e1iVarA, wceVar, 0);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                j4y j4yVar2 = this.e;
                if (j4yVar2 == null) {
                    Intrinsics.l("tabHeaderScrollState");
                    throw null;
                }
                xy4 xy4Var = new xy4(j4yVar2.a, (byte) 1);
                wceVar.R0(xy4Var);
                objO0 = xy4Var;
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(53650018, wceVar, new xjr((Object) this, objO0, (Object) e1iVarA, (Object) uhlVarD0, (byte) 15)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(this, i, (byte) 4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new nmu(this, null, (byte) 1), 3);
    }
}

package com.qazaqtour.qazaqtour.ui.record.liveshare;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import defpackage.b39;
import defpackage.cwi;
import defpackage.dni;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.h2f;
import defpackage.iwi;
import defpackage.ln1;
import defpackage.myh;
import defpackage.ot6;
import defpackage.pbf;
import defpackage.phy;
import defpackage.rk5;
import defpackage.rwi;
import defpackage.sao;
import defpackage.szr;
import defpackage.tos;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.voh;
import defpackage.wce;
import defpackage.xvh;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/record/liveshare/LiveShareSettingsFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "Lmwi;", "state", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveShareSettingsFragment extends ComposeFragment {
    public final g7 b;

    public LiveShareSettingsFragment() {
        iwi iwiVar = new iwi(this, (byte) 0);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new dni(this, (byte) 2), (byte) 3));
        this.b = new g7(tos.a.b(rwi.class), new ot6(xvhVarA, (byte) 24), iwiVar, new ot6(xvhVarA, (byte) 25));
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1943810232);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, (phy) wceVar.n(b39.h), szr.K(936388489, wceVar, new voh(this, ut3.d0(T().E6(), wceVar, 0), (byte) 12)), wceVar, 3072, 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 21);
        }
    }

    public final rwi T() {
        return (rwi) this.b.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        T().B6(cwi.b);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        ln1.f0(vbh.B(getLifecycle()), null, null, new h2f(this, null, (byte) 25), 3);
        super.onViewCreated(view, bundle);
    }
}

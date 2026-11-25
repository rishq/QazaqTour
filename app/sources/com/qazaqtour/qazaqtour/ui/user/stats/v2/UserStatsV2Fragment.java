package com.qazaqtour.qazaqtour.ui.user.stats.v2;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import defpackage.a820;
import defpackage.aqu;
import defpackage.b39;
import defpackage.e1s;
import defpackage.f6s;
import defpackage.g7;
import defpackage.k7i;
import defpackage.ln1;
import defpackage.lo00;
import defpackage.p45;
import defpackage.prj;
import defpackage.rk5;
import defpackage.sao;
import defpackage.sfk;
import defpackage.szr;
import defpackage.tos;
import defpackage.un8;
import defpackage.v820;
import defpackage.vbh;
import defpackage.wce;
import defpackage.y720;
import defpackage.ycd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/user/stats/v2/UserStatsV2Fragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "scj", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UserStatsV2Fragment extends ComposeFragment {
    public prj b;
    public sfk c;
    public aqu d;
    public final g7 e = p45.z(this, tos.a.b(v820.class), new a820(this, (byte) 0), new a820(this, (byte) 1));

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1344516062);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-349892307, wceVar, new y720(this)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y720(this, i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        un8 un8Var = new un8(this);
        e1s e1sVar = ((v820) this.e.getValue()).d.e;
        ln1.f0(vbh.B(getLifecycle()), null, null, new lo00(un8Var, k7i.RESUMED, (ycd) e1sVar, (Continuation) null, (Object) this, (byte) 7), 3);
        super.onViewCreated(view, bundle);
    }
}

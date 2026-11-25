package com.alltrails.memories.ui.interop;

import android.os.Bundle;
import android.view.View;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import defpackage.aqu;
import defpackage.baw;
import defpackage.d3j;
import defpackage.djq;
import defpackage.f2w;
import defpackage.f6s;
import defpackage.g7;
import defpackage.k7i;
import defpackage.l0w;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.p1w;
import defpackage.p45;
import defpackage.rk5;
import defpackage.sau;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.vbh;
import defpackage.w8b;
import defpackage.wce;
import defpackage.ycd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/memories/ui/interop/ShareMemoriesFragment;", "Lcom/alltrails/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "memories-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ShareMemoriesFragment extends ComposeFragment {
    public aqu b;
    public f2w c;
    public baw d;
    public final g7 e = p45.z(this, tos.a.b(p1w.class), new l0w(this, (byte) 0), new l0w(this, (byte) 1));

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1346962170);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            d3j.o(T(), wceVar, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(this, i, (byte) 16);
        }
    }

    public final p1w T() {
        return (p1w) this.e.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        w8b w8bVar = new w8b(T().H, (byte) 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8VarC, k7i.STARTED, (ycd) w8bVar, (Continuation) null, (Object) this, (byte) 18), 3);
    }
}

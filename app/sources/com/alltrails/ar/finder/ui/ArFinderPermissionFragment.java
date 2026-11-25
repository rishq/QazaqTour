package com.alltrails.ar.finder.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import defpackage.b39;
import defpackage.cv1;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.gl;
import defpackage.hw;
import defpackage.iw;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.qz;
import defpackage.rk5;
import defpackage.sao;
import defpackage.szr;
import defpackage.tos;
import defpackage.u;
import defpackage.u8;
import defpackage.un8;
import defpackage.vbh;
import defpackage.wce;
import defpackage.xu1;
import defpackage.xvh;
import defpackage.ycd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/ar/finder/ui/ArFinderPermissionFragment;", "Lcom/alltrails/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "ar-finder-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArFinderPermissionFragment extends ComposeFragment {
    public final g7 b;

    public ArFinderPermissionFragment() {
        u8 u8Var = new u8(this, (byte) 17);
        xvh xvhVarA = myh.a(f2i.NONE, new hw(new hw(this, (byte) 6), (byte) 7));
        this.b = new g7(tos.a.b(cv1.class), new iw(xvhVarA, (byte) 4), u8Var, new iw(xvhVarA, (byte) 5));
    }

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1080660851);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1405392835, wceVar, new xu1(this)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xu1(this, i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        qz qzVar = ((cv1) this.b.getValue()).e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8VarC, k7i.STARTED, (ycd) qzVar, (Continuation) null, (Object) this, (byte) 5), 3);
    }
}

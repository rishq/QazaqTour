package com.qazaqtour.shared.device.integration.ui.settings;

import android.os.Bundle;
import android.view.View;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import defpackage.baw;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.gl;
import defpackage.hw;
import defpackage.in3;
import defpackage.iw;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.m4w;
import defpackage.myh;
import defpackage.nz5;
import defpackage.q2j;
import defpackage.r0;
import defpackage.rk5;
import defpackage.sao;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.vbh;
import defpackage.wce;
import defpackage.xvh;
import defpackage.yj;
import defpackage.z64;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/shared/device/integration/ui/settings/ConnectedDeviceSettingsFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "shared-device-integration-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConnectedDeviceSettingsFragment extends ComposeFragment {
    public final g7 b;
    public baw c;
    public final yj d;

    public ConnectedDeviceSettingsFragment() {
        in3 in3Var = new in3(this, (byte) 17);
        xvh xvhVarA = myh.a(f2i.NONE, new hw(new hw(this, (byte) 18), (byte) 19));
        this.b = new g7(tos.a.b(nz5.class), new iw(xvhVarA, (byte) 10), in3Var, new iw(xvhVarA, (byte) 11));
        this.d = q2j.U(this, new z64(this, (byte) 11));
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-107211044);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            sao.d((nz5) this.b.getValue(), null, wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(this, i, (byte) 25);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        m4w m4wVar = ((nz5) this.b.getValue()).w;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8VarC, k7i.STARTED, m4wVar, (Continuation) null, this, (byte) 26), 3);
    }
}

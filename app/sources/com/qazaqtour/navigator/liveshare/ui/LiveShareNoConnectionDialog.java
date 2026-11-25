package com.qazaqtour.navigator.liveshare.ui;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.f6s;
import defpackage.pbf;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.rog;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.uf30;
import defpackage.wce;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/navigator/liveshare/ui/LiveShareNoConnectionDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "navigator-liveshare-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveShareNoConnectionDialog extends ComposeHostDialogFragment {
    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-986111740);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.profile_offline_alert_title);
            bpy bpyVar2 = new bpy(R.string.profile_offline_alert_text);
            bpy bpyVar3 = new bpy(R.string.profile_offline_alert_cta_text);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new rog(this, (byte) 23);
                wceVar.R0(objO0);
            }
            ss4Var.k(bpyVar, new tb60(bpyVar3, (Function0) objO0), null, bpyVar2, uf30.b, null, null, null, wceVar, 24576, 228);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 20);
        }
    }
}

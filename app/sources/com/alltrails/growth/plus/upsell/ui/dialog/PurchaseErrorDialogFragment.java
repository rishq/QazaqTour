package com.alltrails.growth.plus.upsell.ui.dialog;

import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.coj;
import defpackage.f6s;
import defpackage.f8q;
import defpackage.myh;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ryp;
import defpackage.tqr;
import defpackage.v2y;
import defpackage.wce;
import defpackage.yi10;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/growth/plus/upsell/ui/dialog/PurchaseErrorDialogFragment;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "growth-plus-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PurchaseErrorDialogFragment extends ComposeHostDialogFragment {
    public final v2y s = myh.b(new tqr(this, 0));
    public Function0 t = new ryp((byte) 26);

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1500504162);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            yi10 yi10Var = (yi10) this.s.getValue();
            if (yi10Var == null) {
                wceVar.F0(-500077831);
                wceVar.w(false);
            } else {
                wceVar.F0(-500077830);
                Function0 function0 = this.t;
                boolean zJ = wceVar.j(this);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new tqr(this, b);
                    wceVar.R0(objO0);
                }
                coj.f(yi10Var, function0, (Function0) objO0, wceVar, 0);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(this, i, (byte) 17);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.t = new ryp((byte) 27);
    }
}

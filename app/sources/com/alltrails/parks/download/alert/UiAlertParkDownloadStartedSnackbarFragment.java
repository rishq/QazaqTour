package com.alltrails.parks.download.alert;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.alltrails.denali.compose.dialog.ComposeToastHost;
import defpackage.a930;
import defpackage.el20;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.isg;
import defpackage.ln1;
import defpackage.lv8;
import defpackage.muz;
import defpackage.myh;
import defpackage.ouz;
import defpackage.q6p;
import defpackage.qk5;
import defpackage.r810;
import defpackage.rk5;
import defpackage.tos;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.waj;
import defpackage.wce;
import defpackage.xcp;
import defpackage.xj00;
import defpackage.xvh;
import defpackage.ycp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/parks/download/alert/UiAlertParkDownloadStartedSnackbarFragment;", "Lcom/alltrails/denali/compose/dialog/ComposeToastHost;", "<init>", "()V", "Lycp;", "viewState", "parks-download-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UiAlertParkDownloadStartedSnackbarFragment extends ComposeToastHost {
    public el20 t;
    public final g7 u;
    public final v2y v;

    public UiAlertParkDownloadStartedSnackbarFragment() {
        r810 r810Var = new r810(this, (byte) 0);
        xvh xvhVarA = myh.a(f2i.NONE, new muz(new muz(this, (byte) 27), (byte) 28));
        this.u = new g7(tos.a.b(xcp.class), new ouz(xvhVarA, (byte) 5), r810Var, new ouz(xvhVarA, (byte) 6));
        this.v = myh.b(new r810(this, (byte) 1));
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeToastHost, com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-278967207);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ycp ycpVar = (ycp) ut3.d0(((xcp) this.u.getValue()).e, wceVar, 0).getValue();
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new r810(this, (byte) 2);
                wceVar.R0(objO0);
            }
            waj.l(ycpVar, (Function0) objO0, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xj00(this, i, (byte) 6);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        q6p q6pVar = (q6p) this.v.getValue();
        if (q6pVar != null) {
            long j = q6pVar.a;
            xcp xcpVar = (xcp) this.u.getValue();
            ln1.f0(a930.G(xcpVar), null, null, new lv8(xcpVar, j, null, (byte) 9), 3);
        }
    }
}

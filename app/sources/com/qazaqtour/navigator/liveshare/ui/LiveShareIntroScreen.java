package com.qazaqtour.navigator.liveshare.ui;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.f6s;
import defpackage.isg;
import defpackage.kpe;
import defpackage.msi;
import defpackage.nei;
import defpackage.rk5;
import defpackage.szr;
import defpackage.wce;
import defpackage.wv7;
import defpackage.zxu;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/navigator/liveshare/ui/LiveShareIntroScreen;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "navigator-liveshare-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveShareIntroScreen extends ComposeHostDialogFragment {
    public final zxu s = zxu.TRANSPARENT;
    public Function0 t = new nei((byte) 16);
    public kpe u;

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-459127122);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wv7.k(szr.K(211372563, wceVar, new msi(this)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new msi(this, i);
        }
    }

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final zxu getR() {
        return this.s;
    }

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = this.m;
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(R.color.transparent);
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -1);
            }
        }
    }
}

package com.qazaqtour.qazaqtour.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import dagger.android.support.DaggerDialogFragment;
import defpackage.al5;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseDialogFragment extends DaggerDialogFragment {
    public boolean s = true;
    public al5 t;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog X(Bundle bundle) {
        Dialog dialogX = super.X(bundle);
        if (!this.s) {
            dialogX.getWindow().requestFeature(1);
        }
        return dialogX;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        al5 al5Var = this.t;
        if (al5Var != null) {
            al5Var.dispose();
            this.t = null;
        }
    }
}

package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import defpackage.kl1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatDialogFragment extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    public Dialog X(Bundle bundle) {
        return new kl1(getContext(), this.g);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void a0(Dialog dialog, int i) {
        if (!(dialog instanceof kl1)) {
            super.a0(dialog, i);
            return;
        }
        kl1 kl1Var = (kl1) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        kl1Var.d().g(1);
    }
}

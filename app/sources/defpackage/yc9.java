package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yc9 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ DialogFragment b;

    public yc9(DialogFragment dialogFragment) {
        this.b = dialogFragment;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogFragment dialogFragment = this.b;
        Dialog dialog = dialogFragment.m;
        if (dialog != null) {
            dialogFragment.onCancel(dialog);
        }
    }
}

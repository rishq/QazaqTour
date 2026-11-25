package defpackage;

import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.DialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bd9 extends zvd {
    public final /* synthetic */ zvd b;
    public final /* synthetic */ DialogFragment c;

    public bd9(DialogFragment dialogFragment, zvd zvdVar) {
        this.c = dialogFragment;
        this.b = zvdVar;
    }

    @Override // defpackage.zvd
    public final View b(int i) {
        zvd zvdVar = this.b;
        if (zvdVar.c()) {
            return zvdVar.b(i);
        }
        Dialog dialog = this.c.m;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.zvd
    public final boolean c() {
        return this.b.c() || this.c.q;
    }
}

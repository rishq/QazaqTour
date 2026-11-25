package defpackage;

import android.app.Dialog;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zo30 extends kn30 {
    public final /* synthetic */ Dialog a;
    public final /* synthetic */ a6e b;

    public zo30(a6e a6eVar, Dialog dialog) {
        this.a = dialog;
        this.b = a6eVar;
    }

    @Override // defpackage.kn30
    public final void a() {
        bp30 bp30Var = (bp30) this.b.d;
        bp30Var.d.set(null);
        bp30Var.k();
        Dialog dialog = this.a;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}

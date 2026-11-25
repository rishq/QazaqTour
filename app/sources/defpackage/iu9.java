package defpackage;

import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iu9 implements AutoCompleteTextView.OnDismissListener {
    public final /* synthetic */ mu9 a;

    public iu9(mu9 mu9Var) {
        this.a = mu9Var;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        mu9 mu9Var = this.a;
        mu9Var.l = true;
        mu9Var.n = System.currentTimeMillis();
        mu9Var.g(false);
    }
}

package androidx.fragment.app;

import android.view.View;
import defpackage.f8i;
import defpackage.j7i;
import defpackage.l8i;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k implements f8i {
    public final /* synthetic */ Fragment b;

    public k(Fragment fragment) {
        this.b = fragment;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        View view;
        if (j7iVar != j7i.ON_STOP || (view = this.b.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}

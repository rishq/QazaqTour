package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ind extends n7l implements tmd {
    @Override // defpackage.tmd
    public final void w(pmd pmdVar) {
        View viewO = sao.O(this);
        pmdVar.b(this.b.o && sao.O(this).hasFocusable());
        View viewFindFocus = viewO.findFocus();
        if (viewFindFocus != null) {
            pmdVar.c(bmd.a(viewFindFocus, viewO));
        }
    }
}

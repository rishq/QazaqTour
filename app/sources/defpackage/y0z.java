package defpackage;

import android.view.MenuItem;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y0z implements x0z, bzk {
    public final /* synthetic */ z0z b;

    @Override // defpackage.bzk
    public void j(dzk dzkVar) {
        z0z z0zVar = this.b;
        boolean zO = z0zVar.a.a.o();
        Window.Callback callback = z0zVar.b;
        if (zO) {
            callback.onPanelClosed(108, dzkVar);
        } else if (callback.onPreparePanel(0, null, dzkVar)) {
            callback.onMenuOpened(108, dzkVar);
        }
    }

    @Override // defpackage.bzk
    public boolean n(dzk dzkVar, MenuItem menuItem) {
        return false;
    }
}

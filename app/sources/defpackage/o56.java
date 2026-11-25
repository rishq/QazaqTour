package defpackage;

import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o56 implements MenuItem.OnActionExpandListener {
    public final /* synthetic */ acr a;

    public o56(acr acrVar) {
        this.a = acrVar;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        menuItem.getClass();
        this.a.mo44trySendJP2dKIU(Boolean.FALSE);
        return true;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        menuItem.getClass();
        this.a.mo44trySendJP2dKIU(Boolean.TRUE);
        return true;
    }
}
